/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class Perfil {
    private String foto;
    private String nombre;
    private String dni;
    private int edad;
    private String reseña;

    public Perfil(String foto, String nombre, String dni, int edad, String reseña) {
        this.foto = foto;
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
        this.reseña = reseña;
    }

    public String getFoto() {
        return foto;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public int getEdad() {
        return edad;
    }

    public String getReseña() {
        return reseña;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setReseña(String reseña) {
        this.reseña = reseña;
    }

    @Override
    public String toString() {
        return "Perfil{" + "foto=" + foto + ", nombre=" + nombre + ", dni=" + dni + ", edad=" + edad + ", rese\u00f1a=" + reseña + '}';
    }
    
   
}
