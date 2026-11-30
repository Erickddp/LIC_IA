import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

/**
 * MiniBanco POO - Fase 4
 * Menú en consola con una cartera (arreglo de objetos Cuenta) y la opción 8,
 * una demo sin teclado que siempre imprime lo mismo.
 *
 * @author Erick Domínguez Del Prado
 */
public class MiniBanco
{
    public static void main(String[] args)
    {
        // Locale.US: los decimales se escriben con punto (1500.5) en cualquier PC
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        Cuenta[] cartera = new Cuenta[3];   // 3 casillas, todas null hasta hacer new
        int cuentas = 0;                    // casillas usadas de la cartera
        Cuenta cuenta = null;               // la cuenta con la que se opera
        int opcion;

        System.out.println("MiniBanco POO - Fase 4");
        do
        {
            System.out.println();
            System.out.println("1 Crear | 2 Depositar | 3 Retirar | 4 Historial | 5 Por mes | 6 Cartera | 7 Casilla +10 | 8 Demo | 9 Salir");
            System.out.print("Opción: ");
            while (!sc.hasNextInt())
            {
                System.out.println("Eso no es un número entero: " + sc.next());
                System.out.print("Opción: ");
            }
            opcion = sc.nextInt();
            int mes = LocalDate.now().getMonthValue();   // el menú usa el mes de hoy

            switch (opcion)
            {
                case 1:
                    if (cuentas == cartera.length)
                    {
                        System.out.println("La cartera está llena: " + cartera.length + " casillas.");
                    }
                    else
                    {
                        System.out.print("Titular (una palabra): ");
                        String titular = sc.next();
                        cartera[cuentas] = new Cuenta(titular, cuentas + 1);
                        cuenta = cartera[cuentas];
                        cuentas++;
                        System.out.println("Cuenta #" + cuenta.getNumero() + " creada en cartera[" + (cuentas - 1) + "]");
                    }
                    break;
                case 2:
                    if (cuenta == null)
                    {
                        System.out.println("Primero crea una cuenta (opción 1).");
                    }
                    else
                    {
                        double monto = leerMonto(sc);
                        if (cuenta.depositar(monto, mes))
                        {
                            System.out.println("Depósito aplicado. Saldo: $" + cuenta.getSaldo());
                        }
                    }
                    break;
                case 3:
                    if (cuenta == null)
                    {
                        System.out.println("Primero crea una cuenta (opción 1).");
                    }
                    else
                    {
                        double monto = leerMonto(sc);
                        if (cuenta.retirar(monto, mes))
                        {
                            System.out.println("Retiro aplicado. Saldo: $" + cuenta.getSaldo());
                        }
                    }
                    break;
                case 4:
                    if (cuenta == null)
                    {
                        System.out.println("Primero crea una cuenta (opción 1).");
                    }
                    else
                    {
                        cuenta.imprimirHistorial();
                    }
                    break;
                case 5:
                    if (cuenta == null)
                    {
                        System.out.println("Primero crea una cuenta (opción 1).");
                    }
                    else
                    {
                        cuenta.imprimirPorMes();
                    }
                    break;
                case 6:
                    mostrarCartera(cartera);
                    break;
                case 7:
                    if (cuenta == null)
                    {
                        System.out.println("Primero crea una cuenta (opción 1).");
                    }
                    else
                    {
                        probarCasillaLejana(cuenta);
                    }
                    break;
                case 8:
                    demo();
                    break;
                case 9:
                    System.out.println("Gracias por usar MiniBanco. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida: " + opcion);
            }
        } while (opcion != 9);
    }

    // Recorre la cartera con for: las casillas sin new siguen en null
    private static void mostrarCartera(Cuenta[] cartera)
    {
        for (int i = 0; i < cartera.length; i++)
        {
            if (cartera[i] == null)
            {
                System.out.println("  cartera[" + i + "] = null");
            }
            else
            {
                System.out.println("  cartera[" + i + "] = " + cartera[i].getTitular() + " $" + cartera[i].getSaldo());
            }
        }
    }

    // El try/catch se explica a fondo en la fase 6; aquí solo evita que el programa se caiga.
    private static void probarCasillaLejana(Cuenta cuenta)
    {
        try
        {
            System.out.println(cuenta.movimientoLejano());
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Error de la JVM: " + e.getMessage());
        }
    }

    // Demo con meses fijos: siempre imprime lo mismo.
    private static void demo()
    {
        System.out.println("--- Demo de arreglos ---");
        Cuenta[] cartera = new Cuenta[3];
        System.out.println("Cartera recién creada:");
        mostrarCartera(cartera);

        cartera[0] = new Cuenta("Rick", 1);
        cartera[1] = new Cuenta("Ana", 2);
        System.out.println("Después de dos new:");
        mostrarCartera(cartera);

        Cuenta rick = cartera[0];
        rick.depositar(100, 1);
        rick.depositar(250, 1);
        rick.depositar(80, 2);
        rick.depositar(500, 3);
        rick.depositar(60, 3);
        System.out.println("Casillas: " + rick.getCapacidad() + ", usadas: " + rick.getTotalMovimientos());
        rick.retirar(40, 3);
        rick.depositar(30, 4);
        System.out.println("Casillas: " + rick.getCapacidad() + ", usadas: " + rick.getTotalMovimientos());

        rick.imprimirHistorial();
        System.out.println("Suma con for-each: " + rick.sumarMovimientos());
        rick.imprimirPorMes();
        probarCasillaLejana(rick);
    }

    // Pide un double y repite mientras lo tecleado no sea un número
    private static double leerMonto(Scanner sc)
    {
        System.out.print("Monto: ");
        while (!sc.hasNextDouble())
        {
            System.out.println("Eso no es un número: " + sc.next());
            System.out.print("Monto: ");
        }
        return sc.nextDouble();
    }
}
