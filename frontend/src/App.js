import React from "react";
import { BrowserRouter, Routes, Route, Link } from "react-router-dom";

import Login from "./pages/Login";
import Dashboard from "./pages/Dashboard";
import Students from "./pages/Students";
import Teachers from "./pages/Teachers";
import Attendance from "./pages/Attendance";
import Marks from "./pages/Marks";
import Leave from "./pages/Leave";
import Fee from "./pages/Fee";
import NightOut from "./pages/NightOut";
import MockTest from "./pages/MockTest";

function App() {

  const role = localStorage.getItem("role");

  return (

    <BrowserRouter>

      <div>

        <Link to="/">Login</Link> |

        <Link to="/dashboard">Dashboard</Link> |

        {role === "ADMIN" && (
          <>
            <Link to="/students">Students</Link> |
            <Link to="/teachers">Teachers</Link> |
          </>
        )}

        {(role === "ADMIN" || role === "TEACHER") && (
          <>
            <Link to="/attendance">Attendance</Link> |
            <Link to="/marks">Marks</Link> |
          </>
        )}

        {(role === "ADMIN" || role === "TEACHER" || role === "STUDENT") && (
          <>
            <Link to="/leave">Leave</Link> |
            <Link to="/fee">Fee</Link> |
            <Link to="/nightout">NightOut</Link> |
            <Link to="/mocktest">MockTest</Link> |
          </>
        )}

      </div>


      <Routes>

        <Route path="/" element={<Login />} />
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/students" element={<Students />} />
        <Route path="/teachers" element={<Teachers />} />
        <Route path="/attendance" element={<Attendance />} />
        <Route path="/marks" element={<Marks />} />
        <Route path="/leave" element={<Leave />} />
        <Route path="/fee" element={<Fee />} />
        <Route path="/nightout" element={<NightOut />} />
        <Route path="/mocktest" element={<MockTest />} />

      </Routes>

    </BrowserRouter>

  );
}

export default App;