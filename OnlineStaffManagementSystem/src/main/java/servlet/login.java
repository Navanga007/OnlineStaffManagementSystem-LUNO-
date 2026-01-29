package servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession; // ✅ Added

import model.HRManager;
import services.hrService;

@WebServlet("/login")
public class login extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public login() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("hremail");
        String password = request.getParameter("hrpassword");
        

        HRManager hrManager = new HRManager();
        hrManager.setHusename(email);
        hrManager.setHpassword(password);

        hrService service = new hrService();
        boolean status = service.validate(hrManager);

        if (status) {
          
            hrManager = service.getHRDetails(email);
            if (hrManager != null) {
                HttpSession session = request.getSession();
                session.setAttribute("hrId", hrManager.getHR_ID());  
                session.setAttribute("hrName", hrManager.getName());
            }

            RequestDispatcher dispatcher = request.getRequestDispatcher("hrDashboard.jsp");
            dispatcher.forward(request, response);
        } else {
            request.setAttribute("errorMessage", "Invalid credentials");
            RequestDispatcher dispatcher = request.getRequestDispatcher("hrLogin.jsp");
            dispatcher.forward(request, response);
        }
    }
}
