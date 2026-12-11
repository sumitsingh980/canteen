package canteen;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Map;

@WebServlet({"/menu", "/orders"})
public class OrderServlet extends HttpServlet {
    private Object uid(HttpServletRequest q) {
        return ((Map<?, ?>) q.getSession().getAttribute("user")).get("id");
    }
    protected void doGet(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
        String view = q.getServletPath().substring(1), k = q.getParameter("q");
        try {
            if (view.equals("menu"))
                q.setAttribute("rows", DB.query("SELECT * FROM menu WHERE name LIKE ?", "%" + (k == null ? "" : k) + "%"));
            else
                q.setAttribute("rows", DB.query("SELECT * FROM orders WHERE user_id=? ORDER BY id DESC", uid(q)));
        } catch (Exception e) { throw new ServletException(e); }
        q.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp").forward(q, s);
    }
    protected void doPost(HttpServletRequest q, HttpServletResponse s) throws ServletException, IOException {
        String action = q.getParameter("action");
        try {
            int id = Integer.parseInt(q.getParameter("id"));
            if ("cancel".equals(action))
                DB.update("DELETE FROM orders WHERE id=? AND user_id=? AND status='Pending'", id, uid(q));
            else {
                int qty = Integer.parseInt(q.getParameter("qty"));
                if (qty < 1 || qty > 10) { s.sendError(400, "Quantity must be 1 to 10"); return; }
                if ("update".equals(action))
                    DB.update("UPDATE orders SET qty=? WHERE id=? AND user_id=? AND status='Pending'", qty, id, uid(q));
                else
                    DB.update("INSERT INTO orders(user_id,item,price,qty,pickup) SELECT ?,name,price,?,? FROM menu WHERE id=?",
                        uid(q), qty, java.time.LocalTime.parse(q.getParameter("pickup")).toString(), id);
            }
        } catch (Exception e) { throw new ServletException(e); }
        s.sendRedirect("orders");
    }
}
