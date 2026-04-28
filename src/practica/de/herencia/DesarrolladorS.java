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
//como los años de experiencia, el número de proyectos liderados, el nivel de especialización y la capacidad de mentoría dentro del equipo.
public class DesarrolladorS extends Desarrollador implements InterCapacitador, InterEvaluador{
    public int Exp;
    public int proyectosLiderados;
    public int nivel;
    public boolean  mentoria;
    public DesarrolladorS(String nombre, int edad, int DNI, int numero, String direccion, double salario, int ID, String fechaContratacion, String contrato, String area, 
            String lenguaje, String dominio, String herramientas, int cantidadProyectos, int Exp, int proyectosLiderados, int nivel, boolean mentoria){
        
        super(nombre, edad, DNI, numero, direccion, salario, ID, fechaContratacion, contrato, area, lenguaje, dominio, herramientas, cantidadProyectos);
        
        this.Exp = Exp;
        this.proyectosLiderados = proyectosLiderados;
        this.nivel = nivel;
        this.mentoria = mentoria;
    }
    @Override
    public void trabajar(){
        System.out.println("Me enfoco en escribir un codigo, coordino mi equipo y doy tareas de liderazgo");
    }
    
    @Override
    public void capacitar(String tema, int duracionHoras) {
        System.out.println("Haciendo capacitacion sobre "+tema+" con una duracion de: "+duracionHoras);
    }

    @Override
    public void evaluar(String nombreEmpleado, int puntuacion) {
        System.out.println("Evaluando al empleado "+nombreEmpleado+" con "+puntuacion+" puntos");
    }
}
