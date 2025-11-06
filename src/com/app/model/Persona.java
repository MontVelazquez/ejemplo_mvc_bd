package com.app.model;
public class Persona {
    private int id;
    private String curp;
    private String nombre;
    private String primerapellido;
    private String segundoapellido;

    // Constructor vacío
    public Persona() {}

    public int getId() {
        return id;
    }

    public String getCurp() {
        return curp;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrimerapellido() {
        return primerapellido;
    }

    public String getSegundoapellido() {
        return segundoapellido;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrimerapellido(String primerapellido) {
        this.primerapellido = primerapellido;
    }

    public void setSegundoapellido(String segundoapellido) {
        this.segundoapellido = segundoapellido;
    }


}
