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
//salario, el identificador de empleado, la fecha de contratación, el tipo de contrato (por ejemplo, tiempo completo o parcial) y el área o sede a la que pertenece. 
public class Empleado extends Personal{
    
    public double salario;
    public int ID;
    public String fechaContratacion;
    public String contrato;
    public String area;
    
    public Empleado(String nombre, int edad, int DNI, int numero, String direccion, double salario, int ID, String fechaContratacion, String contrato, String area) {
        super(nombre, edad, DNI, numero, direccion);
        this.salario = salario;
        this.ID = ID;
        this.fechaContratacion = fechaContratacion;
        this.contrato = contrato;
        this.area = area;
        
    }
    
    public void trabajar(){
        System.out.println("Trabajo en TechCorp");
    }
    
    
}
