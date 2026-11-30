import java.util.Locale;
import java.util.Scanner;

/**
 * MiniBanco POO - Fase 5
 * Una cartera con tres tipos de cuenta mezclados y el polimorfismo en acción.
 * La opción 6 es una demo sin teclado que siempre imprime lo mismo.
 *
 * @author Erick Domínguez Del Prado
 */
public class MiniBanco
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        Cuenta[] cartera = new Cuenta[4];   // tipo estático: Cuenta. Adentro cabe cualquier subclase.
        int cuentas = 0;
        Cuenta cuenta = null;
        int opcion;

        System.out.println("MiniBanco POO - Fase 5");
        do
        {
            System.out.println();
            System.out.println("1 Crear | 2 Depositar | 3 Retirar | 4 Comisiones | 5 Intereses | 6 Demo | 7 Salir");
            System.out.print("Opción: ");
            while (!sc.hasNextInt())
            {
                System.out.println("Eso no es un número entero: " + sc.next());
                System.out.print("Opción: ");
            }
            opcion = sc.nextInt();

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
                        if (cuenta.depositar(leerMonto(sc)))
                        {
                            System.out.println("Depósito aplicado. " + cuenta);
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
                        if (cuenta.retirar(leerMonto(sc)))
                        {
                            System.out.println("Retiro aplicado. " + cuenta);
                        }
                    }
                    break;
                case 4:
                    mostrarComisiones(cartera);
                    break;
                case 5:
                    aplicarIntereses(cartera, 11);
                    break;
                case 6:
                    demo();
                    break;
                case 7:
                    System.out.println("Gracias por usar MiniBanco. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida: " + opcion);
            }
        } while (opcion != 7);
    }

    // Regresa un Cuenta, pero el objeto real puede ser de cualquiera de las tres clases.
    private static Cuenta crearCuenta(Scanner sc, int numero)
    {
        System.out.print("Tipo (1 Cuenta, 2 Ahorro, 3 Cheques): ");
        int tipo = sc.nextInt();
        System.out.print("Titular (una palabra): ");
        String titular = sc.next();
        if (tipo == 2)
        {
            System.out.print("Tasa de interés (0.02 = 2%): ");
            return new CuentaAhorro(titular, numero, sc.nextDouble());
        }
        else if (tipo == 3)
        {
            System.out.print("Límite de sobregiro: ");
            return new CuentaCheques(titular, numero, sc.nextDouble());
        }
        else
        {
            return new Cuenta(titular, numero);
        }
    }

    // Polimorfismo: el for solo conoce el tipo Cuenta; cada objeto responde con SU versión.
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

    // instanceof pregunta por el tipo REAL del objeto antes de usar una capacidad que Cuenta no tiene.
    private static void aplicarIntereses(Cuenta[] cartera, int mes)
    {
        for (int i = 0; i < cartera.length; i++)
        {
            if (cartera[i] instanceof GeneraIntereses)
            {
                GeneraIntereses gi = (GeneraIntereses) cartera[i];
                System.out.println(cartera[i].getTitular() + " gana $" + gi.aplicarInteres(mes));
            }
        }
    }

    // Argumento polimórfico: acepta una Cuenta o cualquier subclase.
    private static void cobrarMantenimiento(Cuenta c, int mes)
    {
        double cobrado = c.cobrarComision(mes);
        System.out.println("Mantenimiento a " + c.getTitular() + ": $" + cobrado + " | saldo $" + c.getSaldo());
    }

    // Demo con meses fijos: siempre imprime lo mismo.
    private static void demo()
    {
        System.out.println("--- Demo de polimorfismo ---");
        Cuenta[] cartera = new Cuenta[4];
        cartera[0] = new Cuenta("Rick", 1);
        cartera[1] = new CuentaAhorro("Ana", 2, 0.02);
        cartera[2] = new CuentaAhorro("Luis", 3, 0.02);
        cartera[3] = new CuentaCheques("Sofía", 4, 500);

        cartera[0].depositar(300, 1);
        cartera[1].depositar(2000, 1);
        cartera[2].depositar(400, 1);
        cartera[3].depositar(200, 1);
        cartera[3].retirar(100, 2);
        cartera[3].retirar(250, 2);
        cartera[3].retirar(900, 3);
        cartera[0].depositar(50, "regalo");

        System.out.println("Comisiones (cada objeto usa su propia versión):");
        mostrarComisiones(cartera);

        System.out.println("Intereses (solo quien implementa GeneraIntereses):");
        aplicarIntereses(cartera, 4);

        System.out.println("Cobro de mantenimiento:");
        cobrarMantenimiento(cartera[0], 5);
        cobrarMantenimiento(cartera[1], 5);
        cobrarMantenimiento(cartera[3], 5);

        Cuenta c = cartera[3];
        if (c instanceof CuentaCheques)
        {
            CuentaCheques cheques = (CuentaCheques) c;
            System.out.println("Con cast: el límite de sobregiro de " + cheques.getTitular() + " es $" + cheques.getLimiteSobregiro());
        }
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
