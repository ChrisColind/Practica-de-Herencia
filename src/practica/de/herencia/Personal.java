/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package practica.de.herencia;

/**
 *
 * @author Rogelio
 */
//nombre, edad, documento de identidad, dirección y número de contacto.
public class Personal{
    public String nombre;
    public int edad;
    public int DNI;
    public int numero;
    public String direccion;
    
    public Personal(String nombre, int edad, int DNI, int numero, String direccion){
        this.nombre = nombre;
        this.edad = edad;
        this.DNI = DNI;
        this.numero = numero;
        this.direccion = direccion;
        
    }
    
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
    public int getDNI(){
        return DNI;
    }
    public int getNumero(){
        return numero;
    }
    public String getDireccion(){
        return direccion;
    }
    
    
}
