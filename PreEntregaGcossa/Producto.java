package PreEntrega;

public class Producto {

  private int stock = 0;
  private String nombre;
  private Double precio;
  private int id;

  // Constructor
  public Producto(String nombreProducto, Double precioProducto, int id) {
    this.nombre = nombreProducto;
    this.precio = precioProducto;
    this.stock++;
    this.id = id;
  }

  //Setters
  public Producto SetNombre(String nombre) {
    this.nombre = nombre;
    return this;
  }

  public Producto SetPrecio(double precio) {
    this.precio = precio;
    return this;
  }

  public Producto IncrementarStock(int cantidad) {
    this.stock += cantidad;
    return this;
  }

  public Producto DecrementarStock(int cantidad) {
    this.stock -= cantidad;
    return this;
  }

  //Getters
  public String ObtenerNombre() {
    return nombre;
  }

  public double ObtenerPrecio() {
    return precio;
  }

  public int ObtenerId() {
    return id;
  }

  public int ObtenerStock() {
    return stock;
  }

  @Override
  // Lo uso para indicar al compilador que estoy redefiniendo el metodo (toString en este caso)
  public String toString() {
    return String.format("""
            Producto:
          - Id: %d
          - Nombre: %s
          - Precio: $%.2f
          - Stock: %d
        """, id, nombre, precio, stock);
  }

}
