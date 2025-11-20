import './App.css'; 
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar";
import Project from "./components/Project";
import Task from "./components/Task";

const App = () => {
  return (
    <Router>
      <div>
        <Navbar />
        <Routes>
          <Route path="/projects/*" element={<Project />} />
          <Route path="/tasks/*" element={<Task />} />
        </Routes>
      </div>
    </Router>
  );
};

export default App;
