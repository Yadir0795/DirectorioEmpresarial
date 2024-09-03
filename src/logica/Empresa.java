/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

/**
 *
 * @author Yadir
 */
public class Empresa {
    
    private String nombre;
    private String Cedula;
    private String telefono1;
    private String telefono2;
    private String correo;
    private String contraseñaCorreo;
    private String contraseñaGTI;
    private String contraseñaATV;
    private String contraseñaPlanilla;

    public Empresa(String nombre, String Cedula, String telefono1, String telefono2, String correo, String contraseñaCorreo, String contraseñaGTI, String contraseñaPlanilla) {
        this.nombre = nombre;
        this.Cedula = Cedula;
        this.telefono1 = telefono1;
        this.telefono2 = telefono2;
        this.correo = correo;
        this.contraseñaCorreo = contraseñaCorreo;
        this.contraseñaGTI = contraseñaGTI;
        this.contraseñaATV = contraseñaATV;
        this.contraseñaPlanilla = contraseñaPlanilla;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public String getTelefono1() {
        return telefono1;
    }

    public void setTelefono1(String telefono1) {
        this.telefono1 = telefono1;
    }

    public String getTelefono2() {
        return telefono2;
    }

    public void setTelefono2(String telefono2) {
        this.telefono2 = telefono2;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContraseñaCorreo() {
        return contraseñaCorreo;
    }

    public void setContraseñaCorreo(String contraseñaCorreo) {
        this.contraseñaCorreo = contraseñaCorreo;
    }

    public String getContraseñaGTI() {
        return contraseñaGTI;
    }

    public void setContraseñaGTI(String contraseñaGTI) {
        this.contraseñaGTI = contraseñaGTI;
    }

    public String getContraseñaATV() {
        return contraseñaATV;
    }

    public void setContraseñaATV(String contraseñaATV) {
        this.contraseñaATV = contraseñaATV;
    }

    public String getContraseñaPlanilla() {
        return contraseñaPlanilla;
    }

    public void setContraseñaPlanilla(String contraseñaPlanilla) {
        this.contraseñaPlanilla = contraseñaPlanilla;
    }

    
}
