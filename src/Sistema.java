import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Sistema {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Producto> productos = new ArrayList<>();
    private List<Compra> compras = new ArrayList<>();
    private int userIdCounter = 1;
    private int productIdCounter = 1;
    private int compraIdCounter = 1;

    private Scanner sc = new Scanner(System.in);
    private Usuario usuarioLogueado = null;

    public void menu() {
        int opcion;
        do {
            System.out.println("\n--- SISTEMA ---");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Login");
            System.out.println("3. Alta producto");
            System.out.println("4. Listar productos");
            System.out.println("5. Registrar compra");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarUsuario();
                case 2 -> login();
                case 3 -> altaProducto();
                case 4 -> listarProductos();
                case 5 -> registrarCompra();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void registrarUsuario() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();
        System.out.print("Dirección: ");
        String dir = sc.nextLine();
        System.out.print("Teléfono: ");
        String tel = sc.nextLine();

        Cliente c = new Cliente(userIdCounter++, nombre, email, pass, dir, tel);
        usuarios.add(c);
        System.out.println("Usuario registrado como CLIENTE.");
    }

    private void login() {
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        for (Usuario u : usuarios) {
            if (u.getEmail().equals(email) && u.getPassword().equals(pass)) {
                usuarioLogueado = u;
                System.out.println("Login exitoso como " + u.getRol());
                return;
            }
        }
        System.out.println("Credenciales inválidas.");
    }

    private void altaProducto() {
        if (usuarioLogueado == null ||
                (!usuarioLogueado.getRol().equals("ADMIN") && !usuarioLogueado.getRol().equals("DUENA"))) {
            System.out.println("No tienes permisos para dar de alta productos.");
            return;
        }
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Descripción: ");
        String desc = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Stock: ");
        int stock = sc.nextInt();
        sc.nextLine();

        Producto p = new Producto(productIdCounter++, nombre, desc, precio, stock);
        productos.add(p);
        System.out.println("Producto agregado.");
    }

    private void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }
        for (Producto p : productos) {
            System.out.println(p.toString());
        }
    }

    private void registrarCompra() {
        if (usuarioLogueado == null || !usuarioLogueado.getRol().equals("CLIENTE")) {
            System.out.println("Solo los CLIENTES pueden comprar.");
            return;
        }
        if (productos.isEmpty()) {
            System.out.println("No hay productos para comprar.");
            return;
        }

        Compra compra = new Compra(compraIdCounter++, (Cliente) usuarioLogueado);
        String continuar;
        do {
            listarProductos();
            System.out.print("ID producto: ");
            int id = sc.nextInt();
            System.out.print("Cantidad: ");
            int cant = sc.nextInt();
            sc.nextLine();

            Producto elegido = productos.stream()
                    .filter(p -> p.getId() == id)
                    .findFirst()
                    .orElse(null);

            if (elegido != null && elegido.getStock() >= cant) {
                compra.agregarLinea(elegido, cant);
                System.out.println("Producto agregado a la compra.");
            } else {
                System.out.println("Producto no encontrado o stock insuficiente.");
            }

            System.out.print("¿Agregar otro producto? (s/n): ");
            continuar = sc.nextLine();
        } while (continuar.equalsIgnoreCase("s"));

        compras.add(compra);
        System.out.println("Compra registrada:\n" + compra.toString());
    }
}
