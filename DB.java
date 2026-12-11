package canteen;
import java.sql.*;
import java.util.*;

public class DB {
    static final String URL = "jdbc:mysql://localhost:3306/canteen";
    static final String USER = "root", PASS = "root"; // change to yours

    private static Connection open() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
    private static PreparedStatement prep(Connection c, String sql, Object[] args) throws SQLException {
        PreparedStatement p = c.prepareStatement(sql);
        for (int i = 0; i < args.length; i++) p.setObject(i + 1, args[i]);
        return p;
    }
    static List<Map<String, Object>> query(String sql, Object... args) throws Exception {
        try (Connection c = open(); PreparedStatement p = prep(c, sql, args); ResultSet r = p.executeQuery()) {
            List<Map<String, Object>> rows = new ArrayList<>();
            ResultSetMetaData m = r.getMetaData();
            while (r.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= m.getColumnCount(); i++) row.put(m.getColumnLabel(i), r.getObject(i));
                rows.add(row);
            }
            return rows;
        }
    }
    static int update(String sql, Object... args) throws Exception {
        try (Connection c = open(); PreparedStatement p = prep(c, sql, args)) { return p.executeUpdate(); }
    }
}
