Concepto de Sobreescritura de Métodos (POO)

La sobreescritura de métodos es una característica de la Programación Orientada a Objetos que permite que una clase hija modifique el comportamiento de un método que heredó de una clase padre De esta manera, aunque el método tenga el mismo nombre, cada clase puede realizar una acción diferente según sus necesidades.

Ejemplo:
Clase padre: Vehículo
método: se mueve , "se mueve"

Clase hija: automóvil
método: se mueve . "se mueve por carretera"

Clase hija: Avión
método: se mueve , "se mueve volando"

Concepto de Parámetros Posicionales

Los parámetros posicionales son aquellos que se envían siguiendo el mismo orden en que fueron definidos. Cada valor ocupa una posición específica y, si se cambia el orden, los datos pueden interpretarse incorrectamente.
Ejemplo:
si en una escuela te piden los datos en este orden
Nombre
Edad
Curso

tendria que dar los datos en ese mismo orden dado
Lukas, 17, Décimo
si lo entrego en otro orden estaria incorrecto

Ejemplo en programa:
public class Main {

    public static void saludar(String nombre, int edad) {
        System.out.println("Hola " + nombre + ", tienes " + edad + " años.");
    }

    public static void main(String[] args) {
        saludar("Lukas", 17);
    }
}



Concepto de Parámetros Nombrados

Los parámetros nombrados son aquellos en los que se indica el nombre de cada parámetro al momento de enviar los valores. Esto permite que los datos se asignen correctamente incluso si no se escriben en el mismo orden en que fueron definidos.
Ejemplo: 
si estas llenando un formulario de inscripcion y tienes que proporcionar estos datos
Nombre
Edad
Curso
En lugar de escribir solo los datos, escribes también el nombre de cada campo:
Nombre: Juan
Edad: 15
Curso: Décimo
Incluso si cambias el orden La información sigue siendo correcta porque cada dato está identificado por su nombre.

Ejemplo en programa:
class Persona {
    String nombre;
    int edad;

    Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
}

public class Main {
    public static void main(String[] args) {

        Persona persona = new Persona(
            "Lukas",
            17
        );

        System.out.println("Nombre: " + persona.nombre);
        System.out.println("Edad: " + persona.edad);
    }
}