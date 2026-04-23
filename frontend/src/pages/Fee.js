import { useState, useEffect } from "react";
import axios from "axios";

function Fee() {

  const [list, setList] = useState([]);

  const [name, setName] = useState("");
  const [usn, setUsn] = useState("");
  const [totalFee, setTotalFee] = useState("");
  const [paid, setPaid] = useState("");



  const getAll = () => {
    axios.get("http://localhost:8080/fee")
      .then(res => setList(res.data));
  };


  useEffect(() => {
    getAll();
  }, []);



  const add = () => {

    const due =
      Number(totalFee) - Number(paid);

    axios.post(
      "http://localhost:8080/fee",
      {
        name,
        usn,
        totalFee,
        paid,
        due
      }
    ).then(() => {

      getAll();

      setName("");
      setUsn("");
      setTotalFee("");
      setPaid("");

    });

  };



  const del = (id) => {

    axios.delete(
      "http://localhost:8080/fee/" + id
    ).then(() => getAll());

  };



  return (

    <div>

      <h2>Fee</h2>


      <input
        placeholder="Name"
        value={name}
        onChange={e => setName(e.target.value)}
      />

      <input
        placeholder="USN"
        value={usn}
        onChange={e => setUsn(e.target.value)}
      />

      <input
        placeholder="Total Fee"
        value={totalFee}
        onChange={e => setTotalFee(e.target.value)}
      />

      <input
        placeholder="Paid"
        value={paid}
        onChange={e => setPaid(e.target.value)}
      />


      <button onClick={add}>
        Add
      </button>


      <hr />


      {list.map(f => (

        <div key={f.id}>

          {f.name} |
          {f.usn} |
          {f.totalFee} |
          {f.paid} |
          {f.due}

          <button
            onClick={() => del(f.id)}
          >
            Delete
          </button>

        </div>

      ))}

    </div>

  );

}

export default Fee;