package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class QryModificarObras {

    private ConexionDB conexionDB;
    private Connection con;

    public boolean modificarObra(String codObra, String descripcion, String fechaTermina, int descuento) {
        boolean actualizado = false;
        Statement stmt = null;

        try {
            conexionDB = new ConexionDB();
            con = conexionDB.conex;
            stmt = con.createStatement();

            if (fechaTermina == null || fechaTermina.trim().isEmpty()) {
                fechaTermina = "21001231";
            }

            // --- SQL CORREGIDO ---
            String sql = "UPDATE OBRAS SET "
                    + "DESCRIPCION = '" + descripcion + "', "
                    + "FEC_TERMINA = '" + fechaTermina + "', "
                    + "DESCUENTO = " + descuento + " " // <-- Añadido el descuento
                    + "WHERE COD_OBRA = '" + codObra + "'";

            System.out.println("Ejecutando SQL: " + sql);

            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                actualizado = true;
                System.out.println("Obra con código " + codObra + " actualizada correctamente.");
            } else {
                System.out.println("No se encontró ninguna obra con código " + codObra);
            }

        } catch (SQLException ex) {
            Logger.getLogger(QryModificarObras.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryModificarObras.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return actualizado;
    }
}