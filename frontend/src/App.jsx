
import { useState } from 'react';
import './App.css';

function App() {
  const [student, setStudent] = useState({
    name: '',
    cgpa: '',
    attendance: '',
    backlogs: '',
    skillScore: ''
  });

  const [result, setResult] = useState(null);

  function handleChange(event) {
    const { name, value } = event.target;

    setStudent({
      ...student,
      [name]: value
    });

    setResult(null);
  }

  function analyzeEligibility(event) {
    event.preventDefault();

    if (
      !student.name.trim() ||
      student.cgpa === '' ||
      student.attendance === '' ||
      student.backlogs === '' ||
      student.skillScore === ''
    ) {
      alert('Please fill in all student details.');
      return;
    }

    const cgpa = Number(student.cgpa);
    const attendance = Number(student.attendance);
    const backlogs = Number(student.backlogs);
    const skillScore = Number(student.skillScore);

    if (
      cgpa < 0 || cgpa > 10 ||
      attendance < 0 || attendance > 100 ||
      backlogs < 0 || !Number.isInteger(backlogs) ||
      skillScore < 0 || skillScore > 100
    ) {
      alert('Please enter valid student details.');
      return;
    }

    const reasons = [];

    if (cgpa < 6.5) reasons.push('CGPA is below 6.5');
    if (attendance < 75) reasons.push('Attendance is below 75%');
    if (backlogs > 0) reasons.push('Student has active backlogs');
    if (skillScore < 60) reasons.push('Skill score is below 60');

    setResult({
      eligible: reasons.length === 0,
      reasons: reasons
    });
  }

  return (
    <div className="app">
      <header className="navbar">
        <h2>PlaceTrack</h2>
        <span>Placement Eligibility System</span>
      </header>

      <main className="dashboard">
        <section className="welcome">
          <h1>Placement Dashboard</h1>
          <p>Analyze student eligibility for campus placements.</p>
        </section>

        <section className="stats">
          <div className="stat-card">
            <h3>Total Students</h3>
            <p>120</p>
          </div>

          <div className="stat-card">
            <h3>Eligible Students</h3>
            <p>85</p>
          </div>

          <div className="stat-card">
            <h3>Not Eligible</h3>
            <p>35</p>
          </div>
        </section>

		<section className="student-section">
		  <h2>Student Records</h2>
		  <p>Overview of registered students.</p>

		  <div className="table-container">
		    <table className="student-table">
		      <thead>
		        <tr>
		          <th>ID</th>
		          <th>Name</th>
		          <th>CGPA</th>
		          <th>Attendance</th>
		          <th>Backlogs</th>
		          <th>Skill Score</th>
		        </tr>
		      </thead>

		      <tbody>
		        <tr>
		          <td>1</td>
		          <td>Pranav</td>
		          <td>9.25</td>
		          <td>75%</td>
		          <td>0</td>
		          <td>5</td>
		        </tr>
		        <tr>
		          <td>2</td>
		          <td>Rahul</td>
		          <td>8.50</td>
		          <td>85%</td>
		          <td>0</td>
		          <td>85</td>
		        </tr>
		        <tr>
		          <td>3</td>
		          <td>Amit</td>
		          <td>6.20</td>
		          <td>70%</td>
		          <td>1</td>
		          <td>55</td>
		        </tr>
		        <tr>
		          <td>4</td>
		          <td>Sneha</td>
		          <td>9.00</td>
		          <td>92%</td>
		          <td>0</td>
		          <td>95</td>
		        </tr>
		        <tr>
		          <td>5</td>
		          <td>Priya</td>
		          <td>7.50</td>
		          <td>80%</td>
		          <td>0</td>
		          <td>70</td>
		        </tr>
		      </tbody>
		    </table>
		  </div>
		</section>

        <section className="student-section">
          <h2>Student Eligibility Analysis</h2>
          <p>Enter student details to analyze placement eligibility.</p>
		  
		 

          <form className="student-form" onSubmit={analyzeEligibility}>
            <div className="form-group">
              <label>Student Name</label>
              <input name="name" type="text" placeholder="Enter student name"
                value={student.name} onChange={handleChange} />
            </div>

            <div className="form-group">
              <label>CGPA</label>
              <input name="cgpa" type="number" placeholder="0-10"
                min="0" max="10" step="0.01"
                value={student.cgpa} onChange={handleChange} />
            </div>

            <div className="form-group">
              <label>Attendance (%)</label>
              <input name="attendance" type="number" placeholder="0-100"
                min="0" max="100"
                value={student.attendance} onChange={handleChange} />
            </div>

            <div className="form-group">
              <label>Number of Backlogs</label>
              <input name="backlogs" type="number" placeholder="Enter backlogs"
                min="0"
                value={student.backlogs} onChange={handleChange} />
            </div>

            <div className="form-group">
              <label>Skill Score</label>
              <input name="skillScore" type="number" placeholder="0-100"
                min="0" max="100"
                value={student.skillScore} onChange={handleChange} />
            </div>

            <button type="submit" className="analyze-btn">
              Analyze Eligibility
            </button>
          </form>

          {result && (
            <div className={`result-box ${result.eligible ? 'eligible' : 'not-eligible'}`}>
              <h3>
                {result.eligible ? 'Eligible for Placement!' : 'Not Eligible for Placement'}
              </h3>

              {result.eligible ? (
                <p>Congratulations! The student meets all eligibility criteria.</p>
              ) : (  
                <ul>
                  {result.reasons.map((reason, index) => (
                    <li key={index}>{reason}</li>
                  ))}
                </ul>
              )}
            </div>
          )}
        </section>
      </main>
    </div>
  );
}

export default App;

