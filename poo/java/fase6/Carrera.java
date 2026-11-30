/**
 * MiniBanco POO - Fase 6
 * Dos cajeros retiran $800 de una cuenta con $1000 AL MISMO TIEMPO.
 * Solo uno debería poder. Sin synchronized, los dos pueden.
 *
 * @author Erick Domínguez Del Prado
 */
public class Carrera
{
    public static void main(String[] args) throws InterruptedException
    {
        correrAmbas();
    }

    public static void correrAmbas() throws InterruptedException
    {
        System.out.println("--- SIN synchronized ---");
        ejecutar(false, true);
        System.out.println("--- CON synchronized ---");
        ejecutar(true, true);
    }

    // Regresa el saldo final. Lo correcto es $200.0: uno retira y el otro es rechazado.
    public static double ejecutar(boolean conCandado, boolean imprimir) throws InterruptedException
    {
        CuentaCompartida cuenta = new CuentaCompartida(1000);
        Thread a = new Thread(new Cajero("Cajero A", cuenta, 800, conCandado, imprimir));
        Thread b = new Thread(new Cajero("Cajero B", cuenta, 800, conCandado, imprimir));
        a.start();
        b.start();
        a.join();
        b.join();
        if (imprimir)
        {
            System.out.println("Saldo final: $" + cuenta.getSaldo());
        }
        return cuenta.getSaldo();
    }
}
