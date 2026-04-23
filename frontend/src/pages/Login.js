import React, { useState } from "react";
import axios from "axios";

function Login() {

  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const login = () => {

    axios.post("http://localhost:8080/login", {
      username: username,
      password: password
    })

    .then(res => {

      if (res.data == null) {
        alert("Invalid username or password");
        return;
      }

      const role = res.data.role;

      localStorage.setItem("role", role);
      localStorage.setItem("username", res.data.username);

      // redirect based on role

      if (role === "ADMIN") {
        window.location.href = "/dashboard";
      }

      else if (role === "TEACHER") {
        window.location.href = "/dashboard";
      }

      else if (role === "STUDENT") {
        window.location.href = "/dashboard";
      }

      else {
        alert("Role not found");
      }

    })

    .catch(err => {
      console.log(err);
      alert("Login error");
    });

  };


  return (
    <div>

      <h2>Login</h2>

      <input
        placeholder="Username"
        value={username}
        onChange={(e) => setUsername(e.target.value)}
      />

      <br />

      <input
        type="password"
        placeholder="Password"
        value={password}
        onChange={(e) => setPassword(e.target.value)}
      />

      <br />

      <button onClick={login}>
        Login
      </button>

    </div>
  );
}

export default Login;