
function showCourses() {

    const dataTable = document.getElementById("coursetable");

    fetch("http://localhost:8080/courses")
        .then(response => {
            if (!response.ok) {
                throw new Error("Unable to fetch courses");
            }
            return response.json();
        })
        .then(courses => {

            dataTable.innerHTML = "";

            if (courses.length === 0) {
                dataTable.innerHTML =
                    `<tr><td colspan="4">No courses available</td></tr>`;
                return;
            }

            courses.forEach(course => {

                const row = document.createElement("tr");

                [course.courseid, course.coursename,
                 course.trainer, course.duration].forEach(value => {

                    const cell = document.createElement("td");
                    cell.textContent = value ?? "";
                    row.appendChild(cell);

                });

                dataTable.appendChild(row);
            });
        })
        .catch(error => {
            console.error("Course Error:", error);
            dataTable.innerHTML =
                `<tr><td colspan="4">Unable to load courses. Please try again.</td></tr>`;
        });
}


function showEnrolledStudents() {

    const dataTable = document.getElementById("enrolledtable");

    fetch("http://localhost:8080/enrolled")
        .then(response => {
            if (!response.ok) {
                throw new Error("Unable to fetch enrolled students");
            }
            return response.json();
        })
        .then(students => {

            dataTable.innerHTML = "";

            if (students.length === 0) {
                dataTable.innerHTML =
                    `<tr><td colspan="3">No students enrolled yet</td></tr>`;
                return;
            }

            students.forEach(student => {

                const row = document.createElement("tr");

                [student.name, student.mailid,
                 student.coursename].forEach(value => {

                    const cell = document.createElement("td");
                    cell.textContent = value ?? "";
                    row.appendChild(cell);

                });

                dataTable.appendChild(row);
            });
        })
        .catch(error => {
            console.error("Student Error:", error);
            dataTable.innerHTML =
                `<tr><td colspan="3">Unable to load students. Please try again.</td></tr>`;
        });
}
