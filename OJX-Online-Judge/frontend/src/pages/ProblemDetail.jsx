import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import api from "../api/axios";

export default function ProblemDetail() {
  const { id } = useParams();
  const [problem, setProblem] = useState(null);
  const [code, setCode] = useState("");
  const [language, setLanguage] = useState("JAVA");
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    async function load() {
      const res = await api.get(`/problems/${id}`);
      setProblem(res.data);
      setCode(res.data.starterCode || "");
    }
    load();
  }, [id]);

  const runOrSubmit = async (runOnly) => {
    setLoading(true);
    setResult(null);
    try {
      const res = await api.post("/submissions", {
        problemId: id,
        language,
        sourceCode: code,
        runOnly,
      });
      setResult(res.data);
    } catch (err) {
      setResult({ status: "ERROR", compilerOutput: err.response?.data?.message || "Submission failed" });
    } finally {
      setLoading(false);
    }
  };

  if (!problem) return <p>Loading...</p>;

  return (
    <div style={{ maxWidth: 900, margin: "30px auto", display: "flex", gap: 24 }}>
      <div style={{ flex: 1 }}>
        <h2>{problem.title} <small style={{ color: "#888" }}>({problem.difficulty})</small></h2>
        <p>{problem.description}</p>
        <p><strong>Constraints:</strong> {problem.constraints}</p>
        <p><strong>Input Format:</strong> {problem.inputFormat}</p>
        <p><strong>Output Format:</strong> {problem.outputFormat}</p>

        <h4>Sample Test Cases</h4>
        {(problem.testCases || []).map((tc, i) => (
          <pre key={i} style={{ background: "#f5f5f5", padding: 8 }}>
Input: {tc.input}
Expected: {tc.expectedOutput}
          </pre>
        ))}
      </div>

      <div style={{ flex: 1 }}>
        <select value={language} onChange={(e) => setLanguage(e.target.value)} style={{ marginBottom: 8 }}>
          {(problem.supportedLanguages || ["JAVA", "PYTHON", "CPP"]).map((l) => (
            <option key={l} value={l}>{l}</option>
          ))}
        </select>

        {/* NOTE: swap this <textarea> for Monaco Editor for a real code-editing experience */}
        <textarea
          value={code}
          onChange={(e) => setCode(e.target.value)}
          rows={18}
          style={{ width: "100%", fontFamily: "monospace", padding: 8 }}
        />

        <div style={{ marginTop: 8, display: "flex", gap: 8 }}>
          <button disabled={loading} onClick={() => runOrSubmit(true)}>Run</button>
          <button disabled={loading} onClick={() => runOrSubmit(false)}>Submit</button>
        </div>

        {result && (
          <div style={{ marginTop: 16, padding: 12, background: "#f0f0f0" }}>
            <strong>Status:</strong> {result.status} <br />
            <strong>Passed:</strong> {result.testCasesPassed}/{result.totalTestCases} <br />
            {result.compilerOutput && <div>Compiler: {result.compilerOutput}</div>}
            {result.runtimeOutput && <div>Runtime: {result.runtimeOutput}</div>}
          </div>
        )}
      </div>
    </div>
  );
}
