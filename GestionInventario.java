import java.util.*;

// La interfaz indica los métodos que debe cumplir cualquier producto.
interface Inventariable {
    double calcularValor();
    void mostrar();
}

// Clase abstracta: reúne los datos comunes y deja el tipo para las clases hijas.
abstract class Producto implements Inventariable {
    String codigo, nombre;
    double precio;
    int cantidad;

    Producto(String c, String n, double p, int cant) {
        codigo = c; nombre = n; precio = p; cantidad = cant;
    }

    abstract String tipo();

    public void mostrar() {
        System.out.printf("%s | %s | %s | $%.2f | Cantidad: %d | Total: $%.2f%n",
                codigo, nombre, tipo(), precio, cantidad, calcularValor());
    }
}

// Herencia: cada clase agrega un dato propio y reutiliza Producto.
class Electronico extends Producto {
    int garantia;
    Electronico(String c, String n, double p, int q, int g) {
        super(c, n, p, q); garantia = g;
    }
    String tipo() { return "Electrónico, garantía: " + garantia + " meses"; }
    public double calcularValor() { return precio * cantidad; }
}

class Alimento extends Producto {
    String caducidad;
    Alimento(String c, String n, double p, int q, String f) {
        super(c, n, p, q); caducidad = f;
    }
    String tipo() { return "Alimento, caducidad: " + caducidad; }
    public double calcularValor() { return precio * cantidad; }
}

class Ropa extends Producto {
    String talla;
    Ropa(String c, String n, double p, int q, String t) {
        super(c, n, p, q); talla = t;
    }
    String tipo() { return "Ropa, talla: " + talla; }
    public double calcularValor() { return precio * cantidad; }
}

public class GestionInventario {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Producto> inventario = new ArrayList<>();

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n1. Registrar  2. Mostrar  3. Buscar  4. Salir");
            op = entero("Opción: ");
            switch (op) {
                case 1: registrar(); break;
                case 2: mostrar(); break;
                case 3: buscar(); break;
                case 4: System.out.println("Programa finalizado."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (op != 4);
    }

    static void registrar() {
        int tipo = entero("Tipo (1 Electrónico, 2 Alimento, 3 Ropa): ");
        if (tipo < 1 || tipo > 3) { System.out.println("Tipo no válido."); return; }

        System.out.print("Código: "); String c = sc.nextLine().trim();
        if (c.isEmpty() || encontrar(c) != null) {
            System.out.println("Código vacío o ya registrado."); return;
        }
        System.out.print("Nombre: "); String n = sc.nextLine().trim();
        double p = decimal("Precio: ");
        int q = entero("Cantidad: ");
        if (n.isEmpty() || p < 0 || q < 0) {
            System.out.println("Datos no válidos."); return;
        }

        Producto nuevo;
        if (tipo == 1)
            nuevo = new Electronico(c, n, p, q, entero("Garantía en meses: "));
        else if (tipo == 2) {
            System.out.print("Fecha de caducidad: ");
            nuevo = new Alimento(c, n, p, q, sc.nextLine());
        } else {
            System.out.print("Talla: ");
            nuevo = new Ropa(c, n, p, q, sc.nextLine());
        }
        inventario.add(nuevo);
        System.out.println("Producto registrado.");
    }

    static void mostrar() {
        if (inventario.isEmpty()) { System.out.println("Inventario vacío."); return; }
        double total = 0;
        // POLIMORFISMO: una lista Producto contiene los tres tipos de objetos.
        for (Producto p : inventario) {
            p.mostrar();
            total += p.calcularValor();
        }
        System.out.printf("Valor total del inventario: $%.2f%n", total);
    }

    static void buscar() {
        System.out.print("Código a buscar: ");
        Producto p = encontrar(sc.nextLine().trim());
        if (p == null) System.out.println("Producto no encontrado.");
        else p.mostrar();
    }

    static Producto encontrar(String c) {
        for (Producto p : inventario)
            if (p.codigo.equalsIgnoreCase(c)) return p;
        return null;
    }

    static int entero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try { int n = Integer.parseInt(sc.nextLine()); if (n >= 0) return n; }
            catch (NumberFormatException e) { }
            System.out.println("Escribe un número entero válido y no negativo.");
        }
    }

    static double decimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try { double n = Double.parseDouble(sc.nextLine()); if (Double.isFinite(n) && n >= 0) return n; }
            catch (NumberFormatException e) { }
            System.out.println("Escribe un precio válido y no negativo.");
        }
    }
}
