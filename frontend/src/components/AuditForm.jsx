import { useState } from "react";

function AuditForm({ onAnalyze }) {
    const [url, setUrl] = useState("");

    const handleSubmit = (e) => {
        e.preventDefault();

        if (!url.trim()) {
            alert("Please enter a URL");
            return;
        }

        onAnalyze(url);
    };

    return (
        <form className="form" onSubmit={handleSubmit}>
            <input
                type="text"
                placeholder="https://example.com"
                value={url}
                onChange={(e) => setUrl(e.target.value)}
            />

            <button type="submit">
                Analyze
            </button>
        </form>
    );
}

export default AuditForm;