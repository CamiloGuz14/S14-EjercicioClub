package club;

import java.util.ArrayList;

public class Club {

    public static final int MAXIMO_VIP = 3;

    private ArrayList<Socio> socios;

    public Club() {
        socios = new ArrayList<>();
    }

    public ArrayList<Socio> darSocios() {
        return new ArrayList<>(socios);
    }

    public void afiliarSocio(
            String cedula,
            String nombre,
            Socio.Tipo tipo
    ) throws ClubException {

        validarTexto(
                cedula,
                "Ingrese la cédula."
        );

        validarTexto(
                nombre,
                "Ingrese el nombre."
        );

        if (tipo == null) {
            throw new ClubException(
                    "Seleccione el tipo de socio."
            );
        }

        if (buscarSocio(cedula) != null) {
            throw new ClubException(
                    "Ya existe un socio con esa cédula."
            );
        }

        if (tipo == Socio.Tipo.VIP
                && contarSociosVIP() >= MAXIMO_VIP) {

            throw new ClubException(
                    "Solo se permiten 3 socios VIP."
            );
        }

        Socio socio = new Socio(
                cedula.trim(),
                nombre.trim(),
                tipo
        );

        socios.add(socio);
    }

    public Socio buscarSocio(String cedula) {

        if (cedula == null) {
            return null;
        }

        for (Socio socio : socios) {

            if (socio.darCedula().equals(cedula.trim())) {
                return socio;
            }
        }

        return null;
    }

    public int contarSociosVIP() {
        int total = 0;

        for (Socio socio : socios) {

            if (socio.darTipo() == Socio.Tipo.VIP) {
                total++;
            }
        }

        return total;
    }

    public void agregarAutorizadoSocio(
            String cedula,
            String nombre
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);
        socio.agregarAutorizado(nombre);
    }

    public void eliminarAutorizadoSocio(
            String cedula,
            String nombre
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);
        socio.eliminarAutorizado(nombre);
    }

    public ArrayList<String> darAutorizadosSocio(
            String cedula
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);
        return socio.darAutorizados();
    }

    public void registrarConsumo(
            String cedula,
            String persona,
            String concepto,
            double valor
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);

        socio.registrarConsumo(
                persona,
                concepto,
                valor
        );
    }

    public ArrayList<Factura> darFacturasSocio(
            String cedula
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);
        return socio.darFacturas();
    }

    public void pagarFacturaSocio(
            String cedula,
            int indice
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);
        socio.pagarFactura(indice);
    }

    public void aumentarFondosSocio(
            String cedula,
            double valor
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);
        socio.aumentarFondos(valor);
    }

    public double darTotalConsumosSocio(
            String cedula
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);
        return socio.calcularTotalConsumos();
    }

    public boolean sePuedeEliminarSocio(
            String cedula
    ) throws ClubException {

        Socio socio = obtenerSocio(cedula);
        return socio.puedeEliminarse();
    }

    private Socio obtenerSocio(String cedula)
            throws ClubException {

        validarTexto(
                cedula,
                "Ingrese la cédula."
        );

        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            throw new ClubException(
                    "No existe un socio con esa cédula."
            );
        }

        return socio;
    }

    private void validarTexto(
            String texto,
            String mensaje
    ) throws ClubException {

        if (texto == null || texto.trim().isEmpty()) {
            throw new ClubException(mensaje);
        }
    }
}