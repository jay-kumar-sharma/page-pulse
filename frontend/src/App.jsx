import { useState } from "react";
import "./App.css";
import AuditForm from "./components/AuditForm";
import AuditResult from "./components/AuditResult";
import api from "./services/api";

function App() {

    const [result, setResult] = useState(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const handleAnalyze = async (url) => {

        // Clear previous data
        setError("");
        setResult(null);

        try {

            setLoading(true);

            const response = await api.post("/audit", {
                url: url
            });

            setResult(response.data);

        } catch (err) {

            setError(
                err.response?.data?.message ||
                "Something went wrong."
            );

        } finally {

            setLoading(false);

        }

    };

    return (

        <div className="container">

            <h1>Page Pulse</h1>

            <p>Website SEO & Performance Analyzer</p>

            <AuditForm onAnalyze={handleAnalyze} />

            {loading && (
                <div className="loading">
                    🔍 Analyzing website...
                </div>
            )}

            {error && (
                <div className="error">
                    ❌ {error}
                </div>
            )}

            <AuditResult result={result} />

            <footer className="footer">
                Built with ❤️ using React + Spring Boot
            </footer>

        </div>

    );

}

export default App;