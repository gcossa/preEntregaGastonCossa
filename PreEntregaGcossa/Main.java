package PreEntrega;

import java.util.Scanner;

public class Main {

  public static void CrearProducto(Catalogo catalogo) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("## Crear Nuevo Producto ##");
    System.out.print("Ingrese el nombre del nuevo producto: ");
    String nombre = entrada.nextLine();
    Producto productoCreado = catalogo.ObtenerProductoPorNombre(nombre);
    if (productoCreado == null) {
      System.out.println("Ingrese el precio de venta del nuevo producto: ");
      double precio = entrada.nextDouble();
      catalogo.AgregarProducto(nombre, precio);
    } else {
      productoCreado.IncrementarStock(1);
      System.out.printf("Producto %s ya creado. se incrementa stock\n",
          productoCreado.ObtenerNombre());
      System.out.println(productoCreado.toString());
    }
  }

  public static void ListarProductos(Catalogo catalogo) {
    System.out.println("Lista de productos");
    for (Producto p : catalogo.listado) {
      System.out.println(p.toString());
    }
  }

  public static void BuscarProductoPorNombre(Catalogo catalogo) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("## Buscar un producto por nombre: ##");
    System.out.print("Ingrese el nombre del producto a buscar: ");
    String nombreProducto = entrada.nextLine();
    Producto productoBuscado = catalogo.ObtenerProductoPorNombre(nombreProducto);
    if (productoBuscado == null) {
      System.out.println("ERROR: El producto buscado no existe");
    } else {
      System.out.print(productoBuscado.toString());
    }
  }

  public static void EditarNombreProducto(Catalogo catalogo) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("## Editar un producto: ##");
    System.out.print("Ingrese el nombre del producto a editar: ");
    String nombreProducto = entrada.nextLine();
    Producto productoEditar = catalogo.ObtenerProductoPorNombre(nombreProducto);
    if (productoEditar == null) {
      System.out.println("ERROR: El producto buscado no existe");
    } else {
      System.out.println("Ingrese el nuevo nombre del producto: ");
      String nombreNuevo = entrada.nextLine();
      productoEditar.SetNombre(nombreNuevo);
      System.out.println("Nombre del producto modificado: ");
      System.out.print(productoEditar.toString());
    }
  }

  public static void BorrarProducto(Catalogo catalogo) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("## Borrar un producto: ##");
    System.out.print("Ingrese el nombre del producto a borrar: ");
    String nombreProducto = entrada.nextLine();
    Producto productoBorrar = catalogo.ObtenerProductoPorNombre(nombreProducto);
    if (productoBorrar == null) {
      System.out.println("ERROR: El producto buscado no existe");
    } else {
      catalogo.EliminarProducto(productoBorrar);
    }
  }

  static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    int opcionUsuario;
    Catalogo catalogo = new Catalogo();

    System.out.println("Te damos la bienvenida a la1"
        + " app de compras 🛒");
    label:
    while (true) {
      System.out.println("""
          ########################################
          Ingrese el número equivalente a la opción:
          0 - Finaliza el programa
          1 - Crea un Producto
          2 - Listar Productos
          3 - Búsqueda por nombre
          4 - Editar nombre producto
          5 - Borrar producto
          ########################################
          """);
      opcionUsuario = entrada.nextInt();
      switch (opcionUsuario) {
        case 1 -> CrearProducto(catalogo);
        case 2 -> ListarProductos(catalogo);
        case 3 -> BuscarProductoPorNombre(catalogo);
        case 4 -> EditarNombreProducto(catalogo);
        case 5 -> BorrarProducto(catalogo);
        case 6 -> System.out.println("Funcionalidad en progreso...");
        case 0 -> {
          System.out.println("Gracias por usar la app!");
          break label; // corta el bucle donde se ejecuta
        }
        default -> System.out.println("Opción incorrecta, intente de nuevo");
      }
    }
  }
}