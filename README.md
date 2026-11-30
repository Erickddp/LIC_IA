# Laboratorio IA · ia.erickddp.com

Proyectos de la Licenciatura en Inteligencia Artificial (UTEL) de Erick Domínguez Del Prado.
Cada app explica, mientras se usa, qué código se ejecuta y por qué.

## Proyectos

| Carpeta | Proyecto | Materia | Estado |
|---|---|---|---|
| `poo/` | MiniBanco POO | Programación orientada a objetos | Fase 6 de 6 (completo) |

## MiniBanco POO

- `poo/index.html`: app web (simulación en JavaScript que muestra el código Java, la memoria y la explicación de cada paso). Las tarjetas de fase de abajo cambian entre las fases ya construidas; también se puede abrir directo con `poo/#fase1`, `poo/#fase2`…
- `poo/java/faseN/`: código Java real de cada fase. Cada carpeta es un proyecto independiente: en BlueJ, *Project > Open Non BlueJ...*, elegir la carpeta de la fase y ejecutar con clic derecho en `MiniBanco` > `void main(String[] args)`.

| Fase | Tema | Java | Estado |
|---|---|---|---|
| 1 | Clases, objetos y métodos | `poo/java/fase1/` | Lista |
| 2 | Construcción y alteración de objetos: constructores sobrecargados, `this`, `private`, getters y setter | `poo/java/fase2/` | Lista |
| 3 | Control de flujo y entrada por consola: `if`/`else if`/`else`, `switch`, `while`, `do-while`, `for` y `Scanner` | `poo/java/fase3/` | Lista |
| 4 | Arreglos: historial con `double[]`, redimensión con `System.arraycopy`, `Cuenta[]`, matriz `double[12][2]` y `ArrayIndexOutOfBoundsException` | `poo/java/fase4/` (salida real en `salida.txt`) | Lista |
| 5 | Herencia y polimorfismo: `extends`, `super`, `@Override`, `protected`, `instanceof`, interfaz `GeneraIntereses`, sobrecarga | `poo/java/fase5/` (salida real en `salida.txt`) | Lista |
| 6 | Excepciones e hilos: `try/catch/finally`, excepción checked propia, `Runnable`, `synchronized`, `wait()/notifyAll()` | `poo/java/fase6/` (salida real en `salida.txt`) | Lista |

Salida esperada de `fase2/MiniBanco.java`:

```
MiniBanco POO - Fase 2
Rick tiene $1600.5
Ana Sofía tiene $300.0
c1 == c3: true
```

La fase 3 es interactiva: al correr `MiniBanco` se abre la terminal de BlueJ con el menú (1 Crear, 2 Depositar, 3 Retirar, 4 Consultar, 5 Salir). Los decimales se escriben con punto (`1500.5`) porque el `Scanner` usa `Locale.US`. En la web, la terminal simulada tiene modo normal y modo paso a paso.

Fases 4 a 6 (salida real de cada una en `faseN/salida.txt`):

- **Fase 4:** menú con cartera `Cuenta[3]`, historial `double[]` que se redimensiona con `System.arraycopy`, matriz `double[12][2]` y la opción 8, una demo sin teclado.
- **Fase 5:** `Cuenta`, `CuentaAhorro`, `CuentaCheques` e interfaz `GeneraIntereses`. La comisión da 5 / 0 o 5 / 10 por retiro según la clase real. Opción 6 = demo.
- **Fase 6:** el menú atrapa `InputMismatchException` en lugar de `while(!hasNextInt())`. Para los hilos, ejecuta `Carrera` (con y sin `synchronized`), `CarreraRepetida` (30 corridas de cada versión) y `EsperaFondos` (`wait`/`notifyAll` con tiempo máximo).
- En la web, las carreras de hilos son una simulación determinista de un solo orden de intercalado; la JVM real lo varía en cada corrida.

### Experimentos que no compilan o fallan

Viven **fuera** de las carpetas de fase, en `poo/java/experimentos/faseN/`, porque BlueJ trata las subcarpetas como paquetes y un archivo roto impediría compilar el proyecto. Cada uno guarda el error real de `javac` (`error_javac.txt`, `salida_experimentos.txt`):

| Carpeta | Archivo | Qué demuestra |
|---|---|---|
| `experimentos/fase5/` | `CuentaRota.java` | Subclase sin constructor: los constructores no se heredan |
| `experimentos/fase5/` | `TipoEstatico.java` | `cannot find symbol`: el compilador solo ve el tipo de la variable |
| `experimentos/fase6/` | `SinTry.java` | `unreported exception`: una excepción checked exige try/catch o throws |
| `experimentos/fase6/` | `WaitSinCandado.java` | Compila, pero `wait()` fuera de `synchronized` lanza `IllegalMonitorStateException` |

Para compilar a mano (Java 11 o superior), desde la carpeta de la fase: `javac --release 11 *.java` y luego `java MiniBanco`.

## Publicación (GitHub Pages)

1. Repo público, subir todo a la rama `main`.
2. Settings > Pages > Source: *Deploy from a branch* > `main` / `(root)`.
3. Custom domain: `ia.erickddp.com` (el archivo `CNAME` ya está). Activar *Enforce HTTPS* cuando aparezca.
4. DNS de erickddp.com: registro `CNAME`, host `ia`, valor `Erickddp.github.io`.
