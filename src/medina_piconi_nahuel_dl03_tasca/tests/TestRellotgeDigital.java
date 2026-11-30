/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medina_piconi_nahuel_dl03_tasca.tests;

import medina_piconi_nahuel_dl03_tasca.component.RellotgeDigital;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalTime;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

/**
 *
 * @author gerre
 */
public class TestRellotgeDigital extends JFrame {

    private final RellotgeDigital rellotge;
    private final JCheckBox chkFormat24H;
    private final JCheckBox chkAlarmaActiva;
    private final JSpinner spnHora;
    private final JSpinner spnMinut;
    private final JTextField txtMissatge;
    private final JLabel lblEstat;

    public TestRellotgeDigital() {
        super("Prova Rellotge Digital - DI03");

        rellotge = new RellotgeDigital();
        rellotge.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        rellotge.setOpaque(true);
        rellotge.setBackground(new Color(24, 28, 36));
        rellotge.setForeground(new Color(110, 231, 183));

        LocalTime suggerit = LocalTime.now().plusMinutes(1);
        chkFormat24H = new JCheckBox("Format 24 hores", rellotge.isFormat24H());
        chkAlarmaActiva = new JCheckBox("Alarma activa", rellotge.isAlarmaActiva());
        spnHora = new JSpinner(new SpinnerNumberModel(suggerit.getHour(), 0, 23, 1));
        spnMinut = new JSpinner(new SpinnerNumberModel(suggerit.getMinute(), 0, 59, 1));
        txtMissatge = new JTextField("Alarma programada!", 20);
        lblEstat = new JLabel("Alarma desactivada");

        inicialitzarInterficie();
        inicialitzarEsdeveniments();

        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void inicialitzarInterficie() {
        setLayout(new BorderLayout(12, 12));

        JPanel panelRellotge = new JPanel(new BorderLayout());
        panelRellotge.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));
        panelRellotge.add(rellotge, BorderLayout.CENTER);
        add(panelRellotge, BorderLayout.NORTH);

        JPanel panelConfig = new JPanel(new GridBagLayout());
        panelConfig.setBorder(BorderFactory.createTitledBorder("Configuració del rellotge i alarma"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panelConfig.add(chkFormat24H, gbc);

        gbc.gridy = 1;
        panelConfig.add(chkAlarmaActiva, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        panelConfig.add(new JLabel("Hora alarma (0-23):"), gbc);
        gbc.gridx = 1;
        panelConfig.add(spnHora, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        panelConfig.add(new JLabel("Minut alarma (0-59):"), gbc);
        gbc.gridx = 1;
        panelConfig.add(spnMinut, gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        panelConfig.add(new JLabel("Missatge:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panelConfig.add(txtMissatge, gbc);

        JButton btnProgramar = new JButton("Programar alarma");
        btnProgramar.addActionListener(e -> programarAlarma(true));
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        panelBotons.add(btnProgramar);

        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panelConfig.add(panelBotons, gbc);

        JPanel panelCentre = new JPanel(new BorderLayout());
        panelCentre.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        panelCentre.add(panelConfig, BorderLayout.CENTER);
        add(panelCentre, BorderLayout.CENTER);

        JPanel panelEstat = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelEstat.setBorder(BorderFactory.createEmptyBorder(0, 12, 10, 12));
        panelEstat.add(lblEstat);
        add(panelEstat, BorderLayout.SOUTH);
    }

    private void inicialitzarEsdeveniments() {
        chkFormat24H.addActionListener(e -> rellotge.setFormat24H(chkFormat24H.isSelected()));

        chkAlarmaActiva.addActionListener(e -> {
            if (chkAlarmaActiva.isSelected()) {
                programarAlarma(false);
            } else {
                rellotge.setAlarmaActiva(false);
                lblEstat.setText("Alarma desactivada");
            }
        });

        rellotge.addAlarmaListener(event -> {
            String resum = String.format("Alarma disparada (%02d:%02d): %s",
                    event.getHora(), event.getMinut(), event.getMissatge());
            lblEstat.setText(resum);
            JOptionPane.showMessageDialog(
                    TestRellotgeDigital.this,
                    event.getMissatge(),
                    String.format("Alarma %02d:%02d", event.getHora(), event.getMinut()),
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                rellotge.aturarRellotge();
            }
        });
    }

    private void programarAlarma(boolean forcarActivacio) {
        int hora = (Integer) spnHora.getValue();
        int minut = (Integer) spnMinut.getValue();
        String missatge = txtMissatge.getText().trim();
        if (missatge.isEmpty()) {
            missatge = "Alarma activada!";
            txtMissatge.setText(missatge);
        }

        rellotge.setHoraAlarma(hora);
        rellotge.setMinutAlarma(minut);
        rellotge.setMissatgeAlarma(missatge);

        if (forcarActivacio) {
            chkAlarmaActiva.setSelected(true);
        }
        rellotge.setAlarmaActiva(chkAlarmaActiva.isSelected());

        if (rellotge.isAlarmaActiva()) {
            lblEstat.setText(String.format("Alarma programada a les %02d:%02d", hora, minut));
        } else {
            lblEstat.setText("Alarma desactivada");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestRellotgeDigital().setVisible(true));
    }
}
