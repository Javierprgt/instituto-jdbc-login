package dao;

import conexiones.conectorMysql;
import modelos.Asignatura;
import java.sql.PreparedStatement;

import java.sql.*;

public class AsignaturaDAO {

    private conectorMysql mysql = new conectorMysql();

    public void consultarAsignaturas(){
        String sql = "SELECT * FROM asignaturas";

        try {
            Connection conexion = mysql.conectar();
            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery(sql);

            while (resultado.next()){
                System.out.println("| "+
                        resultado.getInt("id")+" | "+
                        resultado.getString("codigo")+" | "+
                        resultado.getString("nombre")+" | "+
                        resultado.getInt("creditos")+" | "+
                        resultado.getInt("horas")+" | "
                );
            }

            resultado.close();
            sentencia.close();
            conexion.close();;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    public void insertarAsignatura(Asignatura asignatura){
        String sql = "INSERT INTO asignaturas " +
                "(codigo, nombre, creditos, horas) " +
                "VALUES (?,?,?,?)";

        try {
            Connection conexion = mysql.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);

            sentencia.setString(1,asignatura.getCodigo());
            sentencia.setString(2,asignatura.getNombre());
            sentencia.setInt(3,asignatura.getCreditos());
            sentencia.setInt(4,asignatura.getHoras());

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Asignatura insertada correctamente.");
            }

            sentencia.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

}
