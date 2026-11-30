// Experimento: llamar a un método con throws de una excepción checked SIN try/catch. No compila (a propósito).
public class SinTry
{
    public static void main(String[] args)
    {
        Cuenta c = new Cuenta("Rick", 1);
        c.retirar(50, 1);
    }
}
