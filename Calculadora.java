import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculadora extends JFrame {

    // Declaración de variables Inputs
    private JTextField q1, q2, q3, q4, mask;
    private JButton btnCalcular;
    
    // Declaración de variables Outputs y Etiquetas
    private JLabel claseIP, defaultMaskLabel, subnetMaskLabel;
    private JLabel availableNet, availableHost;
    private JTextField decNetwork, decAddress, decMask, decBroadcast;
    private JTextField binAddress, binNetwork, binBroadcast, binMask;
    
    // Etiquetas de texto fijo 
    private JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, jLabel7;
    private JLabel jLabel8, jLabel9, jLabel10, jLabel11, jLabel12, jLabel13;
    private JLabel jLabel14, jLabel15, jLabel16, jLabel17, jLabel18, jLabel19, jLabel20;
    private JComboBox<String> optionMenu;
    private JTextField optionField;
    private JButton calculateButton, jButton1;
    private JScrollPane jScrollPane1, jScrollPane2;
    private JLabel optionLabel;

    public Calculadora() {
        setTitle("Calculadora de Direcciones IP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Inicializa los componentes principales
        inicializarComponentes();
        
        // Configura la ventana
        pack();
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        // Inicializamos los campos de entrada de los octetos
        q1 = new JTextField("192");
        q2 = new JTextField("168");
        q3 = new JTextField("1");
        q4 = new JTextField("1");
        mask = new JTextField("24");
        
        // Inicializamos el botón y le agregamos la lógica
        btnCalcular = new JButton("Calcular");
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularIP(); // <-- Aquí llamamos a la lógica de red
            }
        });

        // Inicializamos las etiquetas de salida
        claseIP = new JLabel("-");
        defaultMaskLabel = new JLabel("-");
        subnetMaskLabel = new JLabel("-");
        availableNet = new JLabel("-");
        availableHost = new JLabel("-");

        // Inicializar el resto de variables vacías para que tu layout compile
        jLabel1 = new JLabel("IP:"); jLabel2 = new JLabel("/");
        jLabel3 = new JLabel(""); jLabel4 = new JLabel(""); jLabel5 = new JLabel("");
        jLabel6 = new JLabel(""); jLabel7 = new JLabel(""); jLabel8 = new JLabel("");
        jLabel9 = new JLabel(""); jLabel10 = new JLabel(""); jLabel11 = new JLabel("");
        jLabel12 = new JLabel(""); jLabel13 = new JLabel("Hosts:"); jLabel14 = new JLabel("Redes:");
        jLabel15 = new JLabel("Clase:"); jLabel16 = new JLabel("Máscara Default:");
        jLabel17 = new JLabel(""); jLabel18 = new JLabel(""); jLabel19 = new JLabel("");
        jLabel20 = new JLabel("Máscara Subred:"); optionLabel = new JLabel("");
        
        decNetwork = new JTextField(); decAddress = new JTextField(); decMask = new JTextField();
        decBroadcast = new JTextField(); binAddress = new JTextField(); binNetwork = new JTextField();
        binBroadcast = new JTextField(); binMask = new JTextField();
        optionField = new JTextField(); optionMenu = new JComboBox<>();
        calculateButton = new JButton("Calc2"); jButton1 = new JButton("Salir");
        jScrollPane1 = new JScrollPane(); jScrollPane2 = new JScrollPane();

        // Aplicamos el layout que tú enviaste
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        
        // === CÓDIGO DE DISEÑO ===
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel8)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel12))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(decNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(decAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(decMask, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(decBroadcast, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(binAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(binNetwork, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(binBroadcast, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(binMask, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel17)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(optionMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(optionLabel)
                            .addComponent(optionField, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(calculateButton)
                            .addComponent(jLabel18)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(q4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(mask, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(availableHost))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(availableNet))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel20)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(subnetMaskLabel))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(claseIP))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(defaultMaskLabel))
                            .addComponent(btnCalcular, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())

        );
    }

    // =========================================================
    // LÓGICA PRINCIPAL DE REDES
    // =========================================================
    private void calcularIP() {
        try {
            // Obtenemos el valor del primer octeto
            int primerOcteto = Integer.parseInt(q1.getText());
            
            // Validamos que sea un número válido de IP
            if(primerOcteto < 0 || primerOcteto > 255) {
                JOptionPane.showMessageDialog(this, "El octeto debe estar entre 0 y 255");
                return;
            }

            // Aplicamos las reglas para determinar la clase de IP, máscara por defecto y redes disponibles:
            if (primerOcteto >= 1 && primerOcteto <= 127) {
                claseIP.setText("A (Unicast)");
                defaultMaskLabel.setText("255.0.0.0");
                availableNet.setText("128 (2^7)");
            } 
            else if (primerOcteto >= 128 && primerOcteto <= 191) {
                claseIP.setText("B (Unicast)");
                defaultMaskLabel.setText("255.255.0.0");
                availableNet.setText("16,384 (2^14)");
            } 
            else if (primerOcteto >= 192 && primerOcteto <= 223) {
                claseIP.setText("C (Unicast)");
                defaultMaskLabel.setText("255.255.255.0");
                availableNet.setText("2,097,152 (2^21)");
            } 
            else if (primerOcteto >= 224 && primerOcteto <= 239) {
                claseIP.setText("D (Multicast)");
                defaultMaskLabel.setText("255.255.255.255");
                availableNet.setText("N/A (Multidifusión)");
            } 
            else if (primerOcteto >= 240 && primerOcteto <= 255) {
                claseIP.setText("E (Experimental)");
                defaultMaskLabel.setText("N/A (Reservado)");
                availableNet.setText("N/A (Reservado)");
            } else {
                claseIP.setText("Inválida / Especial");
                defaultMaskLabel.setText("-");
                availableNet.setText("-");
            }

            // Mostrar la IP completa en el campo de texto decAddress
            decAddress.setText(q1.getText() + "." + q2.getText() + "." + q3.getText() + "." + q4.getText());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, ingresa solo números enteros en los octetos.");
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new Calculadora().setVisible(true);
        });
    }
}