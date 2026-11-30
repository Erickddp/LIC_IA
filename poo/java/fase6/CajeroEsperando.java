/**
 * MiniBanco POO - Fase 6
 * Un cajero que no rechaza el retiro: espera (wait) a que lleguen fondos, pero con tiempo máximo.
 *
 * @author Erick Domínguez Del Prado
 */
public class CajeroEsperando implements Runnable
{
    private String nombre;
    private CuentaCompartida cuenta;
    private double monto;
    private long maxMs;

    public CajeroEsperando(String nombre, CuentaCompartida cuenta, double monto, long maxMs)
    {
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.monto = monto;
        this.maxMs = maxMs;
    }

    @Override
    public void run()
    {
        System.out.println(nombre + " quiere retirar $" + monto + " y espera fondos...");
        try
        {
            if (cuenta.retirarEsperando(monto, maxMs))
            {
                System.out.println(nombre + " retiró $" + monto);
            }
            else
            {
                System.out.println(nombre + " se cansó de esperar (" + maxMs + " ms)");
            }
        }
        catch (InterruptedException e)
        {
            System.out.println(nombre + " fue interrumpido");
        }
    }
}
