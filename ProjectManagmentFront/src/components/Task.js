import React, { Component } from "react";
import FormCreateTask from "./CreateTask";
import FormUpdateTask from "./UpdateTask";
import ListTasks from "./ListTasks";
import { Routes, Route, NavLink } from "react-router-dom";

class Task extends Component {
  render() {
    return (
      <div>
        <div className="links">
          <NavLink to="./list" className="buttonLinks">
            List of Tasks
          </NavLink>
          <NavLink to="./create" className="buttonLinks">
            Create a Task
          </NavLink>
        </div>
        <div>
          <Routes>
            <Route path="list/*" element={<ListTasks />} />
            <Route path="create" element={<FormCreateTask />} />
            <Route path="update/*" element={<FormUpdateTask />} />
          </Routes>
        </div>
      </div>
    );
  }
}

export default Task;
