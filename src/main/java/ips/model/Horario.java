package ips.model;

public class Horario {
    private int id;
    private String hInicio;
    private String hFin; 
    private String fecha; 

    public Horario(int id, String hInicio, String hFin, String fecha) {
        this.id = id;
        this.hInicio = hInicio;
        this.hFin = hFin;
        this.fecha = fecha;
    }

    public Horario(String hInicio, String hFin, String fecha) {
        this.hInicio = hInicio;
        this.hFin = hFin;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHInicio() {
        return hInicio;
    }

    public void setHInicio(String hInicio) {
        this.hInicio = hInicio;
    }

    public String getHFin() {
        return hFin;
    }

    public void setHFin(String hFin) {
        this.hFin = hFin;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Horario{" +
                "id=" + id +
                ", hInicio='" + hInicio + '\'' +
                ", hFin='" + hFin + '\'' +
                ", fecha='" + fecha + '\'' +
                '}';
    }
}
