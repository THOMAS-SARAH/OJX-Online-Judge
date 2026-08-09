import React from "react";
import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Navbar() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <nav style={styles.nav}>
      <Link to="/" style={styles.brand}>OJX</Link>
      <div style={styles.links}>
        {user ? (
          <>
            <Link to="/dashboard" style={styles.link}>Dashboard</Link>
            <Link to="/problems" style={styles.link}>Problems</Link>
            <Link to="/submissions" style={styles.link}>Submissions</Link>
            <span style={styles.user}>{user.username}</span>
            <button onClick={handleLogout} style={styles.button}>Logout</button>
          </>
        ) : (
          <>
            <Link to="/login" style={styles.link}>Login</Link>
            <Link to="/register" style={styles.link}>Register</Link>
          </>
        )}
      </div>
    </nav>
  );
}

const styles = {
  nav: { display: "flex", justifyContent: "space-between", alignItems: "center", padding: "14px 24px", background: "#1e1e2f" },
  brand: { color: "#fff", fontWeight: 700, fontSize: "1.3rem", textDecoration: "none" },
  links: { display: "flex", gap: "16px", alignItems: "center" },
  link: { color: "#ccc", textDecoration: "none" },
  user: { color: "#4ade80" },
  button: { background: "#e11d48", color: "#fff", border: "none", padding: "6px 12px", borderRadius: "4px", cursor: "pointer" },
};
