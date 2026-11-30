/**
 * MiniBanco POO - Fase 6
 * Un cajero es una tarea (Runnable) que un Thread ejecuta. Todos comparten la misma cuenta.
 *
 * @author Erick Domínguez Del Prado
 */
public class Cajero implements Runnable
{
    private String nombre;
    private CuentaCompartida cuenta;
    private double monto;
    private boolean conCandado;
    private boolean imprimir;

    public Cajero(String nombre, CuentaCompartida cuenta, double monto, boolean conCandado, boolean imprimir)
    {
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.monto = monto;
        this.conCandado = conCandado;
        this.imprimir = imprimir;
    }

    // run() es lo que hace el hilo cuando alguien llama a start()
    @Override
    public void run()
    {
        boolean entregado;
        if (conCandado)
        {
            entregado = cuenta.retirarConCandado(monto);
        }
        else
        {
            entregado = cuenta.retirarSinCandado(monto);
        }
        if (imprimir)
        {
            if (entregado)
            {
                System.out.println(nombre + " entregó $" + monto);
            }
            else
            {
                System.out.println(nombre + ": fondos insuficientes");
            }
        }
    }
}
