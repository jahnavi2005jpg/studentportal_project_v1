import React, { useState, useEffect } from "react";
import axios from "axios";

function Marks() {

  const role = localStorage.getItem("role");

  const [marks, setMarks] = useState([]);
  const [name, setName] = useState("");
  const [score, setScore] = useState("");

  useEffect(() => {
    load();
  }, []);

  const load = () => {
    axios.get("http://localhost:8080/marks")
      .then(res => setMarks(res.data));
  };

  const add = () => {
    axios.post("http://localhost:8080/marks", {
      name,
      score
    }).then(() => load());
  };

  return (
    <div>

      <h2>Marks</h2>

      {(role === "ADMIN" || role === "TEACHER") && (
        <>
          <input placeholder="Name" onChange={e => setName(e.target.value)} />
          <input placeholder="Score" onChange={e => setScore(e.target.value)} />
          <button onClick={add}>Add</button>
        </>
      )}

      <table border="1">
        <tbody>
          {marks.map(m => (
            <tr key={m.id}>
              <td>{m.name}</td>
              <td>{m.score}</td>
            </tr>
          ))}
        </tbody>
      </table>

    </div>
  );
}

export default Marks;