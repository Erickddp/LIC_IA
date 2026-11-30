/**
 * MiniBanco POO - Fase 4: arreglos
 * Cada cuenta guarda su historial en un arreglo que crece cuando se llena
 * y una matriz de meses con lo depositado y lo retirado.
 *
 * @author Erick Domínguez Del Prado
 * @version Fase 4 - noviembre 2026
 */
public class Cuenta
{
    // Atributos privados: el estado de cada objeto
    private String titular;
    private int numero;
    private double saldo;

    // Historial: depósito positivo, retiro negativo.
    // movimientos.length son las casillas que EXISTEN; totalMovimientos, las que están USADAS.
    private double[] movimientos = new double[5];
    private int totalMovimientos;
    // porMes[mes - 1][0] = depositado en ese mes, porMes[mes - 1][1] = retirado en ese mes
    private double[][] porMes = new double[12][2];

    // Constructor de 2 parámetros: la cuenta nace con saldo 0
    public Cuenta(String titular, int numero)
    {
        this.titular = titular;
        this.numero = numero;
        this.saldo = 0;
    }

    // Constructor de 3 parámetros: reutiliza el de 2 con this(...)
    public Cuenta(String titular, int numero, double saldoInicial)
    {
        this(titular, numero);
        this.saldo = saldoInicial;
    }

    // Getters: leer el estado sin poder cambiarlo
    public String getTitular()
    {
        return titular;
    }

    public int getNumero()
    {
        return numero;
    }

    public double getSaldo()
    {
        return saldo;
    }

    public int getTotalMovimientos()
    {
        return totalMovimientos;
    }

    public int getCapacidad()
    {
        return movimientos.length;
    }

    // Setter solo del titular: numero y saldo no tienen setter
    public void setTitular(String titular)
    {
        this.titular = titular;
    }

    // Solo acepta montos positivos. mes va de 1 a 12. Regresa true si se aplicó.
    public boolean depositar(double monto, int mes)
    {
        if (monto > 0)
        {
            saldo = saldo + monto;
            registrar(monto, mes);
            return true;
        }
        else
        {
            System.out.println("Monto inválido: el depósito debe ser mayor que 0.");
            return false;
        }
    }

    // Tres caminos: monto inválido, fondos insuficientes o retiro aplicado.
    public boolean retirar(double monto, int mes)
    {
        if (monto <= 0)
        {
            System.out.println("Monto inválido: el retiro debe ser mayor que 0.");
            return false;
        }
        else if (monto > saldo)
        {
            System.out.println("Fondos insuficientes. Tu saldo es $" + saldo);
            return false;
        }
        else
        {
            saldo = saldo - monto;
            registrar(-monto, mes);
            return true;
        }
    }

    // Anota el movimiento en el historial y en la matriz por mes.
    private void registrar(double monto, int mes)
    {
        if (totalMovimientos == movimientos.length)
        {
            redimensionar();
        }
        movimientos[totalMovimientos] = monto;
        totalMovimientos++;
        if (monto > 0)
        {
            porMes[mes - 1][0] = porMes[mes - 1][0] + monto;
        }
        else
        {
            porMes[mes - 1][1] = porMes[mes - 1][1] - monto;
        }
    }

    // Un arreglo no crece: se crea otro del doble y se copian las casillas.
    private void redimensionar()
    {
        double[] nuevo = new double[movimientos.length * 2];
        System.arraycopy(movimientos, 0, nuevo, 0, totalMovimientos);
        System.out.println("Historial lleno: de " + movimientos.length + " a " + nuevo.length + " casillas.");
        movimientos = nuevo;
    }

    // for con contador: solo recorre las casillas USADAS.
    public void imprimirHistorial()
    {
        System.out.println("Historial: " + totalMovimientos + " de " + movimientos.length + " casillas usadas");
        for (int i = 0; i < totalMovimientos; i++)
        {
            System.out.println("  [" + i + "] " + movimientos[i]);
        }
    }

    // for-each: recorre TODAS las casillas (length), usadas o no. Las libres valen 0.0.
    public double sumarMovimientos()
    {
        double suma = 0;
        for (double m : movimientos)
        {
            suma = suma + m;
        }
        return suma;
    }

    // Matriz: un for por filas (meses) y otro anidado por columnas (depósitos, retiros).
    public void imprimirPorMes()
    {
        System.out.println("Mes | Depósitos | Retiros");
        for (int mes = 0; mes < porMes.length; mes++)
        {
            String fila = "" + (mes + 1);
            for (int col = 0; col < porMes[mes].length; col++)
            {
                fila = fila + " | " + porMes[mes][col];
            }
            System.out.println(fila);
        }
    }

    // Experimento: pide una casilla que no existe y la JVM lanza ArrayIndexOutOfBoundsException.
    public double movimientoLejano()
    {
        return movimientos[totalMovimientos + 10];
    }
}
