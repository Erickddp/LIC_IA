/**
 * MiniBanco POO - Fase 6
 * CuentaAhorro ES una Cuenta (extends) y ADEMÁS cumple el contrato GeneraIntereses.
 *
 * @author Erick Domínguez Del Prado
 */
public class CuentaAhorro extends Cuenta implements GeneraIntereses
{
    private double tasa;

    // Los constructores NO se heredan: este llama al de Cuenta con super(...)
    public CuentaAhorro(String titular, int numero, double tasa)
    {
        super(titular, numero);
        this.tasa = tasa;
    }

    public double getTasa()
    {
        return tasa;
    }

    @Override
    public double aplicarInteres(int mes)
    {
        double interes = saldo * tasa;
        if (interes > 0)
        {
            saldo = saldo + interes;
            registrar(interes, mes);
        }
        return interes;
    }

    // Sobreescritura: mismo nombre y parámetros que en Cuenta, otro comportamiento.
    @Override
    public double calcularComision()
    {
        if (saldo >= 1000)
        {
            return 0;
        }
        else
        {
            return 5;
        }
    }

    @Override
    public String toString()
    {
        return super.toString() + " | ahorro, tasa " + tasa;
    }
}
