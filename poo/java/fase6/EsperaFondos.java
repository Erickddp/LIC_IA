/**
 * MiniBanco POO - Fase 6
 * wait() / notifyAll(): un cajero espera hasta que llegue un depósito. Siempre termina:
 * si no llega, el wait con tiempo máximo se agota.
 *
 * @author Erick Domínguez Del Prado
 */
public class EsperaFondos
{
    public static void main(String[] args) throws InterruptedException
    {
        correrAmbas();
    }

    public static void correrAmbas() throws InterruptedException
    {
        System.out.println("--- Llega un depósito a tiempo ---");
        demo(true);
        System.out.println("--- Nadie deposita ---");
        demo(false);
    }

    private static void demo(boolean llegaDeposito) throws InterruptedException
    {
        CuentaCompartida cuenta = new CuentaCompartida(100);
        Thread cajero = new Thread(new CajeroEsperando("Cajero", cuenta, 500, 1000));
        cajero.start();
        if (llegaDeposito)
        {
            Thread.sleep(300);
            System.out.println("Banco: depositando $600");
            cuenta.depositar(600);
        }
        cajero.join();
        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}
