<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css" href="CSS/sideBar.css">
<link rel="stylesheet" type="text/css" href="CSS/viewEmployee.css">


</head>
<c:set var="loggedInHrId" value="${sessionScope.hrId}" />

<body>
 <div class="sidebar">
    <div class="logo">Employee MS</div>
    <a href="hrDashboard.jsp">Dashboard</a>
    <a href="#" >Employees</a>
    <a href="#">Departments</a>
    <a href="#">Leaves</a>
    <a href="#">Settings</a>
    
</div>
<div class="container">
        <h2>Manage Employees</h2>

        <div class="top-bar">
            <input type="text" placeholder="Search By Employee ID" id="searchInput" class="search-box">
            <button class="add-btn" onclick="window.location.href='addEmployee'" >Add New Employee</button>
        </div>

        <table id="employeeTable">
            <thead>
                <tr>
                    <th>Employee Id</th>
                    <th>Profile Pic</th>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Contact Number</th>
                  	<th>Department</th>
                  	<th>Job role</th>
                  	<th>UserName</th>
                  	<th>View</th>
       				<th>Edit</th>
      				<th>Delete</th>
                  	
                </tr>
            </thead>
            <tbody>
            <c:forEach var="emp" items="${employee}">
            <tr>
					<td>${emp.employeeId}</td>
					<td>
   					 <c:if test="${not empty emp.base64Image}">
       				 <img src="data:image/jpeg;base64,${emp.base64Image}" alt="Profile Pic" width="50" height="50"/>
    				</c:if>
					</td>
					<td>  ${emp.firstName}     </td>
					<td>  ${emp.lastName}    	</td>
					<td>  ${emp.contactNumber} </td>
					<td>  ${emp.department}    </td>
					<td>  ${emp.role}          </td>
					<td>  ${emp.username}  	 </td>
				
					
					  <td>
					  <form action="singleEmployeeView" method="post">
					  <input type="hidden" name="employeeId" value="${emp.employeeId}">
                        <button class="view" type="submit">View</button>
                    
                      </form>
                        </td>  
                        <td>
                        <form action="updateEmployee.jsp" method="post">
                        <input type="hidden" name="employeeId" value="${emp.employeeId }">
                       
                        <input type="hidden" name="nic" value="${emp.nic }">
                        <input type="hidden" name="firstName" value="${emp.firstName }">
                        <input type="hidden" name="lastName" value="${emp.lastName }">
                        <input type="hidden" name="dob" value="${emp.dob }">
                        <input type="hidden" name="age" value="${emp.age }">
                        <input type="hidden" name="gender" value="${emp.gender}">
                        <input type="hidden" name="privateEmail" value="${emp.privateEmail }">
                        <input type="hidden" name="contactNumber" value="${emp.contactNumber }">
                        <input type="hidden" name="jobRole" value="${emp.role}">
                        <input type="hidden" name="department" value="${emp.department }">
                        <input type="hidden" name="doj" value="${emp.doj }">
                        <input type="hidden" name="workEmail" value="${emp.username}">
						<input type="hidden" name="workPassword" value="${emp.password}">

                        
                	    <c:choose>
     					 <c:when test="${emp.addedByHR == loggedInHrId}">
       					 <button class="edit" type="submit">Edit</button> <!-- Enabled -->
    					  </c:when>
    					<c:otherwise>
      				  <button class="edit" type="button" disabled style="opacity: 0.6; cursor: not-allowed;">Edit</button> <!-- Disabled -->
     				 </c:otherwise>
  					  </c:choose>
                        </form>
                        </td>
                        <td>
                        <form action="DeleteEmployee" method="post" onsubmit="return confirmDelete();">
                        <input type="hidden" name="employeeId" value="${emp.employeeId}">
                        <c:choose>
 						<c:when test="${emp.addedByHR == loggedInHrId}">
    					<button class="delete" type="submit">Delete</button>
  						</c:when>
  						<c:otherwise>
   						<button class="delete" type="button" disabled style="opacity: 0.6; cursor: not-allowed;">Delete</button>
  							</c:otherwise>
								</c:choose>

                       </form>
                    </td>
					        
            
            
            
            </tr>
            
            </c:forEach>
               
            </tbody>
        </table>
    </div>
    <script>
    document.addEventListener("DOMContentLoaded", function () {
      var searchInput = document.getElementById("searchInput");

        searchInput.addEventListener("keyup", function () {
           var filter = searchInput.value.trim().toLowerCase();
           var rows = document.querySelectorAll("#employeeTable tbody tr");

            rows.forEach(row => {
            	var empIdCell = row.cells[0]; // 0 = Employee ID column
                if (empIdCell) {
                	var empId = empIdCell.textContent.trim().toLowerCase();
                    console.log("EMPLOYEE ID:", empId, "| Filter:", filter); //  Now empId is defined
                    row.style.display = empId.includes(filter) ? "" : "none";
                }
            });
        });
    });

    function confirmDelete() {
        return confirm("Are you sure you want to remove this employee?");
    }
</script>
    

</body>
</html>