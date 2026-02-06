public class Producto {

    private String codigo;
    private String tipo;
    private String descripcion;
    private double costo;
    private double impuesto;

    public String getCodigo() {
        return codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getCosto() {
        return costo;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }

    public void mostrarProducto() {
        System.out.println("Código: " + codigo);
        System.out.println("Tipo: " + tipo);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Costo: $" + costo);
        System.out.println("Impuesto: " + impuesto + "%");
    }

    public double calcularPrecio(double utilidad) {
        double precioUtilidad = costo + (costo * utilidad / 100);
        double precioFinal = precioUtilidad + (precioUtilidad * impuesto / 100);
        return precioFinal;
    }
}
