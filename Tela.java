package derickads;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import java.awt.SystemColor;
import java.awt.CardLayout;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JButton;

public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Tela() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(146, 109, 130));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-fast-food-64.png"));
		lblNewLabel.setBounds(10, 0, 69, 51);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setForeground(new Color(0, 0, 255));
		panel.setBounds(10, 53, 373, 197);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblTamanho = new JLabel("Escolha o tamanho: ");
		lblTamanho.setFont(new Font("Yu Gothic UI", Font.PLAIN, 14));
		lblTamanho.setBounds(51, 66, 134, 14);
		panel.add(lblTamanho);
		
		JRadioButton RdGrande = new JRadioButton("Grande");
		RdGrande.setBounds(51, 87, 71, 23);
		panel.add(RdGrande);
		
		JRadioButton rdMedia = new JRadioButton("Média");
		rdMedia.setBounds(124, 87, 61, 23);
		panel.add(rdMedia);
		
		JRadioButton rdPequena = new JRadioButton("Pequena");
		rdPequena.setBounds(200, 87, 81, 23);
		panel.add(rdPequena);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-hamburger-30.png"));
		lblNewLabel_1.setBounds(10, 11, 30, 46);
		panel.add(lblNewLabel_1);
		
		JLabel lblLanche = new JLabel("Escolha seu lanche :");
		lblLanche.setBounds(53, 28, 120, 14);
		panel.add(lblLanche);
		lblLanche.setFont(new Font("Yu Gothic UI", Font.PLAIN, 14));
		
		JComboBox cmBoxLanche = new JComboBox();
		cmBoxLanche.setBounds(193, 26, 170, 21);
		panel.add(cmBoxLanche);
		cmBoxLanche.setBackground(new Color(255, 255, 255));
		cmBoxLanche.setModel(new DefaultComboBoxModel(new String[] {"", "X-Burger", "X-Salada", "X-Bacon"}));
		cmBoxLanche.setFont(new Font("Tahoma", Font.PLAIN, 12));
		cmBoxLanche.setToolTipText("");
		
		JLabel lblNewLabel_1_1 = new JLabel("");
		lblNewLabel_1_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-french-fries-30.png"));
		lblNewLabel_1_1.setBounds(10, 52, 30, 46);
		panel.add(lblNewLabel_1_1);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"", "Coca Cola Zero", "Coca Cola", "Fanta", "Guaraná", "Suco de Maracujá"}));
		comboBox.setBounds(193, 117, 170, 22);
		panel.add(comboBox);
		
		JLabel lblEscolhaSuaBebida = new JLabel("Escolha sua bebida: ");
		lblEscolhaSuaBebida.setFont(new Font("Yu Gothic UI", Font.PLAIN, 14));
		lblEscolhaSuaBebida.setBounds(51, 117, 134, 14);
		panel.add(lblEscolhaSuaBebida);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("");
		lblNewLabel_1_1_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-lemonade-48.png"));
		lblNewLabel_1_1_1.setBounds(0, 111, 48, 46);
		panel.add(lblNewLabel_1_1_1);
		
		JCheckBox chckBacon = new JCheckBox("Bacon");
		chckBacon.setBounds(39, 167, 61, 23);
		panel.add(chckBacon);
		
		JCheckBox chckCheddar = new JCheckBox("Cheddar");
		chckCheddar.setBounds(100, 167, 85, 23);
		panel.add(chckCheddar);
		
		JLabel lblAdicionais = new JLabel("Adicionais ");
		lblAdicionais.setFont(new Font("Yu Gothic UI", Font.BOLD, 10));
		lblAdicionais.setBounds(51, 152, 61, 14);
		panel.add(lblAdicionais);
		
		JButton btnPedir = new JButton("Pedir");
		btnPedir.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-check-48.png"));
		btnPedir.setBounds(224, 167, 128, 23);
		panel.add(btnPedir);
		
		JLabel lblTitulo = new JLabel("Faça o seu pedido");
		lblTitulo.setBounds(135, 17, 134, 14);
		contentPane.add(lblTitulo);
		lblTitulo.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));

	}
}
