package br.edu.fatecpg.tecprog.atividade10.view;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.border.EmptyBorder;

import br.edu.fatecpg.tecprog.atividade10.model.Cliente;
import br.edu.fatecpg.tecprog.atividade10.model.Empresa;
import br.edu.fatecpg.tecprog.atividade10.model.Funcionario;

public class Jframe extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_Nome_Cliente;
	private JTextField textField_Email_Cliente;
	private JTextField textField_Nome_Funcionario;
	private JTextField textField_Email_Funcionario;
	private JTextField textField_Salario_Funcionario;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Jframe frame = new Jframe();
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
	public Jframe() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 826, 404);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		Empresa empresa = new Empresa();
		
		JTextPane textPane_Saida = new JTextPane();
		textPane_Saida.setBounds(247, 20, 253, 337);
		contentPane.add(textPane_Saida);
		
		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setBounds(95, 10, 31, 13);
		contentPane.add(lblCliente);
		
		JLabel lblNome = new JLabel("Nome");
		lblNome.setBounds(36, 32, 31, 13);
		contentPane.add(lblNome);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setBounds(36, 55, 31, 13);
		contentPane.add(lblEmail);
		
		JLabel lblFuncionario = new JLabel("Funcionário");
		lblFuncionario.setBounds(580, 10, 53, 13);
		contentPane.add(lblFuncionario);
		
		JLabel lblNome_Funcionario = new JLabel("Nome");
		lblNome_Funcionario.setBounds(531, 32, 31, 13);
		contentPane.add(lblNome_Funcionario);
		
		JLabel lblEmail_Funcionario = new JLabel("Email");
		lblEmail_Funcionario.setBounds(531, 55, 31, 13);
		contentPane.add(lblEmail_Funcionario);
		
		JLabel lblSalario_Funcionario = new JLabel("Salário");
		lblSalario_Funcionario.setBounds(531, 82, 32, 13);
		contentPane.add(lblSalario_Funcionario);
		
		textField_Nome_Cliente = new JTextField();
		textField_Nome_Cliente.setBounds(72, 29, 96, 18);
		contentPane.add(textField_Nome_Cliente);
		textField_Nome_Cliente.setColumns(10);
		
		textField_Email_Cliente = new JTextField();
		textField_Email_Cliente.setColumns(10);
		textField_Email_Cliente.setBounds(72, 55, 96, 18);
		contentPane.add(textField_Email_Cliente);
		
		textField_Nome_Funcionario = new JTextField();
		textField_Nome_Funcionario.setColumns(10);
		textField_Nome_Funcionario.setBounds(567, 29, 96, 18);
		contentPane.add(textField_Nome_Funcionario);
		
		textField_Email_Funcionario = new JTextField();
		textField_Email_Funcionario.setColumns(10);
		textField_Email_Funcionario.setBounds(567, 52, 96, 18);
		contentPane.add(textField_Email_Funcionario);
		
		textField_Salario_Funcionario = new JTextField();
		textField_Salario_Funcionario.setColumns(10);
		textField_Salario_Funcionario.setBounds(567, 78, 96, 18);
		contentPane.add(textField_Salario_Funcionario);
		
		JButton btn_Add_Cliente = new JButton("Adicionar Cliente");
		btn_Add_Cliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = textField_Nome_Cliente.getText();
				String email = textField_Email_Cliente.getText();
				Cliente c = new Cliente(nome, email);
				empresa.adicionarCliente(c);
			}
		});
		btn_Add_Cliente.setBounds(51, 92, 117, 20);
		contentPane.add(btn_Add_Cliente);
		
		JButton btn_Exibir_Cliente = new JButton("Exibir Clientes");
		btn_Exibir_Cliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textPane_Saida.setText(empresa.exibirClientes());
			}
		});
		btn_Exibir_Cliente.setBounds(51, 122, 117, 20);
		contentPane.add(btn_Exibir_Cliente);
		
		JButton btn_Add_Funcionario = new JButton("Adicionar Funcionário");
		btn_Add_Funcionario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = textField_Nome_Funcionario.getText();
				String email = textField_Email_Funcionario.getText();
				double salario = Double.parseDouble(textField_Salario_Funcionario.getText());
				Funcionario f = new Funcionario(nome, email, salario);
				empresa.adicionarFuncionario(f);
			}
		});
		btn_Add_Funcionario.setBounds(541, 109, 148, 20);
		contentPane.add(btn_Add_Funcionario);
		
		JButton btn_Exibir_Funcionario = new JButton("Exibir Funcionários");
		btn_Exibir_Funcionario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textPane_Saida.setText(empresa.exibirFuncionarios());
			}
		});
		btn_Exibir_Funcionario.setBounds(546, 139, 117, 20);
		contentPane.add(btn_Exibir_Funcionario);
		
		JButton btn_Exibir_FolhaSalario = new JButton("Exibir Folha");
		btn_Exibir_FolhaSalario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textPane_Saida.setText(empresa.calcularFolhaSalarial());
			}
		});
		btn_Exibir_FolhaSalario.setBounds(114, 296, 117, 20);
		contentPane.add(btn_Exibir_FolhaSalario);
		
		JButton btn_Exibir_Media = new JButton("Exibir Média");
		btn_Exibir_Media.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textPane_Saida.setText(empresa.exibirMediaSalarial());
			}
		});
		btn_Exibir_Media.setBounds(114, 320, 117, 20);
		contentPane.add(btn_Exibir_Media);

	}
}
