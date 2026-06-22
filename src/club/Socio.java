package club;

import java.util.ArrayList;

public class Socio {

    public enum Tipo {
        VIP, REGULAR
    }

    public static final double FONDO_REGULAR = 50;
    public static final double FONDO_VIP = 100;
    public static final double MAXIMO_REGULAR = 1000;
    public static final double MAXIMO_VIP = 5000;

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipo;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio(String cedula, String nombre, Tipo tipo) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.tipo = tipo;

        if (tipo == Tipo.VIP) {
            fondos = FONDO_VIP;
        } else {
            fondos = FONDO_REGULAR;
        }

        facturas = new ArrayList<>();
        autorizados = new ArrayList<>();
    }

    public String darCedula() {
        return cedula;
    }

    public String darNombre() {
        return nombre;
    }

    public double darFondos() {
        return fondos;
    }

    public Tipo darTipo() {
        return tipo;
    }

    public ArrayList<Factura> darFacturas() {
        return new ArrayList<>(facturas);
    }

    public ArrayList<String> darAutorizados() {
        return new ArrayList<>(autorizados);
    }

    public void agregarAutorizado(String nombreAutorizado)
            throws ClubException {

        validarTexto(
                nombreAutorizado,
                "Ingrese el nombre del autorizado."
        );

        if (fondos <= 0) {
            throw new ClubException(
                    "El socio no tiene fondos."
            );
        }

        if (nombre.equalsIgnoreCase(nombreAutorizado)) {
            throw new ClubException(
                    "El socio no puede agregarse como autorizado."
            );
        }

        if (buscarAutorizado(nombreAutorizado) != null) {
            throw new ClubException(
                    "La persona ya está autorizada."
            );
        }

        autorizados.add(nombreAutorizado.trim());
    }

    public void eliminarAutorizado(String nombreAutorizado)
            throws ClubException {

        validarTexto(
                nombreAutorizado,
                "Ingrese el nombre del autorizado."
        );

        String autorizado = buscarAutorizado(nombreAutorizado);

        if (autorizado == null) {
            throw new ClubException(
                    "La persona autorizada no existe."
            );
        }

        for (Factura factura : facturas) {
            if (factura.darNombre().equalsIgnoreCase(autorizado)) {
                throw new ClubException(
                        "El autorizado tiene facturas pendientes."
                );
            }
        }

        autorizados.remove(autorizado);
    }

    public void registrarConsumo(
            String persona,
            String concepto,
            double valor
    ) throws ClubException {

        validarTexto(
                persona,
                "Ingrese el nombre de la persona."
        );

        validarTexto(
                concepto,
                "Ingrese el concepto del consumo."
        );

        if (valor <= 0) {
            throw new ClubException(
                    "El valor debe ser mayor que cero."
            );
        }

        if (!nombre.equalsIgnoreCase(persona)
                && buscarAutorizado(persona) == null) {

            throw new ClubException(
                    "La persona no es socio ni autorizado."
            );
        }

        if (valor > fondos) {
            throw new ClubException(
                    "Fondos insuficientes."
            );
        }

        Factura factura = new Factura(
                persona.trim(),
                concepto.trim(),
                valor
        );

        facturas.add(factura);
    }

    public void pagarFactura(int indice)
            throws ClubException {

        if (indice < 0 || indice >= facturas.size()) {
            throw new ClubException(
                    "Seleccione una factura válida."
            );
        }

        Factura factura = facturas.get(indice);

        if (factura.darValor() > fondos) {
            throw new ClubException(
                    "Fondos insuficientes para pagar la factura."
            );
        }

        fondos -= factura.darValor();
        facturas.remove(indice);
    }

    public void aumentarFondos(double valor)
            throws ClubException {

        if (valor <= 0) {
            throw new ClubException(
                    "El valor debe ser mayor que cero."
            );
        }

        double maximo;

        if (tipo == Tipo.VIP) {
            maximo = MAXIMO_VIP;
        } else {
            maximo = MAXIMO_REGULAR;
        }

        if (fondos + valor > maximo) {
            throw new ClubException(
                    "Se supera el máximo permitido de $"
                            + maximo
                            + "."
            );
        }

        fondos += valor;
    }

    public double calcularTotalConsumos() {
        double total = 0;

        for (Factura factura : facturas) {
            total += factura.darValor();
        }

        return total;
    }

    public boolean puedeEliminarse() {
        return tipo != Tipo.VIP
                && facturas.isEmpty()
                && autorizados.size() <= 1;
    }

    private String buscarAutorizado(String nombreAutorizado) {

        for (String autorizado : autorizados) {

            if (autorizado.equalsIgnoreCase(
                    nombreAutorizado.trim()
            )) {
                return autorizado;
            }
        }

        return null;
    }

    private void validarTexto(
            String texto,
            String mensaje
    ) throws ClubException {

        if (texto == null || texto.trim().isEmpty()) {
            throw new ClubException(mensaje);
        }
    }

    @Override
    public String toString() {
        return cedula
                + " - "
                + nombre
                + " - "
                + tipo
                + " - $"
                + String.format("%.2f", fondos);
    }
}