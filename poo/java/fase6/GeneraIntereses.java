/**
 * MiniBanco POO - Fase 6
 * Una interfaz solo dice QUÉ se puede hacer, no CÓMO. Solo CuentaAhorro la implementa.
 *
 * @author Erick Domínguez Del Prado
 */
public interface GeneraIntereses
{
    // Suma al saldo el interés del periodo y regresa cuánto fue.
    double aplicarInteres(int mes);
}
