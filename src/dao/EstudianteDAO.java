package dao;

import conexiones.conectorMysql;
import modelos.Estudiante;

import java.sql.*;

public class EstudianteDAO {
    private conectorMysql mysql=new conectorMysql();

    public void consultarEstudiantes(){
        String sql="SELECT * FROM estudiantes;";
        try {
            Connection conexion=mysql.conectar();
            Statement sentencia= conexion.createStatement();
            ResultSet resultado= sentencia.executeQuery(sql);

            while (resultado.next()){
                System.out.println(
                        resultado.getInt("id")+"|"+
                                resultado.getString("nombre") +"|"+
                                resultado.getString("apellido") +"|"+
                                resultado.getString("carrera") +"|"+
                                resultado.getInt("edad") +"|"+
                                resultado.getDouble("promedio"));
            }
            resultado.close();
            sentencia.close();
            conexion.close();

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void insetarEstudiante(Estudiante estudia){
        String sql = "INSERT INTO estudiantes " +
                "(nombre, apellido, carrera, edad, promedio) " +
                "VALUES (?,?,?,?,?)";

        try {
            Connection conexion=mysql.conectar();
            PreparedStatement sentecia=conexion.prepareStatement(sql);

            sentecia.setString(1,estudia.getNombre());
            sentecia.setString(2,estudia.getApellido());
            sentecia.setString(3,estudia.getCarrera());
            sentecia.setInt(4,estudia.getEdad());
            sentecia.setDouble(5,estudia.getPromedio());

            sentecia.executeUpdate();

            conexion.close();
            sentecia.close();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}

