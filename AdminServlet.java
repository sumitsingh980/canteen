package canteen;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
        String k = q.getParameter("q");
        try {
            q.setAttribute("items", DB.query("SELECT * FROM menu WHERE name LIKE ?", "%" + (k == null ? "" : k) + "%"));
            q.setAttribute("orders", DB.query("SELECT o.*,u.name FROM orders o JOIN users u ON u.id=o.user_id ORDER BY pickup"));
        } catch (Exception e) { throw new ServletException(e); }
        q.getRequestDispatcher("/WEB-INF/views/admin.jsp").forward(q, s);
    }
    protected void doPost(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
        q.setCharacterEncoding("UTF-8");
        String a = q.getParameter("action"), name = q.getParameter("name"), id = q.getParameter("id");
        try {
            if (a.equals("delete")) DB.update("DELETE FROM menu WHERE id=?", id);
            else if (a.equals("ready")) DB.update("UPDATE orders SET status='Ready' WHERE id=?", id);
            else {
                BigDecimal price = new BigDecimal(q.getParameter("price"));
                if (name.isBlank() || price.signum() <= 0) { s.sendError(400, "Invalid item"); return; }
                if (a.equals("add")) DB.update("INSERT INTO menu(name,price) VALUES(?,?)", name, price);
                else DB.update("UPDATE menu SET name=?,price=? WHERE id=?", name, price, id);
            }
        } catch (Exception e) { throw new ServletException(e); }
        s.sendRedirect("admin");
    }
}
