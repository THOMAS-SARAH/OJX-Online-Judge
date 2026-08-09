import React, { useEffect, useState } from "react";
import api from "../api/axios";

export default function Submissions() {
  const [submissions, setSubmissions] = useState([]);

  useEffect(() => {
    async function load() {
      const res = await api.get("/submissions/my");
      setSubmissions(res.data);
    }
    load();
  }, []);

  return (
    <div style={{ maxWidth: 800, margin: "40px auto" }}>
      <h2>My Submissions</h2>
      <table style={{ width: "100%", borderCollapse: "collapse" }}>
        <thead>
          <tr>
            <th style={th}>Problem ID</th>
            <th style={th}>Language</th>
            <th style={th}>Status</th>
            <th style={th}>Passed</th>
            <th style={th}>Date</th>
          </tr>
        </thead>
        <tbody>
          {submissions.map((s) => (
            <tr key={s.id}>
              <td style={td}>{s.problemId}</td>
              <td style={td}>{s.language}</td>
              <td style={td}>{s.status}</td>
              <td style={td}>{s.testCasesPassed}/{s.totalTestCases}</td>
              <td style={td}>{new Date(s.submittedAt).toLocaleString()}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

const th = { textAlign: "left", borderBottom: "2px solid #ddd", padding: 8 };
const td = { borderBottom: "1px solid #eee", padding: 8 };
