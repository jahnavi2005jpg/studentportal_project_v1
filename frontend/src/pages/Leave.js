import { useEffect, useState } from "react";
import axios from "axios";

function Leave() {

  const [name, setName] = useState("");
  const [reason, setReason] = useState("");
  const [date, setDate] = useState("");

  const [list, setList] = useState([]);

  const load = () => {
    axios.get("http://localhost:8080/leave")
      .then(res => setList(res.data));
  };

  useEffect(() => {
    load();
  }, []);

  const add = () => {
    axios.post("http://localhost:8080/leave", {
      name: name,
      reason: reason,
      date: date,
      status: "Pending"
    }).then(() => {
      load();
    });
  };

  return (
    <div>

      <h2>Leave</h2>

      <input
        placeholder="Name"
        onChange={e => setName(e.target.value)}
      />

      <input
        placeholder="Reason"
        onChange={e => setReason(e.target.value)}
      />

      <input
        placeholder="Date"
        onChange={e => setDate(e.target.value)}
      />

      <button onClick={add}>
        Add
      </button>

      <hr />

      {list.map(x => (
        <div key={x.id}>
          {x.name} | {x.reason} | {x.date} | {x.status}
        </div>
      ))}

    </div>
  );
}

export default Leave;