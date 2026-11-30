/**
 * MiniBanco POO - Fase 6
 * Excepción CHECKED: extiende Exception (no RuntimeException), así que el compilador
 * obliga a atraparla o a declararla con throws.
 *
 * @author Erick Domínguez Del Prado
 */
public class SaldoInsuficienteException extends Exception
{
    private static final long serialVersionUID = 1L;   // lo pide javac -Xlint: las excepciones son serializables
    private double disponible;
    private double solicitado;

    public SaldoInsuficienteException(double disponible, double solicitado)
    {
        super("Saldo insuficiente: disponible $" + disponible + ", solicitado $" + solicitado);
        this.disponible = disponible;
        this.solicitado = solicitado;
    }

    public double getFaltante()
    {
        return solicitado - disponible;
    }
}
