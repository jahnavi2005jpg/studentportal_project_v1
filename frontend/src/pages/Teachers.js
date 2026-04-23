import React, { useEffect, useState } from "react";
import axios from "axios";

function Teachers() {

  const [teachers, setTeachers] = useState([]);

  const [name, setName] = useState("");
  const [department, setDepartment] = useState("");
  const [subject, setSubject] = useState("");
  const [phone, setPhone] = useState("");
  const [email, setEmail] = useState("");

  // load teachers
  const loadTeachers = () => {

    axios
      .get("http://localhost:8080/teacher/all")
      .then((res) => {
        setTeachers(res.data);
      });

  };

  useEffect(() => {
    loadTeachers();
  }, []);

  // add teacher
  const addTeacher = () => {

    axios
      .post("http://localhost:8080/teacher/add", {
        name,
        department,
        subject,
        phone,
        email,
      })
      .then(() => {

        loadTeachers();

        setName("");
        setDepartment("");
        setSubject("");
        setPhone("");
        setEmail("");

      });

  };

  // delete teacher
  const deleteTeacher = (id) => {

    axios
      .delete("http://localhost:8080/teacher/delete/" + id)
      .then(() => {
        loadTeachers();
      });

  };

  return (

    <div style={{ padding: 20 }}>

      <h2>Teachers</h2>

      {/* Form */}

      <input
        placeholder="Name"
        value={name}
        onChange={(e) => setName(e.target.value)}
      />

      <input
        placeholder="Department"
        value={department}
        onChange={(e) => setDepartment(e.target.value)}
      />

      <input
        placeholder="Subject"
        value={subject}
        onChange={(e) => setSubject(e.target.value)}
      />

      <input
        placeholder="Phone"
        value={phone}
        onChange={(e) => setPhone(e.target.value)}
      />

      <input
        placeholder="Email"
        value={email}
        onChange={(e) => setEmail(e.target.value)}
      />

      <button onClick={addTeacher}>
        Add Teacher
      </button>

      <br />
      <br />

      {/* Table */}

      <table border="1">

        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Department</th>
            <th>Subject</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>

          {teachers.map((t) => (

            <tr key={t.id}>

              <td>{t.id}</td>
              <td>{t.name}</td>
              <td>{t.department}</td>
              <td>{t.subject}</td>
              <td>{t.phone}</td>
              <td>{t.email}</td>

              <td>

                <button
                  onClick={() => deleteTeacher(t.id)}
                >
                  Delete
                </button>

              </td>

            </tr>

          ))}

        </tbody>

      </table>

    </div>

  );
}

export default Teachers;