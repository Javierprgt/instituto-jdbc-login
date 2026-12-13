package modelos;

import java.util.PrimitiveIterator;

public class Asignatura {
    private String codigo;
    private String nombre;
    private int creditos;
    private int horas;

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getHoras() {
        return horas;
    }

    public Asignatura(String codigo, String nombre, int creditos, int horas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.horas = horas;
    }
}
