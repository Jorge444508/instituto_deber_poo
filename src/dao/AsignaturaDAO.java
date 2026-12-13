package dao;

import conexiones.conectorMysql;
import modelos.Asignatura;

import java.sql.*;

public class AsignaturaDAO {
    private conectorMysql mySQL=new conectorMysql();

    public void ConsultarAsignatiras(){
        String sql="SELECT * FROM asignaturas;";
        try {
            Connection conexion=mySQL.conectar();
            Statement sentencia= conexion.createStatement();
            ResultSet resultado= sentencia.executeQuery(sql);

            while (resultado.next()){
                System.out.println(
                        resultado.getInt("id")+"|"+
                                resultado.getString("codigo") +"|"+
                                resultado.getString("nombre") +"|"+
                                resultado.getInt("creditos") +"|"+
                                resultado.getInt("horas"));
            }
            resultado.close();
            sentencia.close();
            conexion.close();
        }catch (SQLException a){
            System.out.println(a.getMessage());
        }
    }

    public void InsertarMaterias(Asignatura asignatura){
        String sql="SELECT * FROM asignaturas;"+
                "(codigo, nombre, creditos, horas)"+
                "VALUES (?,?,?.?)";
        try {
            Connection conexion=mySQL.conectar();
            PreparedStatement sentecia=conexion.prepareStatement(sql);

            sentecia.setString(1,asignatura.getCodigo());
            sentecia.setString(2,asignatura.getNombreA());
            sentecia.setInt(3,asignatura.getCreditos());
            sentecia.setInt(4,asignatura.getHoras());

            sentecia.executeUpdate();

            conexion.close();
            sentecia.close();
        }catch (SQLException a){
            System.out.println(a.getMessage());
        }
    }
}
