import { useState } from "react";
import axios from "axios";

function MockTest() {

  const [name, setName] = useState("");
  const [subject, setSubject] = useState("");
  const [marks, setMarks] = useState("");
  const [msg, setMsg] = useState("");

  const submit = () => {

    axios.post("http://localhost:8080/mocktest", {
      name,
      subject,
      marks,
      result: "Pending"
    })
    .then(() => {

      setMsg("Mock test saved");

      setName("");
      setSubject("");
      setMarks("");

    });

  };

  return (

    <div>

      <h2>Mock Test</h2>

      {msg && <p>{msg}</p>}

      <input
        placeholder="Name"
        value={name}
        onChange={(e)=>setName(e.target.value)}
      />

      <br/>

      <input
        placeholder="Subject"
        value={subject}
        onChange={(e)=>setSubject(e.target.value)}
      />

      <br/>

      <input
        placeholder="Marks"
        value={marks}
        onChange={(e)=>setMarks(e.target.value)}
      />

      <br/>

      <button onClick={submit}>
        Save
      </button>

    </div>

  );

}

export default MockTest;