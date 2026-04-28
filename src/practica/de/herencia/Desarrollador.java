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
public class Desarrollador extends Empleado{
    public String lenguaje;
    public String dominio;
    public String herramientas;
    public int cantidadProyectos;
    
    public Desarrollador(String nombre, int edad, int DNI, int numero, String direccion, double salario, int ID, String fechaContratacion, String contrato, String area,String lenguaje,
            String dominio, String herramientas, int cantidadProyectos){
        super(nombre, edad, DNI, numero, direccion, salario, ID, fechaContratacion, contrato, area);
        this.lenguaje = lenguaje;
        this.dominio = dominio;
        this.herramientas = herramientas;
        this.cantidadProyectos = cantidadProyectos;
    }
    
    @Override
    public void trabajar(){
        System.out.println("Me enfoco en escribir un codigo");
    }
    
}
