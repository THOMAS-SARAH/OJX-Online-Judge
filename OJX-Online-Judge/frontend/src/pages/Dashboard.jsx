import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";

export default function Dashboard() {
  const { user } = useAuth();
  const [stats, setStats] = useState(null);

  useEffect(() => {
    async function loadStats() {
      try {
        const me = await api.get("/users/me");
        const statsRes = await api.get(`/users/${me.data.id}/stats`);
        setStats(statsRes.data);
      } catch (err) {
        console.error("Failed to load stats", err);
      }
    }
    loadStats();
  }, []);

  return (
    <div style={{ maxWidth: 800, margin: "40px auto" }}>
      <h2>Welcome, {user?.username}!</h2>

      {stats ? (
        <div style={{ display: "flex", gap: 16, marginTop: 20 }}>
          <Card label="Problems Solved" value={stats.problemsSolved} />
          <Card label="Total Submissions" value={stats.totalSubmissions} />
          <Card label="Accepted" value={stats.acceptedSubmissions} />
          <Card label="Acceptance Rate" value={`${stats.acceptanceRate}%`} />
        </div>
      ) : (
        <p>Loading stats...</p>
      )}

      <div style={{ marginTop: 30 }}>
        <Link to="/problems" style={{ padding: "10px 16px", background: "#2563eb", color: "#fff", borderRadius: 4, textDecoration: "none" }}>
          Browse Problems
        </Link>
      </div>
    </div>
  );
}

function Card({ label, value }) {
  return (
    <div style={{ border: "1px solid #ddd", borderRadius: 8, padding: 16, flex: 1, textAlign: "center" }}>
      <div style={{ fontSize: "1.6rem", fontWeight: 700 }}>{value}</div>
      <div style={{ color: "#666", fontSize: "0.85rem" }}>{label}</div>
    </div>
  );
}
