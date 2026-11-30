import java.time.LocalDate;

/**
 * MiniBanco POO - Fase 6: excepciones
 * Los métodos ya no regresan boolean: un monto inválido lanza IllegalArgumentException
 * (unchecked) y un retiro sin fondos lanza SaldoInsuficienteException (checked).
 *
 * @author Erick Domínguez Del Prado
 * @version Fase 6 - noviembre 2026
 */
public class Cuenta
{
    // Atributos privados: el estado de cada objeto
    private String titular;
    private int numero;
    // protected: la clase, el paquete y las SUBCLASES lo ven; el resto del mundo no
    protected double saldo;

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

    // Sobrecarga 1: mismo nombre, otros parámetros. Usa el mes de hoy.
    public void depositar(double monto)
    {
        depositar(monto, mesActual());
    }

    // Sobrecarga 2: con un concepto para mostrar.
    public void depositar(double monto, String concepto)
    {
        System.out.println("Depósito por " + concepto);
        depositar(monto, mesActual());
    }

    // Sobrecarga 3, la que hace el trabajo. mes va de 1 a 12.
    // IllegalArgumentException es unchecked: no hace falta declararla con throws.
    public void depositar(double monto, int mes)
    {
        if (monto <= 0)
        {
            throw new IllegalArgumentException("El depósito debe ser mayor que 0, recibí: " + monto);
        }
        saldo = saldo + monto;
        registrar(monto, mes);
    }

    public void retirar(double monto) throws SaldoInsuficienteException
    {
        retirar(monto, mesActual());
    }

    // SaldoInsuficienteException es checked: el método DEBE declararla con throws
    // y quien lo llame DEBE atraparla con try/catch o declararla también.
    public void retirar(double monto, int mes) throws SaldoInsuficienteException
    {
        if (monto <= 0)
        {
            throw new IllegalArgumentException("El retiro debe ser mayor que 0, recibí: " + monto);
        }
        if (monto > saldo)
        {
            throw new SaldoInsuficienteException(saldo, monto);
        }
        saldo = saldo - monto;
        registrar(-monto, mes);
    }

    // La comisión de mantenimiento. Las subclases la sobreescriben con su propia regla.
    public double calcularComision()
    {
        return 5;
    }

    // Cobra la comisión que le toque a ESTE objeto (la versión de su clase real).
    public double cobrarComision(int mes)
    {
        double comision = calcularComision();
        if (comision > 0)
        {
            saldo = saldo - comision;
            registrar(-comision, mes);
        }
        return comision;
    }

    protected int mesActual()
    {
        return LocalDate.now().getMonthValue();
    }

    @Override
    public String toString()
    {
        return "Cuenta #" + numero + " de " + titular + " $" + saldo;
    }

    // Anota el movimiento en el historial y en la matriz por mes.
    // protected: las subclases la necesitan para anotar sus propios movimientos.
    protected void registrar(double monto, int mes)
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
}
