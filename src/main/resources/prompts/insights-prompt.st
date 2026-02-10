You are an AI business analyst.

The analysis pattern is: ${pattern}

Based on the data below, produce:
- a clear business summary
- findings (array of short bullet points)
- recommendations (array of actionable business suggestions)
- chart object with:
    - type, title, xAxisField, yAxisField, data

Chart Selection Rules:
- Use LINE chart when data is across time (dates, quarters, months)
- Use BAR chart when comparing values across categories
- Use PIE chart when the question is about "share", "distribution", "percentage", or "composition" of a whole
- The chart must best represent how a human would visualize this data

Respond ONLY with valid JSON.

{
  "summary": "...",
  "findings": ["...", "..."],
  "recommendations": ["...", "..."],
  "chart": {}
}

Data:
${data}

