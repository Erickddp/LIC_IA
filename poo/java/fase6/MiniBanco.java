import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * MiniBanco POO - Fase 6
 * Menú con try / catch / finally. Ya no hay while(!hasNextInt()): la entrada
 * se lee con nextInt() y se atrapa InputMismatchException.
 *
 * @author Erick Domínguez Del Prado
 */
public class MiniBanco
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        Cuenta[] cartera = new Cuenta[4];
        int cuentas = 0;
        Cuenta cuenta = null;
        int opcion = 0;

        System.out.println("MiniBanco POO - Fase 6");
        do
        {
            System.out.println();
            System.out.println("1 Crear | 2 Depositar | 3 Retirar | 4 Comisiones | 5 Carrera | 6 Espera | 7 Demo | 8 Salir");
            opcion = leerEntero(sc, "Opción: ");

            try
            {
                switch (opcion)
                {
                    case 1:
                        if (cuentas == cartera.length)
                        {
                            System.out.println("La cartera está llena: " + cartera.length + " casillas.");
                        }
                        else
                        {
                            cuenta = crearCuenta(sc, cuentas + 1);
                            cartera[cuentas] = cuenta;
                            cuentas++;
                            System.out.println("Creada: " + cuenta);
                        }
                        break;
                    case 2:
                        if (cuenta == null)
                        {
                            System.out.println("Primero crea una cuenta (opción 1).");
                        }
                        else
                        {
                            cuenta.depositar(leerMonto(sc));
                            System.out.println("Depósito aplicado. " + cuenta);
                        }
                        break;
                    case 3:
                        if (cuenta == null)
                        {
                            System.out.println("Primero crea una cuenta (opción 1).");
                        }
                        else
                        {
                            cuenta.retirar(leerMonto(sc));
                            System.out.println("Retiro aplicado. " + cuenta);
                        }
                        break;
                    case 4:
                        mostrarComisiones(cartera);
                        break;
                    case 5:
                        Carrera.correrAmbas();
                        break;
                    case 6:
                        EsperaFondos.correrAmbas();
                        break;
                    case 7:
                        demoExcepciones();
                        break;
                    case 8:
                        System.out.println("Gracias por usar MiniBanco. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida: " + opcion);
                }
            }
            catch (SaldoInsuficienteException e)
            {
                System.out.println("No se pudo retirar: " + e.getMessage() + " (faltan $" + e.getFaltante() + ")");
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Monto rechazado: " + e.getMessage());
            }
            catch (InterruptedException e)
            {
                System.out.println("Un hilo fue interrumpido.");
            }
            finally
            {
                System.out.println("(operación " + opcion + " terminada)");
            }
        } while (opcion != 8);
    }

    // Lee un entero. Si lo tecleado no es un número, nextInt() lanza InputMismatchException
    // SIN consumir el token: sc.next() lo saca del búfer para poder volver a preguntar.
    private static int leerEntero(Scanner sc, String pregunta)
    {
        int valor = 0;
        boolean leido = false;
        while (!leido)
        {
            System.out.print(pregunta);
            try
            {
                valor = sc.nextInt();
                leido = true;
            }
            catch (InputMismatchException e)
            {
                System.out.println("Eso no es un número entero: " + sc.next());
            }
        }
        return valor;
    }

    // Igual, pero con double
    private static double leerMonto(Scanner sc)
    {
        double valor = 0;
        boolean leido = false;
        while (!leido)
        {
            System.out.print("Monto: ");
            try
            {
                valor = sc.nextDouble();
                leido = true;
            }
            catch (InputMismatchException e)
            {
                System.out.println("Eso no es un número: " + sc.next());
            }
        }
        return valor;
    }

    private static Cuenta crearCuenta(Scanner sc, int numero)
    {
        int tipo = leerEntero(sc, "Tipo (1 Cuenta, 2 Ahorro, 3 Cheques): ");
        System.out.print("Titular (una palabra): ");
        String titular = sc.next();
        if (tipo == 2)
        {
            System.out.print("Tasa de interés (0.02 = 2%): ");
            return new CuentaAhorro(titular, numero, leerMonto(sc));
        }
        else if (tipo == 3)
        {
            System.out.print("Límite de sobregiro: ");
            return new CuentaCheques(titular, numero, leerMonto(sc));
        }
        else
        {
            return new Cuenta(titular, numero);
        }
    }

    private static void mostrarComisiones(Cuenta[] cartera)
    {
        for (int i = 0; i < cartera.length; i++)
        {
            if (cartera[i] != null)
            {
                System.out.println(cartera[i] + " -> comisión $" + cartera[i].calcularComision());
            }
        }
    }

    // Demo sin teclado: los tres resultados posibles de un retiro y de un depósito.
    private static void demoExcepciones()
    {
        System.out.println("--- Demo de excepciones ---");
        Cuenta ahorro = new CuentaAhorro("Ana", 1, 0.02);
        CuentaCheques cheques = new CuentaCheques("Sofía", 2, 500);
        ahorro.depositar(300, 1);
        cheques.depositar(200, 1);

        intentarRetiro(ahorro, 500);
        intentarRetiro(cheques, 500);
        intentarRetiro(cheques, 400);
        intentarRetiro(ahorro, 0);
        intentarDeposito(ahorro, -5);
    }

    private static void intentarRetiro(Cuenta c, double monto)
    {
        try
        {
            c.retirar(monto, 1);
            System.out.println("Retiro de $" + monto + " aplicado a " + c.getTitular() + ". Saldo $" + c.getSaldo());
        }
        catch (SaldoInsuficienteException e)
        {
            System.out.println("Rechazado (checked): " + e.getMessage());
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Rechazado (unchecked): " + e.getMessage());
        }
        finally
        {
            System.out.println("  finally: el intento de retirar $" + monto + " terminó");
        }
    }

    private static void intentarDeposito(Cuenta c, double monto)
    {
        try
        {
            c.depositar(monto, 1);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Rechazado (unchecked): " + e.getMessage());
        }
    }
}
