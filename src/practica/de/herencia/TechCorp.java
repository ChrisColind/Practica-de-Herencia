/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package practica.de.herencia;
import java.util.ArrayList;

/**
 *
 * @author Rogelio
 */
public class TechCorp{
    public static void main(String[] args){

        Desarrollador dev = new Desarrollador(
            "Ana Lopez", 28, 1234567, 555111, "Calle 10",
            45000, 1, "2022-03-15", "Tiempo completo", "Software",
            "Java", "Mid", "Git, Docker", 5
        );

        Gerente gerente = new Gerente(
            "Carlos Ruiz", 45, 7654321, 555222, "Av. Central",
            90000, 2, "2018-01-10", "Tiempo completo", "Direccion",
            "Tecnologia", 12, 150000, "Semanal"
        );

        DesarrolladorS senior = new DesarrolladorS(
            "Christopher Rogelio", 35, 9876543, 555333, "Calle 5",
            75000, 3, "2019-06-01", "Tiempo completo", "Software",
            "Java", "Experto", "Kubernetes, AWS", 20,
            10, 8, 3, true
        );

        ArrayList<Empleado> lista = new ArrayList<>();
        lista.add(dev);
        lista.add(gerente);
        lista.add(senior);

        System.out.println("===trabajar===");
        for (Empleado e : lista) {
            e.trabajar();
        }

        System.out.println("===Salarios===");
        for (Empleado e : lista) {
            System.out.println(e.nombre + " → $" + e.salario);
        }

        System.out.println("===Interfaces===");
        for (Empleado e : lista){
            if (e instanceof InterEvaluador) {
                ((InterEvaluador) e).evaluar("Juan Perez", 9);
            }
            if (e instanceof InterCapacitador){
                ((InterCapacitador) e).capacitar("Clean Code", 3);
            }
        }
    }
}