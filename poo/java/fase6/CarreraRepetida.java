/**
 * MiniBanco POO - Fase 6
 * Repite la carrera 30 veces con y sin synchronized y cuenta cuántas veces el saldo final quedó mal.
 *
 * @author Erick Domínguez Del Prado
 */
public class CarreraRepetida
{
    public static void main(String[] args) throws InterruptedException
    {
        int malSin = 0;
        int malCon = 0;
        for (int i = 1; i <= 30; i++)
        {
            if (Carrera.ejecutar(false, false) != 200)
            {
                malSin++;
            }
            if (Carrera.ejecutar(true, false) != 200)
            {
                malCon++;
            }
        }
        System.out.println("30 corridas SIN synchronized: saldo incorrecto en " + malSin);
        System.out.println("30 corridas CON synchronized: saldo incorrecto en " + malCon);
    }
}
