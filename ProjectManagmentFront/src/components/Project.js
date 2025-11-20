import React, { Component } from "react";
import FormCreateProject from "./CreateProject";
import FormUpdateProject from "./UpdateProject";
import ListProjects from "./ListProjects";
import { Routes, Route, NavLink } from "react-router-dom";

class Project extends Component {
  render() {
    return (
      <div>
        <div className="links">
          <NavLink to="list" className="buttonLinks">
            List of Projects
          </NavLink>
          <NavLink to="create" className="buttonLinks">
            Create a Project
          </NavLink>
        </div>
        <div>
          <Routes>
            <Route path="list/*" element={<ListProjects />} />
            <Route path="create" element={<FormCreateProject />} />
            <Route path="update/*" element={<FormUpdateProject />} />
          </Routes>
        </div>
      </div>
    );
  }
}

export default Project;
