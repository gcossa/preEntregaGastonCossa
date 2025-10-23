package PreEntrega;

import java.util.ArrayList;

public class Catalogo {

  ArrayList<Producto> listado = new ArrayList<>();
  int idSiguiente = 1;

  //Constructor default
  public Catalogo() {
  }

  public void AgregarProducto(String nombreProducto, double precioProducto) {
    Producto p = new Producto(nombreProducto, precioProducto, idSiguiente);
    listado.add(p);
    idSiguiente++;
    System.out.println("Producto creado");
    System.out.println(this.ObtenerProductoPorNombre(nombreProducto));
  }

  public void EliminarProducto(Producto p) {
    if (p.ObtenerStock() > 1) {
      p.DecrementarStock(1);
      System.out.printf("Producto eliminado, quedan %d unidades\n", p.ObtenerStock());
    } else {
      listado.remove(p);
      System.out.println("Producto eliminado");
    }
  }

  public Producto ObtenerProductoPorNombre(String nombreProducto) {
    for (Producto p : listado) {
      if (p.ObtenerNombre().equalsIgnoreCase(nombreProducto)) {
        return p;
      }
    }
    return null;
  }
}
