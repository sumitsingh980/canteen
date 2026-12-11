package canteen;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet({"/login", "/register", "/logout"})
public class AuthServlet extends HttpServlet {
    protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
        if (q.getServletPath().equals("/logout")) {
            q.getSession().invalidate();
            s.sendRedirect("login");
        } else q.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(q, s);
    }
    protected void doPost(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
        String email = q.getParameter("email"), pass = q.getParameter("password");
        try {
            if (q.getServletPath().equals("/register")) {
                String name = q.getParameter("name");
                if (name == null || name.isBlank() || email == null || !email.contains("@") || pass == null || pass.length() < 6)
                    q.setAttribute("msg", "Enter a name, valid email and 6+ character password.");
                else {
                    DB.update("INSERT INTO users(name,email,password) VALUES(?,?,SHA2(?,256))", name.trim(), email, pass);
                    q.setAttribute("msg", "Registered. Please log in.");
                }
            } else {
                var rows = DB.query("SELECT id,name,role FROM users WHERE email=? AND password=SHA2(?,256)", email, pass);
                if (!rows.isEmpty()) {
                    q.getSession().setAttribute("user", rows.get(0));
                    q.changeSessionId();
                    s.sendRedirect(rows.get(0).get("role").equals("admin") ? "admin" : "menu");
                    return;
                }
                q.setAttribute("msg", "Wrong email or password.");
            }
        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            q.setAttribute("msg", "That email is already registered.");
        } catch (Exception e) { throw new ServletException(e); }
        doGet(q, s);
    }
}
