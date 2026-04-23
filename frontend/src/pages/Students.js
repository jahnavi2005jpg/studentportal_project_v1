import React, { useState, useEffect } from "react";
import axios from "axios";

function Students() {

  const role = localStorage.getItem("role");
  const username = localStorage.getItem("username");

  const [name, setName] = useState("");
  const [students, setStudents] = useState([]);

  useEffect(() => {
    load();
  }, []);

  const load = () => {

    if (role === "STUDENT") {

      axios.get(
        "http://localhost:8080/students/byUser/" + username
      ).then(res => setStudents(res.data));

    }

    else {

      axios.get(
        "http://localhost:8080/students"
      ).then(res => setStudents(res.data));

    }

  };


  const addStudent = () => {

    axios.post(
      "http://localhost:8080/students",
      {
        name: name,
        username: name,
        email: "",
        department: ""
      }
    ).then(() => {
      load();
      setName("");
    });

  };


  return (

    <div>

      <h2>Students</h2>

      {role === "ADMIN" && (

        <div>

          <input
            value={name}
            onChange={e => setName(e.target.value)}
            placeholder="Name"
          />

          <button onClick={addStudent}>
            Add
          </button>

        </div>

      )}

      <table border="1">

        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Department</th>
            <th>Username</th>
          </tr>
        </thead>

        <tbody>

          {students.map(s => (

            <tr key={s.id}>
              <td>{s.id}</td>
              <td>{s.name}</td>
              <td>{s.email}</td>
              <td>{s.department}</td>
              <td>{s.username}</td>
            </tr>

          ))}

        </tbody>

      </table>

    </div>

  );

}

export default Students;