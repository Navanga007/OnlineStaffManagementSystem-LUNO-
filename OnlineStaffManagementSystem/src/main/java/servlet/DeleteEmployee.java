package servlet;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.Employee;
import services.EmployeeService;

@WebServlet("/DeleteEmployee")
public class DeleteEmployee extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public DeleteEmployee() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		
		

		// Get logged-in HR ID from session
		HttpSession session = request.getSession();
		String loggedInHrId = (String) session.getAttribute("hrId");

		EmployeeService empService = new EmployeeService();
		Employee empData = empService.singleDataButton(new Employee());

		// Check if this employee was added by the logged-in HR
		if (!loggedInHrId.equals(empData.getAddedByHR())) {
			request.setAttribute("errorMessage", "You are not authorized to delete this employee.");
			RequestDispatcher dispatcher = request.getRequestDispatcher("viewEmployee.jsp");
			dispatcher.forward(request, response);
			return;
		}

		// Proceed with delete
		empService.deleteEmployee(empData);
		RequestDispatcher dispatcher = request.getRequestDispatcher("ViewEmployee");
		dispatcher.forward(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
}
