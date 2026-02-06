/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class QryInsertarServicio {

    private ConexionDB conexionDB;
    private Connection con;

    /**
     * Inserta un nuevo servicio en la tabla SERVICIOS.
     * @param nif NIF del trabajador
     * @param codObra Código de la obra
     * @param fecha Fecha en formato YYYYMMDD
     * @param horaEnt Hora de entrada (HHMM)
     * @param horaSal Hora de salida (HHMM)
     * @return true si se insertó correctamente
     */
    public boolean insertarServicio(String nif, String codObra, String fecha, String horaEnt, String horaSal) {
        boolean insertado = false;
        Statement stmt = null;

        try {
            // 1. Conectar a la base de datos
            conexionDB = new ConexionDB();
            con = conexionDB.conex;
            stmt = con.createStatement();

            // 2. Crear la consulta SQL
            // Nota: Según tu estructura, la tabla es SERVICIOS y las columnas son las siguientes:
            String sql = "INSERT INTO SERVICIOS (NIF_TRAB, COD_OBRA, FECHA, HORA_ENT, HORA_SAL) VALUES ("
                    + "'" + nif + "', "
                    + "'" + codObra + "', "
                    + "'" + fecha + "', "
                    + "'" + horaEnt + "', "
                    + "'" + horaSal + "')";

            System.out.println("Ejecutando SQL: " + sql);

            // 3. Ejecutar la inserción
            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                insertado = true;
                System.out.println("Servicio insertado correctamente.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(QryInsertarServicio.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            // 4. Cerrar la conexión para liberar recursos
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryInsertarServicio.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return insertado;
    }
}
