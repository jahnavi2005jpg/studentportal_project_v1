import React from "react";
import { useNavigate } from "react-router-dom";

function Dashboard() {

  const navigate = useNavigate();

  const container = {
    background: "#0b1220",
    minHeight: "100vh",
    color: "white",
    padding: "20px"
  };

  const header = {
    fontSize: "26px",
    fontWeight: "bold",
    marginBottom: "20px"
  };

  const grid = {
    display: "grid",
    gridTemplateColumns: "repeat(3, 1fr)",
    gap: "20px"
  };

  const card = {
    background: "#111827",
    padding: "40px 20px",
    borderRadius: "15px",
    textAlign: "center",
    cursor: "pointer",
    fontSize: "18px",
    transition: "0.3s",
    boxShadow: "0 4px 10px rgba(0,0,0,0.5)"
  };

  return (

    <div style={container}>

      <div style={header}>Student Portal Dashboard</div>

      <div style={grid}>

        <div style={card} onClick={() => navigate("/students")}>
          👨‍🎓 Students
        </div>

        <div style={card} onClick={() => navigate("/teachers")}>
          👩‍🏫 Teachers
        </div>

        <div style={card} onClick={() => navigate("/attendance")}>
          📅 Attendance
        </div>

        <div style={card} onClick={() => navigate("/leave")}>
          📝 Leave
        </div>

        <div style={card} onClick={() => navigate("/marks")}>
          📊 Marks
        </div>

        <div style={card} onClick={() => navigate("/mocktest")}>
          🧪 Mock Test
        </div>

        <div style={card} onClick={() => navigate("/fee")}>
          💰 Fee
        </div>

        <div style={card} onClick={() => navigate("/nightout")}>
          🌙 Night Out
        </div>

      </div>

    </div>
  );
}

export default Dashboard;