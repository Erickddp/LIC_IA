/**
 * MiniBanco POO - Fase 6: hilos
 * Una cuenta que usan varios cajeros (hilos) a la vez.
 * pausa() simula el tiempo que tarda el banco en autorizar: ahí la JVM puede cambiar de hilo.
 *
 * @author Erick Domínguez Del Prado
 */
public class CuentaCompartida
{
    private double saldo;

    public CuentaCompartida(double saldo)
    {
        this.saldo = saldo;
    }

    public synchronized double getSaldo()
    {
        return saldo;
    }

    private void pausa()
    {
        try
        {
            Thread.sleep(50);
        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }
    }

    // SIN synchronized: revisar y escribir son dos pasos separados. Otro hilo se puede colar en medio.
    public boolean retirarSinCandado(double monto)
    {
        if (saldo >= monto)
        {
            pausa();
            saldo = saldo - monto;
            return true;
        }
        return false;
    }

    // CON synchronized: el hilo toma el candado de la cuenta y los demás esperan afuera.
    public synchronized boolean retirarConCandado(double monto)
    {
        if (saldo >= monto)
        {
            pausa();
            saldo = saldo - monto;
            return true;
        }
        return false;
    }

    // notifyAll() avisa a los hilos que están en wait() de ESTA cuenta.
    public synchronized void depositar(double monto)
    {
        saldo = saldo + monto;
        notifyAll();
    }

    // wait() y notify() SOLO se pueden llamar dentro de synchronized (o lanzan IllegalMonitorStateException).
    // wait(ms) con tiempo máximo: el hilo nunca se queda esperando para siempre.
    public synchronized boolean retirarEsperando(double monto, long maxMs) throws InterruptedException
    {
        long limite = System.currentTimeMillis() + maxMs;
        while (saldo < monto)
        {
            long restante = limite - System.currentTimeMillis();
            if (restante <= 0)
            {
                return false;
            }
            wait(restante);
        }
        saldo = saldo - monto;
        return true;
    }
}
