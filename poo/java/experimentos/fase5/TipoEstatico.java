// Experimento: la variable es de tipo Cuenta, aunque el objeto sea CuentaAhorro. No compila (a propósito).
public class TipoEstatico
{
    public static void main(String[] args)
    {
        Cuenta c = new CuentaAhorro("Ana", 2, 0.02);
        c.aplicarInteres(4);
    }
}
