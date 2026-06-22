package club;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VentanaClub extends JFrame {

    private Club club;

    private DefaultListModel<String> modeloSocios;
    private DefaultListModel<String> modeloAutorizados;
    private DefaultListModel<String> modeloFacturas;

    public VentanaClub() {

        club = new Club();

        modeloSocios = new DefaultListModel<>();
        modeloAutorizados = new DefaultListModel<>();
        modeloFacturas = new DefaultListModel<>();

        setTitle("Club Social");
        setSize(760, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane pestanas = new JTabbedPane();

        pestanas.addTab(
                "Socios",
                crearPanelSocios()
        );

        pestanas.addTab(
                "Autorizados",
                crearPanelAutorizados()
        );

        pestanas.addTab(
                "Consumos",
                crearPanelConsumos()
        );

        pestanas.addTab(
                "Pagos",
                crearPanelPagos()
        );

        pestanas.addTab(
                "Consultas",
                crearPanelConsultas()
        );

        add(pestanas);
    }

    private JPanel crearPanelSocios() {

        JPanel panel = crearPanelBase();

        JPanel formulario = new JPanel(
                new GridLayout(4, 2, 10, 10)
        );

        JTextField txtCedula = new JTextField();
        JTextField txtNombre = new JTextField();

        JComboBox<Socio.Tipo> comboTipo =
                new JComboBox<>(Socio.Tipo.values());

        JButton btnAfiliar =
                new JButton("Afiliar socio");

        JList<String> listaSocios =
                new JList<>(modeloSocios);

        formulario.add(new JLabel("Cédula"));
        formulario.add(txtCedula);

        formulario.add(new JLabel("Nombre"));
        formulario.add(txtNombre);

        formulario.add(new JLabel("Tipo"));
        formulario.add(comboTipo);

        formulario.add(new JLabel(""));
        formulario.add(btnAfiliar);

        btnAfiliar.addActionListener(e -> {

            try {

                club.afiliarSocio(
                        txtCedula.getText(),
                        txtNombre.getText(),
                        (Socio.Tipo) comboTipo.getSelectedItem()
                );

                actualizarSocios();

                txtCedula.setText("");
                txtNombre.setText("");

                mostrarMensaje(
                        "Socio afiliado correctamente."
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        panel.add(
                formulario,
                BorderLayout.NORTH
        );

        panel.add(
                new JScrollPane(listaSocios),
                BorderLayout.CENTER
        );

        return panel;
    }

    private JPanel crearPanelAutorizados() {

        JPanel panel = crearPanelBase();

        JPanel formulario = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        JTextField txtCedula = new JTextField();
        JTextField txtNombre = new JTextField();

        JButton btnAgregar =
                new JButton("Agregar");

        JButton btnEliminar =
                new JButton("Eliminar");

        JButton btnConsultar =
                new JButton("Consultar");

        JList<String> listaAutorizados =
                new JList<>(modeloAutorizados);

        JPanel botones = new JPanel();

        botones.add(btnAgregar);
        botones.add(btnEliminar);
        botones.add(btnConsultar);

        formulario.add(
                new JLabel("Cédula del socio")
        );

        formulario.add(txtCedula);

        formulario.add(
                new JLabel("Nombre autorizado")
        );

        formulario.add(txtNombre);

        formulario.add(new JLabel(""));
        formulario.add(botones);

        btnAgregar.addActionListener(e -> {

            try {

                club.agregarAutorizadoSocio(
                        txtCedula.getText(),
                        txtNombre.getText()
                );

                actualizarAutorizados(
                        txtCedula.getText()
                );

                txtNombre.setText("");

                mostrarMensaje(
                        "Autorizado agregado correctamente."
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        btnEliminar.addActionListener(e -> {

            try {

                club.eliminarAutorizadoSocio(
                        txtCedula.getText(),
                        txtNombre.getText()
                );

                actualizarAutorizados(
                        txtCedula.getText()
                );

                txtNombre.setText("");

                mostrarMensaje(
                        "Autorizado eliminado correctamente."
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        btnConsultar.addActionListener(e -> {

            try {

                actualizarAutorizados(
                        txtCedula.getText()
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        panel.add(
                formulario,
                BorderLayout.NORTH
        );

        panel.add(
                new JScrollPane(listaAutorizados),
                BorderLayout.CENTER
        );

        return panel;
    }

    private JPanel crearPanelConsumos() {

        JPanel panel = crearPanelBase();

        JPanel formulario = new JPanel(
                new GridLayout(5, 2, 10, 10)
        );

        JTextField txtCedula = new JTextField();
        JTextField txtPersona = new JTextField();
        JTextField txtConcepto = new JTextField();
        JTextField txtValor = new JTextField();

        JButton btnRegistrar =
                new JButton("Registrar consumo");

        JButton btnConsultar =
                new JButton("Consultar facturas");

        JList<String> listaFacturas =
                new JList<>(modeloFacturas);

        JPanel botones = new JPanel();

        botones.add(btnRegistrar);
        botones.add(btnConsultar);

        formulario.add(
                new JLabel("Cédula del socio")
        );

        formulario.add(txtCedula);

        formulario.add(
                new JLabel("Persona que consume")
        );

        formulario.add(txtPersona);

        formulario.add(
                new JLabel("Concepto")
        );

        formulario.add(txtConcepto);

        formulario.add(
                new JLabel("Valor")
        );

        formulario.add(txtValor);

        formulario.add(new JLabel(""));
        formulario.add(botones);

        btnRegistrar.addActionListener(e -> {

            try {

                club.registrarConsumo(
                        txtCedula.getText(),
                        txtPersona.getText(),
                        txtConcepto.getText(),
                        leerValor(txtValor)
                );

                actualizarFacturas(
                        txtCedula.getText()
                );

                txtConcepto.setText("");
                txtValor.setText("");

                mostrarMensaje(
                        "Consumo registrado correctamente."
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        btnConsultar.addActionListener(e -> {

            try {

                actualizarFacturas(
                        txtCedula.getText()
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        panel.add(
                formulario,
                BorderLayout.NORTH
        );

        panel.add(
                new JScrollPane(listaFacturas),
                BorderLayout.CENTER
        );

        return panel;
    }

    private JPanel crearPanelPagos() {

        JPanel panel = crearPanelBase();

        JPanel formulario = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        JTextField txtCedula = new JTextField();
        JTextField txtFondos = new JTextField();

        JButton btnAumentar =
                new JButton("Aumentar fondos");

        JButton btnConsultar =
                new JButton("Consultar facturas");

        JButton btnPagar =
                new JButton("Pagar seleccionada");

        JList<String> listaFacturas =
                new JList<>(modeloFacturas);

        JPanel botones = new JPanel();

        botones.add(btnAumentar);
        botones.add(btnConsultar);
        botones.add(btnPagar);

        formulario.add(
                new JLabel("Cédula del socio")
        );

        formulario.add(txtCedula);

        formulario.add(
                new JLabel("Valor para aumentar fondos")
        );

        formulario.add(txtFondos);

        formulario.add(new JLabel(""));
        formulario.add(botones);

        btnAumentar.addActionListener(e -> {

            try {

                club.aumentarFondosSocio(
                        txtCedula.getText(),
                        leerValor(txtFondos)
                );

                actualizarSocios();

                txtFondos.setText("");

                mostrarMensaje(
                        "Fondos aumentados correctamente."
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        btnConsultar.addActionListener(e -> {

            try {

                actualizarFacturas(
                        txtCedula.getText()
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        btnPagar.addActionListener(e -> {

            try {

                int indice =
                        listaFacturas.getSelectedIndex();

                club.pagarFacturaSocio(
                        txtCedula.getText(),
                        indice
                );

                actualizarFacturas(
                        txtCedula.getText()
                );

                actualizarSocios();

                mostrarMensaje(
                        "Factura pagada correctamente."
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        panel.add(
                formulario,
                BorderLayout.NORTH
        );

        panel.add(
                new JScrollPane(listaFacturas),
                BorderLayout.CENTER
        );

        return panel;
    }

    private JPanel crearPanelConsultas() {

        JPanel panel = new JPanel(
                new GridLayout(4, 1, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        100,
                        30,
                        100
                )
        );

        JTextField txtCedula = new JTextField();

        JButton btnTotal =
                new JButton(
                        "Consultar total de consumos"
                );

        JButton btnEliminar =
                new JButton(
                        "¿Se puede eliminar?"
                );

        JLabel lblResultado =
                new JLabel(
                        "Resultado",
                        SwingConstants.CENTER
                );

        JPanel botones = new JPanel();

        botones.add(btnTotal);
        botones.add(btnEliminar);

        panel.add(
                new JLabel("Cédula del socio")
        );

        panel.add(txtCedula);
        panel.add(botones);
        panel.add(lblResultado);

        btnTotal.addActionListener(e -> {

            try {

                double total =
                        club.darTotalConsumosSocio(
                                txtCedula.getText()
                        );

                lblResultado.setText(
                        "Total de consumos: $"
                                + String.format("%.2f", total)
                );

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        btnEliminar.addActionListener(e -> {

            try {

                boolean puede =
                        club.sePuedeEliminarSocio(
                                txtCedula.getText()
                        );

                if (puede) {

                    lblResultado.setText(
                            "Sí se puede eliminar"
                    );

                } else {

                    lblResultado.setText(
                            "No se puede eliminar"
                    );
                }

            } catch (ClubException ex) {

                mostrarError(ex.getMessage());
            }
        });

        return panel;
    }

    private JPanel crearPanelBase() {

        JPanel panel = new JPanel(
                new BorderLayout(10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        return panel;
    }

    private void actualizarSocios() {

        modeloSocios.clear();

        for (Socio socio : club.darSocios()) {
            modeloSocios.addElement(
                    socio.toString()
            );
        }
    }

    private void actualizarAutorizados(
            String cedula
    ) throws ClubException {

        modeloAutorizados.clear();

        ArrayList<String> autorizados =
                club.darAutorizadosSocio(cedula);

        for (String autorizado : autorizados) {

            modeloAutorizados.addElement(
                    autorizado
            );
        }
    }

    private void actualizarFacturas(
            String cedula
    ) throws ClubException {

        modeloFacturas.clear();

        ArrayList<Factura> facturas =
                club.darFacturasSocio(cedula);

        for (Factura factura : facturas) {

            modeloFacturas.addElement(
                    factura.toString()
            );
        }
    }

    private double leerValor(
            JTextField campo
    ) throws ClubException {

        try {

            String texto = campo
                    .getText()
                    .trim()
                    .replace(",", ".");

            return Double.parseDouble(texto);

        } catch (NumberFormatException e) {

            throw new ClubException(
                    "Ingrese un valor numérico válido."
            );
        }
    }

    private void mostrarMensaje(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje
        );
    }

    private void mostrarError(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}