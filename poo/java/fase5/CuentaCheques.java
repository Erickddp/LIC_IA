/**
 * MiniBanco POO - Fase 5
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

    // Sobreescribe retirar: si el saldo alcanza, deja que super haga el trabajo normal.
    @Override
    public boolean retirar(double monto, int mes)
    {
        boolean aplicado;
        if (monto <= 0 || monto <= saldo)
        {
            aplicado = super.retirar(monto, mes);
        }
        else if (monto <= saldo + limiteSobregiro)
        {
            saldo = saldo - monto;
            registrar(-monto, mes);
            aplicado = true;
        }
        else
        {
            System.out.println("Fondos insuficientes: con sobregiro puedes retirar hasta $" + (saldo + limiteSobregiro));
            aplicado = false;
        }
        if (aplicado)
        {
            retiros++;
        }
        return aplicado;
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
