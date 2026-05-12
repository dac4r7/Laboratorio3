/*
Laboratorio 3 ENUNCIADO
Requisitos de finalización
Apertura: miércoles, 6 de mayo de 2026, 09:00
Cierre: miércoles, 13 de mayo de 2026, 13:00
Concesionaria de Autos - Herencia
A partir del proyecto anterior, la concesionaria desea ampliar su sistema para clasificar los vehículos según su tipo.

Requisitos:
Modificar la clase Auto para que funcione como superclase.
Mantener los atributos originales
Constructor vacio.
Constructor que inicialice todos los atributos.
Método avanzar(km) que avanza los kilómetros indicados por parámetro y los acumula en el motor.
Método mostrarInfo() que muestre los datos del auto por consola.
Crear las siguientes subclases:
AutoFamiliar
AutoUtilitario
AutoDeportivo
Cada subclase debe:
Tener al menos un atributo propio (por ejemplo: cantidad de puertas, capacidad de carga, velocidad máxima, si tiene turbo, capacidad de carga, si es 4x4, etc.).
Escribir al menos un método propio.
Sobrescribir algún método (por ejemplo, toString() o avanzar() si se desea comportamiento específico).
En el main:
Crear un ArrayList<Auto> que contenga instancias de las distintas subclases.
Recorrer la lista y mostrar la información de cada objeto (evidenciando el uso de polimorfismo).

*/



package prog.laboratorio3;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author DAC
 */
public class test {

    /**
  
     */
    public static void main(String[] args) {
        
        ArrayList <Auto> listaautos = new ArrayList<>();
        Motor motordeportivo =  new Motor( 5000, 3.0, 382);
        Motor motoutilitario = new Motor( 15000, 2.4, 180); 
        Motor motorfamiliar = new Motor( 38000, 1.8, 150);
        
        AutoDeportivo autodeportivo = new AutoDeportivo( "Toyota", "Supra", "Gris",60000,motordeportivo,  300.0, 4.2);
        AutoUtilitario autoutilitario = new AutoUtilitario( "Ford", "Ranger", "Rojo", 57000, motoutilitario,1.23 ,1000.0);
        AutoFamiliar autofamiliar = new AutoFamiliar( "Nissan", "X-trail", "Naranja" , 50000,motorfamiliar, 5 , 7);
        
        listaautos.add(autodeportivo);
        listaautos.add(autoutilitario);
        listaautos.add(autofamiliar);
        
        for(Auto auto : listaautos){
            
            System.out.println(auto.toString());
        }
}
    
  
    
}
