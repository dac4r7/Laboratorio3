# Laboratorio3
# Concesionaria de Autos

Concesionaria de Autos - Herencia
A partir del proyecto anterior, la concesionaria desea ampliar su sistema para clasificar los vehículos según su tipo.

## Requisitos:
* Modificar la clase Auto para que funcione como superclase.
* Mantener los atributos originales
* Constructor vacio.
* Constructor que inicialice todos los atributos.
* Método avanzar(km) que avanza los kilómetros indicados por parámetro y los acumula en el motor.
* Método mostrarInfo() que muestre los datos del auto por consola.
* Crear las siguientes subclases:
```
AutoFamiliar
AutoUtilitario
AutoDeportivo
```
# Cada subclase debe:
* Tener al menos un atributo propio (por ejemplo: cantidad de puertas, capacidad de carga, velocidad máxima, si tiene turbo, capacidad de carga, si es 4x4, etc.).
* Escribir al menos un método propio.
* Sobrescribir algún método (por ejemplo, toString() o avanzar() si se desea comportamiento específico).
# En el main:
* Crear un ArrayList<Auto> que contenga instancias de las distintas subclases.
* Recorrer la lista y mostrar la información de cada objeto (evidenciando el uso de polimorfismo).
