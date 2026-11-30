// Experimento: wait() fuera de synchronized. SÍ compila, pero falla al ejecutarse.
public class WaitSinCandado
{
    public static void main(String[] args) throws InterruptedException
    {
        CuentaCompartida cuenta = new CuentaCompartida(100);
        cuenta.wait();
    }
}
