package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class QryInsertarObras {

    private ConexionDB conexionDB;
    private Connection con;

    /**
     * Inserta una nueva obra en la base de datos.
     * @param codObra Código de la obra
     * @param descripcion Descripción de la obra
     * @param fechaTermina Fecha de terminación (AAAAMMDD)
     * @param descuento El valor del descuento
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean insertarObra(String codObra, String descripcion, String fechaTermina, int descuento) {
        boolean insertado = false;
        Statement stmt = null;

        try {
            conexionDB = new ConexionDB();
            con = conexionDB.conex;
            stmt = con.createStatement();

            if (fechaTermina == null || fechaTermina.trim().isEmpty()) {
                fechaTermina = "21001231";
            }

            // --- SQL CORREGIDO ---
            String sql = "INSERT INTO OBRAS (COD_OBRA, DESCRIPCION, FEC_TERMINA, DESCUENTO) VALUES ("
                    + "'" + codObra + "', "
                    + "'" + descripcion + "', "
                    + "'" + fechaTermina + "', "
                    + descuento + ")"; // <-- Añadido el descuento

            System.out.println("Ejecutando SQL: " + sql);

            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                insertado = true;
                System.out.println("Obra con código " + codObra + " insertada correctamente.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(QryInsertarObras.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryInsertarObras.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return insertado;
    }
}