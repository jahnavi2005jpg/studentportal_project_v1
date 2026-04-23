import React, { useState, useEffect } from "react";
import axios from "axios";

function Attendance() {

  const role = localStorage.getItem("role");
  const username = localStorage.getItem("username");

  const [studentName, setStudentName] = useState("");
  const [date, setDate] = useState("");
  const [status, setStatus] = useState("");

  const [data, setData] = useState([]);

  useEffect(() => {
    load();
  }, []);

  const load = () => {

    if (role === "STUDENT") {

      axios.get(
        "http://localhost:8080/attendance/byUser/" + username
      ).then(res => setData(res.data));

    }

    else {

      axios.get(
        "http://localhost:8080/attendance"
      ).then(res => setData(res.data));

    }

  };


  const add = () => {

    axios.post("http://localhost:8080/attendance", {
      studentName,
      date,
      status,
      username: studentName   // important mapping
    }).then(() => {
      load();
      setStudentName("");
      setDate("");
      setStatus("");
    });

  };


  return (

    <div>

      <h2>Attendance</h2>

      {/* ADMIN + TEACHER ONLY */}

      {(role === "ADMIN" || role === "TEACHER") && (

        <div>

          <input
            placeholder="Student Username"
            value={studentName}
            onChange={e => setStudentName(e.target.value)}
          />

          <input
            placeholder="Date"
            value={date}
            onChange={e => setDate(e.target.value)}
          />

          <input
            placeholder="Status"
            value={status}
            onChange={e => setStatus(e.target.value)}
          />

          <button onClick={add}>
            Add
          </button>

        </div>

      )}

      {/* VIEW TABLE */}

      <table border="1">

        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Date</th>
            <th>Status</th>
          </tr>
        </thead>

        <tbody>

          {data.map(d => (

            <tr key={d.id}>
              <td>{d.id}</td>
              <td>{d.studentName}</td>
              <td>{d.date}</td>
              <td>{d.status}</td>
            </tr>

          ))}

        </tbody>

      </table>

    </div>

  );

}

export default Attendance;