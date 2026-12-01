import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CalculadoraDescuentoGUI extends JFrame {
    private JTextField txtMonto;
    private JButton btnCalcular;
    private JTextArea areaResultado;
    private GestorDescuentos gestor;

    public CalculadoraDescuentoGUI() {
        super("Calculadora de Descuentos");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Regla lambda: si total > 10 → 15% descuento, si no → 0%
        gestor = new GestorDescuentos(monto -> monto > 10 ? monto * 0.15 : 0.0);

        // Panel superior
        JPanel panelEntrada = new JPanel(new FlowLayout());
        panelEntrada.add(new JLabel("Monto total:"));
        txtMonto = new JTextField(15);
        panelEntrada.add(txtMonto);
        btnCalcular = new JButton("Calcular Descuento");
        panelEntrada.add(btnCalcular);

        // Área de resultado
        areaResultado = new JTextArea(8, 35);
        areaResultado.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaResultado);

        add(panelEntrada, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Probar conexión BD al iniciar
        probarConexionBD();

        // Acción del botón
        btnCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcularDescuento();
            }
        });

        setVisible(true);
    }

    private void probarConexionBD() {
        areaResultado.append("🔄 Conectando a la base de datos...\n");
        String url = "jdbc:sqlite:tienda.db";
        
        try (Connection conn = DriverManager.getConnection(url)) {
            if (conn != null) {
                areaResultado.append("✅ Conexión exitosa a SQLite\n");
                DatabaseMetaData meta = conn.getMetaData();
                areaResultado.append("📋 Base de datos: " + meta.getDatabaseProductName() + "\n\n");
            }
        } catch (SQLException e) {
            areaResultado.append("❌ Error de conexión:\n");
            areaResultado.append("   " + e.getMessage() + "\n");
            areaResultado.append("⚠️ El programa seguirá funcionando sin base de datos.\n\n");
        }
    }

    private void calcularDescuento() {
        try {
            String texto = txtMonto.getText().trim();
            double monto = Double.parseDouble(texto);
            
            double descuento = gestor.calcular(monto);
            double totalPagar = monto - descuento;
            
            areaResultado.append("💰 Monto ingresado: $" + monto + "\n");
            
            if (monto > 10) {
                areaResultado.append("✅ Se aplica 15% de descuento: $" + String.format("%.2f", descuento) + "\n");
            } else {
                areaResultado.append("ℹ️ No aplica descuento (menor o igual a $10)\n");
            }
            
            areaResultado.append("💵 Total a pagar: $" + String.format("%.2f", totalPagar) + "\n");
            areaResultado.append("------------------------------------\n");
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor ingresa un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculadoraDescuentoGUI());
    }
}