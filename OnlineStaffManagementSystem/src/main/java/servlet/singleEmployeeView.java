package servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Employee;
import services.EmployeeService;


@WebServlet("/singleEmployeeView")
public class singleEmployeeView extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public singleEmployeeView() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Employee emp = new Employee();
		emp.setEmployeeId(request.getParameter("employeeId"));
		EmployeeService service =new EmployeeService();
		
		Employee Employee = service.singleDataButton(emp);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("employeeProfile.jsp");
		request.setAttribute("employee", Employee);
		dispatcher.forward(request, response);
	}

}
