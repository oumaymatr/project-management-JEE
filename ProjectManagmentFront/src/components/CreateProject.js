import React, { useState } from "react";
import { createProject } from "../services/projectService";
import { useNavigate } from "react-router-dom";

const CreateProject = () => {
  const [project, setProject] = useState({
    code: "",
    description: "",
    startDate: "",
  });

  const navigate = useNavigate();

  const changeHandler = (event) => {
    const { name, value } = event.target;
  
    // For the date input, update the state with the received string value
    if (name === "startDate") {
      setProject((prevProject) => ({
        ...prevProject,
        [name]: value,
      }));
    } else {
      // For other inputs, update the state directly
      setProject((prevProject) => ({
        ...prevProject,
        [name]: value,
      }));
    }
  };
  
  const createProjectHandler = async (event) => {
    event.preventDefault();

    try {
      // Call the createProject function from projectService
      await createProject(project, (error, data) => {
        if (!error) {
          console.log("Project created successfully");
          console.log("Request Payload:", JSON.stringify(project));

          // Redirect to the "/list" route
          navigate("../list");
        } else {
          console.error("Error creating project:", error);
        }
      });
    } catch (error) {
      console.error("Error creating project:", error);
    }
  };

  const { code, description, startDate } = project;

  return (
    <div>
      <h1>Creation of a new Project</h1>

      <form onSubmit={createProjectHandler}>
        <label>
          Project Code :
          <input className="form-input"
            type="text"
            name="code"
            required
            value={code}
            onChange={changeHandler}
          />
        </label>
        <label>
          Project Description :
          <input className="form-input"
            type="text"
            name="description"
            required
            value={description}
            onChange={changeHandler}
          />
        </label>
        <label>
          Start Date :
          <input className="form-input"
            type="date"
            name="startDate"
            required
            value={startDate}
            onChange={changeHandler}
          />
        </label>
        <button class="btn btn-primary" type="submit">Create Project</button>
      </form>
    </div>
  );
};

export default CreateProject;
