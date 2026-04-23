import { useState } from "react";
import axios from "axios";

function NightOut() {

  const [name, setName] = useState("");
  const [reason, setReason] = useState("");
  const [date, setDate] = useState("");
  const [msg, setMsg] = useState("");

  const submit = () => {

    axios.post("http://localhost:8080/nightout", {
      name,
      reason,
      date,
      status: "Pending"
    }).then(() => {

      setMsg("Night out request sent");

      setName("");
      setReason("");
      setDate("");

    });

  };

  return (

    <div>

      <h2>Night Out</h2>

      {msg && <p>{msg}</p>}

      <input
        placeholder="Name"
        value={name}
        onChange={(e)=>setName(e.target.value)}
      />

      <br/>

      <input
        placeholder="Reason"
        value={reason}
        onChange={(e)=>setReason(e.target.value)}
      />

      <br/>

      <input
        placeholder="Date"
        value={date}
        onChange={(e)=>setDate(e.target.value)}
      />

      <br/>

      <button onClick={submit}>
        Submit
      </button>

    </div>

  );

}

export default NightOut;