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
//información como el departamento que supervisan, la cantidad de personas a su cargo, el presupuesto asignado y la frecuencia con la que realizan reuniones de seguimiento.
public class Gerente extends Empleado implements InterCapacitador, InterEvaluador{
    public String supervisa;
    public int Acargo;
    public double presupuestoAsig;
    public String frecuenciaReunion;
    
    public Gerente(String nombre, int edad, int DNI, int numero, String direccion, double salario, int ID, String fechaContratacion, String contrato, String area, String supervisa, int Acargo,
            double presupuestoAsig, String frecuenciaReunion) {
        super(nombre, edad, DNI, numero, direccion, salario, ID, fechaContratacion, contrato, area);
        
        this.supervisa = supervisa;
        this.Acargo = Acargo;
        this.presupuestoAsig = presupuestoAsig;
        this.frecuenciaReunion = frecuenciaReunion;
    }
    
    @Override
    public void trabajar(){
        System.out.println("coordino mi equipo");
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
