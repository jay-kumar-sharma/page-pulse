function AuditResult({ result }) {

    if (!result) return null;

    const items = [
        { label: "🌐 HTTP Status", value: result.status },
        { label: "⚡ Response Time", value: `${result.responseTime} ms` },
        { label: "📌 H1 Count", value: result.h1Count },
        { label: "📚 Word Count", value: result.wordCount },
        { label: "🖼 Missing Alt Images", value: result.missingAltImages },
    ];

    return (
        <div className="result">

            <h2>Audit Report</h2>

            <div className="grid">

                {items.map((item, index) => (

                    <div className="card" key={index}>

                        <h4>{item.label}</h4>

                        <h2>{item.value}</h2>

                    </div>

                ))}

            </div>

            <div className="card">

                <h4>📄 Title</h4>

                <p>{result.title}</p>

            </div>

            <div className="card">

                <h4>📝 Meta Description</h4>

                <p>{result.metaDescription}</p>

            </div>

        </div>
    );

}

export default AuditResult;