package model;

public class Paciente {
    // === ATRIBUTOS ===
    private String nombre;
    private int edad;
    private int identificador;
    private String motivo;
    private String especialidad;
    private int prioridad;
    private String estado;

    // === CONSTRUCTOR ===
    public Paciente(String nombre, int edad, int identificador, String motivo, String especialidad, int prioridad, String estado){
        this.nombre = nombre;
        this.edad = edad;
        this.identificador = identificador;
        this.motivo = motivo;
        this.especialidad = especialidad;
        this.prioridad = prioridad;
        this.estado = estado;
    }

    // === GETTERS & SETTERS ===
    // >> NOMBRE <<
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }

    // >> EDAD <<
    public void setEdad(int edad){
        this.edad = edad;
    }
    public int getEdad(){
        return edad;
    }

    // >> IDENTIFICADOR <<
    public int getIdentificador(){
        return identificador;
    }

    // >> MOTIVO DE CONSULTA <<
    public void setMotivo(String motivo){
        this.motivo = motivo;
    }
    public String getMotivo(){
        return motivo;
    }

    // >> ESPECIALIDAD <<
    public void setEspecialidad(String especialidad){
        this.especialidad = especialidad;
    }
    public String getEspecialidad(){
        return especialidad;
    }

    // >> PRIORIDAD <<
    public void setPrioridad(int prioridad){
        this.prioridad = prioridad;
    }
    public int getPrioridad(){
        return prioridad;
    }

    // >> ESTADO <<
    public void setEstado(String estado){
        this.estado = estado;
    }
    public String getEstado(){
        return estado;
    }

    // === TO STRING ===
    @Override
    public String toString(){
        return "NOMBRE DEL PACIENTE: " + nombre + "\nEDAD: " + edad + " AÑOS\nIDENTIFICADOR: " + identificador + "\nMOTIVO DE CONSULTA: " + motivo + "\nESPECIALIDAD: " + especialidad + "\nPRIORIDAD: " + prioridad;
    }
}
