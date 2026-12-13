package modelos;

public class Estudiante {
    private int id,edad;
    private String nombre,apellido,carrera;
    private double promedio;

    public Estudiante( String nombre, String apellido, String carrera, int edad, double promedio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.carrera = carrera;
        this.edad = edad;
        this.promedio = promedio;
    }


    public int getEdad() {
        return edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCarrera() {
        return carrera;
    }

    public double getPromedio() {
        return promedio;
    }


}

