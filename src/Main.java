import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "RIBERA";
        String password = "ribera";
        String letra = "P";

        String sql = "SELECT * FROM empleado2 WHERE nombre LIKE ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + letra + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre = rs.getString("nombre");
                    double salario = rs.getDouble("salario");

                    System.out.println("id: " + id);
                    System.out.println("Nombre: " + nombre);
                    System.out.println("Salario: " + salario);
                    System.out.println();
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
