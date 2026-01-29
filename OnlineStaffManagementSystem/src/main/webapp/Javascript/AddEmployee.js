document.addEventListener("DOMContentLoaded", function () {
    var form = document.querySelector("form");
    var nicField = document.getElementById("nic");
    var dobInput = document.querySelector("input[name='dob']");
    var ageInput = document.getElementById("age");
    var departmentSelect = document.getElementById("department");
    var jobRoleSelect = document.getElementById("jobRole");
    var dojInput = document.getElementById("doj");

    // Validate NIC
    form.addEventListener("submit", function (e) {
        var nicRegex = /^([0-9]{9}[vV]|[0-9]{12})$/;

        if (!nicRegex.test(nicField.value.trim())) {
            e.preventDefault();
            alert("Invalid NIC / Passport Number.\nIt must be 9 digits + V/v or 12 digits.");
            return;
        }

        if (!confirm("Are you sure you want to add this employee?")) {
            e.preventDefault();
        }
    });

    // Calculate age
    dobInput.addEventListener("change", function () {
        var dob = new Date(this.value);
        var today = new Date();

        var age = today.getFullYear() - dob.getFullYear();
        var m = today.getMonth() - dob.getMonth();

        if (m < 0 || (m === 0 && today.getDate() < dob.getDate())) {
            age--;
        }

        if (!isNaN(age)) {
            ageInput.value = age;
        } else {
            ageInput.value = "";
        }
    });

    // Trigger age calculation if DOB already has a value
    if (dobInput.value) {
        dobInput.dispatchEvent(new Event("change"));
    }

    // Department -> Job Role Mapping
    var jobRolesByDepartment = {
        "Development": ["Software Engineer", "Techlead"],
        "QA": ["QA Engineer"],
        "UI/UX": ["UI Designer"],
        "DevOps": ["DevOps Engineer"],
        "IT Support": ["IT Support Technician"],
        "Project Management": ["Project Manager"],
        "Security": ["Security Analyst"],
        "Database": ["Database Administrator"]
    };

    // Filter job roles when department changes
    departmentSelect.addEventListener("change", function () {
        var selectedDept = this.value;
        jobRoleSelect.innerHTML = '<option value="">-- Select Job Role --</option>';

        if (jobRolesByDepartment[selectedDept]) {
            jobRolesByDepartment[selectedDept].forEach(function (role) {
                var option = document.createElement("option");
                option.value = role;
                option.textContent = role;
                jobRoleSelect.appendChild(option);
            });
        }
    });

    // Prevent past dates for DOJ
    dojInput.addEventListener("change", function () {
        var selectedDate = new Date(this.value);
        var today = new Date();
        today.setHours(0, 0, 0, 0);

        if (selectedDate < today) {
            alert("Date of Joining cannot be in the past. Please select today or a future date.");
            this.value = "";
        }
    });
});
var workEmailInput = document.getElementById("workEmail");
var emailError = document.getElementById("emailError");

// Pattern: first initial + last name + @luno.lk
var usernamePattern = /^[a-z]{1}[a-z]+@luno\.lk$/;

workEmailInput.addEventListener("input", function () {
    var email = workEmailInput.value.trim();

    if (usernamePattern.test(email)) {
        emailError.style.display = "none";
        workEmailInput.setCustomValidity("");
    } else {
        emailError.style.display = "block";
        workEmailInput.setCustomValidity("Invalid email format");
    }
});



