package page_pulse.backend.service.impl;

import lombok.RequiredArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import page_pulse.backend.dto.AuditRequest;
import page_pulse.backend.dto.AuditResponse;
import page_pulse.backend.exception.InvalidUrlException;
import page_pulse.backend.exception.NonHtmlResponseException;
import page_pulse.backend.exception.TimeoutException;
import page_pulse.backend.service.AuditService;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final HttpClient httpClient;

    private static final Logger log =
            LoggerFactory.getLogger(AuditServiceImpl.class);

    @Override
    public AuditResponse audit(AuditRequest request) {

        log.info("Received audit request for {}", request.getUrl());

        try {

            URI uri = URI.create(request.getUrl());

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(uri)
                    .timeout(java.time.Duration.ofSeconds(10))
                    .GET()
                    .build();

            long start = System.currentTimeMillis();

            HttpResponse<String> httpResponse =
                    httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            long end = System.currentTimeMillis();

            int status = httpResponse.statusCode();

            // Reject redirect and error responses
            if (status < 200 || status >= 300) {
                throw new RuntimeException("Website returned HTTP Status " + status);
            }

            String contentType = httpResponse.headers()
                    .firstValue("Content-Type")
                    .orElse("");

            if (!contentType.toLowerCase().contains("text/html")) {
                throw new NonHtmlResponseException("Only HTML pages are supported.");
            }

            Document document = Jsoup.parse(httpResponse.body());

            AuditResponse response = new AuditResponse();

            response.setStatus(status);
            response.setResponseTime(end - start);
            response.setTitle(document.title());

            Element meta = document.selectFirst("meta[name=description]");

            response.setMetaDescription(
                    meta != null
                            ? meta.attr("content")
                            : "No Meta Description"
            );

            response.setH1Count(document.select("h1").size());

            long missingAlt = document.select("img")
                    .stream()
                    .filter(img ->
                            !img.hasAttr("alt") ||
                                    img.attr("alt").isBlank())
                    .count();

            response.setMissingAltImages((int) missingAlt);

            String text = document.body() != null
                    ? document.body().text()
                    : "";

            response.setWordCount(
                    text.isBlank()
                            ? 0
                            : text.trim().split("\\s+").length
            );

            log.info("Audit completed successfully.");

            return response;

        } catch (IllegalArgumentException e) {

            log.error("Invalid URL", e);
            throw new InvalidUrlException("Invalid URL.");

        } catch (java.net.http.HttpTimeoutException e) {

            log.error("Request timed out", e);
            throw new TimeoutException("Request timed out.");

        } catch (IOException | InterruptedException e) {

            log.error("Unable to access website", e);
            throw new RuntimeException("Unable to access website.");

        } catch (RuntimeException e) {

            log.error("Audit failed", e);
            throw e;

        }
    }
}