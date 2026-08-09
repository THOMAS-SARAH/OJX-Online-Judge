import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import api from "../api/axios";

export default function ProblemList() {
  const [problems, setProblems] = useState([]);
  const [difficulty, setDifficulty] = useState("");

  useEffect(() => {
    async function load() {
      const params = difficulty ? { difficulty } : {};
      const res = await api.get("/problems", { params });
      setProblems(res.data);
    }
    load();
  }, [difficulty]);

  return (
    <div style={{ maxWidth: 800, margin: "40px auto" }}>
      <h2>Problems</h2>

      <select value={difficulty} onChange={(e) => setDifficulty(e.target.value)} style={{ marginBottom: 16, padding: 6 }}>
        <option value="">All difficulties</option>
        <option value="EASY">Easy</option>
        <option value="MEDIUM">Medium</option>
        <option value="HARD">Hard</option>
      </select>

      <table style={{ width: "100%", borderCollapse: "collapse" }}>
        <thead>
          <tr>
            <th style={th}>Title</th>
            <th style={th}>Difficulty</th>
            <th style={th}>Tags</th>
          </tr>
        </thead>
        <tbody>
          {problems.map((p) => (
            <tr key={p.id}>
              <td style={td}><Link to={`/problems/${p.id}`}>{p.title}</Link></td>
              <td style={td}>{p.difficulty}</td>
              <td style={td}>{(p.tags || []).join(", ")}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

const th = { textAlign: "left", borderBottom: "2px solid #ddd", padding: 8 };
const td = { borderBottom: "1px solid #eee", padding: 8 };
