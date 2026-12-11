package canteen;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Map;

@WebFilter({"/menu", "/orders", "/admin"})
public class AuthFilter extends HttpFilter {
    protected void doFilter(HttpServletRequest q, HttpServletResponse s, FilterChain chain) throws IOException, ServletException {
        var user = (Map<?, ?>) q.getSession().getAttribute("user");
        if (user == null || (q.getServletPath().equals("/admin") && !"admin".equals(user.get("role"))))
            s.sendRedirect("login");
        else chain.doFilter(q, s);
    }
}
