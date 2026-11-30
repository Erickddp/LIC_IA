/**
 * MiniBanco POO - Fase 6
 * CuentaCheques permite sobregiro: el saldo puede quedar negativo hasta cierto límite.
 *
 * @author Erick Domínguez Del Prado
 */
public class CuentaCheques extends Cuenta
{
    private static final double COMISION_RETIRO = 10;
    private double limiteSobregiro;
    private int retiros;

    public CuentaCheques(String titular, int numero, double limiteSobregiro)
    {
        super(titular, numero);
        this.limiteSobregiro = limiteSobregiro;
    }

    public double getLimiteSobregiro()
    {
        return limiteSobregiro;
    }

    // Sobreescribe retirar. Lanza la excepción SOLO si monto > saldo + limiteSobregiro.
    // Un método sobreescrito no puede declarar excepciones checked nuevas: usa la misma que Cuenta.
    @Override
    public void retirar(double monto, int mes) throws SaldoInsuficienteException
    {
        if (monto <= 0 || monto <= saldo)
        {
            super.retirar(monto, mes);
        }
        else if (monto <= saldo + limiteSobregiro)
        {
            saldo = saldo - monto;
            registrar(-monto, mes);
        }
        else
        {
            throw new SaldoInsuficienteException(saldo + limiteSobregiro, monto);
        }
        retiros++;
    }

    // 10 de comisión por cada retiro hecho
    @Override
    public double calcularComision()
    {
        return COMISION_RETIRO * retiros;
    }

    @Override
    public String toString()
    {
        return super.toString() + " | cheques, sobregiro hasta $" + limiteSobregiro + ", retiros " + retiros;
    }
}
