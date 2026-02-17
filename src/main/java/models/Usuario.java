package models;
import java.time.LocalDate;

public class Usuario {
    private String nombre;
    private String correo;
    private String contrasenia;
    private String pseudonimo;
    private String estado;
    private String tipoCuenta;
    private LocalDate fechaNacimiento;
    private boolean aceptoTerminos;

    public Usuario() {}

    public Usuario(boolean aceptoTerminos, String contrasenia, String correo, String estado, LocalDate fechaNacimiento, String nombre, String pseudonimo, String tipoCuenta) {
        this.aceptoTerminos = aceptoTerminos;
        this.contrasenia = contrasenia;
        this.correo = correo;
        this.estado = estado;
        this.fechaNacimiento = fechaNacimiento;
        this.nombre = nombre;
        this.pseudonimo = pseudonimo;
        this.tipoCuenta = tipoCuenta;
    }

    public boolean isAceptoTerminos() {
        return aceptoTerminos;
    }

    public void setAceptoTerminos(boolean aceptoTerminos) {
        this.aceptoTerminos = aceptoTerminos;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPseudonimo() {
        return pseudonimo;
    }

    public void setPseudonimo(String pseudonimo) {
        this.pseudonimo = pseudonimo;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }
}
