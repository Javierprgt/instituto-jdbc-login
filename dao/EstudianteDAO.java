package dao;

import conexiones.conectorMysql;
import modelos.Estudiante;
import java.sql.PreparedStatement;

import java.sql.*;

public class EstudianteDAO {
    private conectorMysql mysql = new conectorMysql();

    public void consultarEstudiantes(){
        String sql = "SELECT * FROM estudiantes";
        try {
            Connection conexion = mysql.conectar();
            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery(sql);

            while (resultado.next()){
                System.out.println("| "+
                        resultado.getInt("id")+" | "+
                        resultado.getString("Nombre")+" | "+
                        resultado.getString("Apellido")+" | "+
                        resultado.getString("Carrera")+" | "+
                        resultado.getInt("Edad")+" | "+
                        resultado.getDouble("Promedio")+" | "
                );
            }

            resultado.close();
            sentencia.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void insertarEstudiante(Estudiante estudiante){
        String sql = "INSERT INTO estudiantes " +
                "(nombre, apellido, carrera, edad, promedio) " +
                "Values (?,?,?,?,?)";
        try {
            Connection conexion = mysql.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setString(1,estudiante.getNombre());
            sentencia.setString(2,estudiante.getApellido());
            sentencia.setString(3,estudiante.getCarrera());
            sentencia.setInt(4,estudiante.getEdad());
            sentencia.setDouble(5,estudiante.getPromedio());

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Estudiante insertado correctamente.");
            }

            sentencia.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}
