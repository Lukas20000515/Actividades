 //sobreescritura de métodos
class Vehiculo
{
    public virtual void Mover()
    {
        Console.WriteLine("El vehículo se está moviendo");
    }
}

class Avion : Vehiculo
{
    public override void Mover()
    {
        Console.WriteLine("El avión está volando");
    }
}

 //parametros pocisionales
public class Main {

    public static void saludar(String nombre, int edad) {
        System.out.println("Hola " + nombre + ", tienes " + edad + " años.");
    }

    public static void main(String[] args) {
        saludar("Juan", 15);
    }
}