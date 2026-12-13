package modelos;

public class Asignatura {
    private String codigo;
    private String nombreA;
    private int creditos;
    private int horas;

    public Asignatura(String codigo, String nombreA, int creditos, int horas) {
        this.codigo = codigo;
        this.nombreA = nombreA;
        this.creditos = creditos;
        this.horas = horas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreA() {
        return nombreA;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getHoras() {
        return horas;
    }
}

