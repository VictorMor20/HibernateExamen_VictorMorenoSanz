import java.math.BigDecimal;

public class LineaDTO {
    private String producto;
    private Integer cantidad;
    private BigDecimal precioUnitario;

    public LineaDTO(String producto, Integer cantidad, BigDecimal precioUnitario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getProducto() { return producto; }
    public Integer getCantidad() { return cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }

    @Override
    public String toString() {
        return "LineaDTO{" +
                "producto='" + producto + '\'' +
                ", cantidad=" + cantidad +
                ", precioUnitario=" + precioUnitario +
                '}';
    }
}
