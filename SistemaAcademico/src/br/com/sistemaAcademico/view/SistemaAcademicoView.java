package br.com.sistemaAcademico.view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import br.com.sistemaAcademico.dao.SistemaDAO;
import br.com.sistemaAcademico.model.Aluno;
import br.com.sistemaAcademico.model.NotaFalta;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
import java.util.List;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
public class SistemaAcademicoView extends JFrame {

    private JTabbedPane tabbedPane;
    private SistemaDAO controller;
    // Componentes - Dados Pessoais / Curso
    private JTextField txtRgm, txtNome, txtEmail, txtEndereco, txtMunicipio;
    private JFormattedTextField txtDataNasc, txtCpf, txtCelular;
    private JComboBox<String> cbUf, cbCurso, cbCampus;
    private JRadioButton rbMatutino, rbVespertino, rbNoturno;
    private ButtonGroup bgPeriodo;

    // Componentes - Notas e Faltas
    private JTextField txtRgmNotas, txtFaltas; // Faltas e RGM continuam texto
    private JComboBox<String> cbDisciplina, cbSemestre, cbNota; // Novos Combos
    private JLabel lblNomeAlunoNotas, lblCursoAlunoNotas;

    // Componentes - Boletim
    private JTextArea txtAreaBoletim;
    private JTextField txtRgmBoletim;

    public SistemaAcademicoView() {
        controller = new SistemaDAO();
        
        setTitle("Sistema Acadêmico - Padrão MVC");
        setSize(646, 524);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        configurarMenu();
        getContentPane().setLayout(null);

        tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(0, 0, 634, 459);
        tabbedPane.addTab("Dados Pessoais", criarPainelDadosPessoais());
        tabbedPane.addTab("Curso", criarPainelCurso());
        tabbedPane.addTab("Notas e Faltas", criarPainelNotasFaltas());
        tabbedPane.addTab("Boletim", criarPainelBoletim());

        getContentPane().add(tabbedPane);
    }

    private void configurarMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuAluno = new JMenu("Aluno");

        JMenuItem miSalvar = new JMenuItem("Salvar");
        miSalvar.addActionListener(e -> {
			try {
				acaoSalvar(e);
			} catch (Exception e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
		});
        menuAluno.add(miSalvar);
        
        JMenuItem miAlterar = new JMenuItem("Alterar");
        miAlterar.addActionListener(e -> {
			try {
				acaoAlterar(e);
			} catch (HeadlessException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
        menuAluno.add(miAlterar);
        
        JMenuItem miExcluir = new JMenuItem("Excluir");
        miExcluir.addActionListener(e -> {
			try {
				acaoExcluir(e);
			} catch (HeadlessException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
        menuAluno.add(miExcluir);
        
        JMenuItem miConsultar = new JMenuItem("Consultar");
        miConsultar.addActionListener(e -> {
			try {
				acaoConsultar(e);
			} catch (Exception e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
		});
        menuAluno.add(miConsultar);

        JMenuItem miSair = new JMenuItem("Sair");
        miSair.addActionListener(e -> System.exit(0));
        menuAluno.add(miSair);

        menuBar.add(menuAluno);
        setJMenuBar(menuBar);
        // falta adcionar função de nota e falta aqui, desculpa :(
        JMenu menuNotaFalta = new JMenu("Notas e Faltas");
        menuBar.add(menuNotaFalta);
        
        JMenuItem miSalvar_1 = new JMenuItem("Salvar");
        miSalvar_1.addActionListener(this::acaoSalvarNota);
        menuNotaFalta.add(miSalvar_1);
        
        JMenuItem miAlterar_1 = new JMenuItem("Alterar");
        miAlterar_1.addActionListener(this::acaoAlterarNota);
        menuNotaFalta.add(miAlterar_1);
        
        JMenuItem miExcluir_1 = new JMenuItem("Excluir");
        miExcluir_1.addActionListener(e -> {
			try {
				acaoExcluirNota(e);
			} catch (HeadlessException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
        menuNotaFalta.add(miExcluir_1);
        
        JMenuItem miConsultar_1 = new JMenuItem("Consultar");
        miConsultar_1.addActionListener(e -> {
			try {
				acaoBuscarAlunoParaNota();
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
        menuNotaFalta.add(miConsultar_1);
        JMenu menuAjuda = new JMenu("Ajuda");
        
                JMenuItem miSobre = new JMenuItem("Sobre");
                miSobre.addActionListener(e -> JOptionPane.showMessageDialog(this, "Sistema Acadêmico MVC Feito para a materia de POO"+" da "
                		+ "Fatec - Guarulhos, 2026"));
                
                
                menuAjuda.add(miSobre);
                menuBar.add(menuAjuda);
    }

    private JPanel criarPainelDadosPessoais() {
        JPanel painel = new JPanel();

        txtRgm = new JTextField();
        txtRgm.setBounds(317, 1, 312, 35);
        txtNome = new JTextField();
        txtNome.setBounds(317, 41, 312, 35);
        txtEmail = new JTextField();
        txtEmail.setBounds(317, 161, 312, 35);
        txtEndereco = new JTextField();
        txtEndereco.setBounds(317, 201, 312, 35);
        txtMunicipio = new JTextField();
        txtMunicipio.setBounds(317, 241, 312, 35);

        try {
            txtDataNasc = new JFormattedTextField(new MaskFormatter("##/##/####"));
            txtDataNasc.setBounds(317, 81, 312, 35);
            txtCpf = new JFormattedTextField(new MaskFormatter("###.###.###-##"));
            txtCpf.setBounds(317, 121, 312, 35);
            txtCelular = new JFormattedTextField(new MaskFormatter("(##)#####-####"));
            txtCelular.setBounds(317, 321, 312, 35);
        } catch (Exception e) { e.printStackTrace(); }

        cbUf = new JComboBox<>(new String[]{"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"});
        cbUf.setBounds(317, 281, 312, 35);
        painel.setLayout(null);

        JLabel label = new JLabel("RGM:");
        label.setBounds(0, 1, 312, 35);
        painel.add(label); painel.add(txtRgm);
        JLabel label_1 = new JLabel("Nome:");
        label_1.setBounds(0, 41, 312, 35);
        painel.add(label_1); painel.add(txtNome);
        JLabel label_2 = new JLabel("Data de Nascimento:");
        label_2.setBounds(0, 81, 312, 35);
        painel.add(label_2); painel.add(txtDataNasc);
        JLabel label_3 = new JLabel("CPF:");
        label_3.setBounds(0, 121, 312, 35);
        painel.add(label_3); painel.add(txtCpf);
        JLabel label_4 = new JLabel("Email:");
        label_4.setBounds(0, 161, 312, 35);
        painel.add(label_4); painel.add(txtEmail);
        JLabel label_5 = new JLabel("Endereço:");
        label_5.setBounds(0, 201, 312, 35);
        painel.add(label_5); painel.add(txtEndereco);
        JLabel label_6 = new JLabel("Município:");
        label_6.setBounds(0, 241, 312, 35);
        painel.add(label_6); painel.add(txtMunicipio);
        JLabel label_7 = new JLabel("UF:");
        label_7.setBounds(0, 281, 312, 35);
        painel.add(label_7); painel.add(cbUf);
        JLabel label_8 = new JLabel("Celular:");
        label_8.setBounds(0, 321, 312, 35);
        painel.add(label_8); painel.add(txtCelular);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(painel, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel criarPainelCurso() {
        JPanel painel = new JPanel();
        cbCurso = new JComboBox<>(new String[]{"Análise e Desenvolvimento de Sistemas", "Ciência da Computação", "Engenharia de Software"});
        cbCurso.setBounds(319, 50, 309, 43);
        cbCampus = new JComboBox<>(new String[]{"Tatuapé", "Anália Franco", "Liberdade"});
        cbCampus.setBounds(319, 141, 309, 35);

        rbMatutino = new JRadioButton("Matutino", true);
        rbMatutino.setBounds(45, 5, 67, 23);
        rbVespertino = new JRadioButton("Vespertino");
        rbVespertino.setBounds(117, 5, 77, 23);
        rbNoturno = new JRadioButton("Noturno");
        rbNoturno.setBounds(199, 5, 65, 23);
        bgPeriodo = new ButtonGroup();
        bgPeriodo.add(rbMatutino); bgPeriodo.add(rbVespertino); bgPeriodo.add(rbNoturno);

        JPanel painelPeriodo = new JPanel();
        painelPeriodo.setBounds(319, 220, 309, 55);
        painelPeriodo.setLayout(null);
        painelPeriodo.add(rbMatutino); painelPeriodo.add(rbVespertino); painelPeriodo.add(rbNoturno);
        painel.setLayout(null);

        JLabel label = new JLabel("Curso:");
        label.setFont(new Font("Tahoma", Font.PLAIN, 16));
        label.setBounds(64, 44, 150, 55);
        painel.add(label); painel.add(cbCurso);
        JLabel label_1 = new JLabel("Campus:");
        label_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
        label_1.setBounds(64, 139, 150, 43);
        painel.add(label_1); painel.add(cbCampus);
        JLabel label_2 = new JLabel("Período:");
        label_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
        label_2.setBounds(64, 221, 185, 55);
        painel.add(label_2);
 painel.add(painelPeriodo);
 
 JButton btnSalvar = new JButton("");
 btnSalvar.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\12131391831582779209-512.png"));
 btnSalvar.setBounds(40, 316, 100, 76);
 btnSalvar.addActionListener(e -> {
	try {
		acaoSalvar(e);
	} catch (Exception e2) {
		// TODO Auto-generated catch block
		e2.printStackTrace();
	}
});
 painel.add(btnSalvar);
 
 JButton btnAlterar = new JButton("");
 btnAlterar.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\2181153041586788040-512.png"));
 btnAlterar.setBounds(150, 316, 100, 76);
 btnAlterar.addActionListener(e -> {
	try {
		acaoAlterar(e);
	} catch (HeadlessException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	} catch (Exception e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
});
 painel.add(btnAlterar);
 
 JButton btnExcluir = new JButton("");
 btnExcluir.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\19969543341557740370-512.png"));
 btnExcluir.setBounds(260, 316, 100, 76);
 btnExcluir.addActionListener(this::acaoAlterarNota);
 painel.add(btnExcluir);
 
 JButton btnConsultar = new JButton("");
 btnConsultar.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\16633429591571183082-512.png"));
 btnConsultar.setBounds(370, 316, 100, 76);
 btnConsultar.addActionListener(e -> {
	try {
		acaoConsultar(e);
	} catch (Exception e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
});
 painel.add(btnConsultar);
 
 JButton btnSairCurso = new JButton("");
 btnSairCurso.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\1221160716379369477920-128 (1).png"));
 btnSairCurso.setBounds(480, 316, 100, 76);
 btnSairCurso.addActionListener(e -> System.exit(0));
 painel.add(btnSairCurso);
        return painel;
    }

    private JPanel criarPainelNotasFaltas() {
        JPanel painel = new JPanel();
        painel.setBounds(0, 0, 629, 408);
        txtRgmNotas = new JTextField();
        txtRgmNotas.setBounds(0, 0, 217, 32);
        lblNomeAlunoNotas = new JLabel("---");
        lblNomeAlunoNotas.setBounds(317, 45, 312, 34);
        lblCursoAlunoNotas = new JLabel("---");
        lblCursoAlunoNotas.setBounds(317, 90, 312, 34);
        
        // Instanciando os JComboBox com as opções predefinidas de disciplinas comuns a todos
        String[] disciplinas = {
            "Programação Orientada a Objetos", 
            "Estrutura de Dados", 
            "Engenharia de Software", 
            "Banco de Dados",
            "Admnistração",
            "Cálculo",
            "Economia"
        };
        cbDisciplina = new JComboBox<>(disciplinas);
        cbDisciplina.setBounds(317, 135, 312, 34);

        String[] semestres = {"2024-1","2024-2","2025-1","2025-2","2026-1", "2026-2", "2027-1", "2027-2"};
        
        cbSemestre = new JComboBox<>(semestres);
        cbSemestre.setBounds(317, 180, 312, 34);

        // Notas de 0.0 a 10.0 de meio em meio ponto
        String[] notas = {
            "0.0", "0.5", "1.0", "1.5", "2.0", "2.5", "3.0", "3.5", "4.0", "4.5", 
            "5.0", "5.5", "6.0", "6.5", "7.0", "7.5", "8.0", "8.5", "9.0", "9.5", "10.0"
        };
        cbNota = new JComboBox<>(notas);
        cbNota.setBounds(317, 225, 312, 34);
        
        txtFaltas = new JTextField();
        txtFaltas.setBounds(317, 274, 312, 29);

        JButton btnBuscar = new JButton("Buscar Aluno");
        btnBuscar.setBounds(217, 0, 95, 32);
        btnBuscar.addActionListener(e -> {
			try {
				acaoBuscarAlunoParaNota();
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
        painel.setLayout(null);

        JLabel label = new JLabel("RGM do Aluno:");
        label.setBounds(0, 0, 312, 34);
        painel.add(label);
        JPanel pBusca = new JPanel();
        pBusca.setBounds(317, 0, 312, 54);
        pBusca.setLayout(null);
        pBusca.add(txtRgmNotas); pBusca.add(btnBuscar);
        painel.add(pBusca);

        JLabel label_1 = new JLabel("Nome:");
        label_1.setBounds(0, 45, 312, 34);
        painel.add(label_1); painel.add(lblNomeAlunoNotas);
        JLabel label_2 = new JLabel("Curso:");
        label_2.setBounds(0, 90, 312, 34);
        painel.add(label_2); painel.add(lblCursoAlunoNotas);
        JLabel label_3 = new JLabel("Disciplina:");
        label_3.setBounds(0, 132, 312, 34);
        painel.add(label_3); painel.add(cbDisciplina);
        JLabel label_4 = new JLabel("Semestre:");
        label_4.setBounds(0, 177, 312, 34);
        painel.add(label_4); painel.add(cbSemestre);
        JLabel label_5 = new JLabel("Nota:");
        label_5.setBounds(0, 222, 312, 34);
        painel.add(label_5); painel.add(cbNota);
        
        JLabel label_6 = new JLabel("Faltas:");
        label_6.setBounds(0, 267, 312, 43);
        painel.add(label_6); painel.add(txtFaltas);

        JPanel wrapper = new JPanel();
        wrapper.setLayout(null);
        wrapper.add(painel);
        
                JButton btnSalvarNota = new JButton("");
                btnSalvarNota.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\12131391831582779209-512.png"));
                btnSalvarNota.setBounds(44, 332, 100, 76);
                btnSalvarNota.addActionListener(this::acaoSalvarNota);
                painel.add(btnSalvarNota);
                
                JButton btnAlterarNotafalta = new JButton("");
                btnAlterarNotafalta.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\2181153041586788040-512.png"));
                btnAlterarNotafalta.setBounds(154, 332, 100, 76);
                btnAlterarNotafalta.addActionListener(this::acaoAlterarNota);
                painel.add(btnAlterarNotafalta);
                
                JButton btnExcluirNotafalta = new JButton("");
                btnExcluirNotafalta.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\19969543341557740370-512.png"));
                btnExcluirNotafalta.setBounds(264, 332, 100, 76);
                btnExcluirNotafalta.addActionListener(e -> {
					try {
						acaoExcluirNota(e);
					} catch (HeadlessException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (Exception e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				});
                painel.add(btnExcluirNotafalta);
                
                JButton btnConsultarNotafalta = new JButton("");
                btnConsultarNotafalta.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\16633429591571183082-512.png"));
                btnConsultarNotafalta.setBounds(374, 332, 100, 76);
                btnConsultarNotafalta.addActionListener(e -> {
        			try {
        				acaoBuscarAlunoParaNota();
        			} catch (Exception e1) {
        				// TODO Auto-generated catch block
        				e1.printStackTrace();
        			}
        		});
                painel.add(btnConsultarNotafalta);
                
                JButton btnSair = new JButton("");
                btnSair.setIcon(new ImageIcon("C:\\Users\\9b2jo\\Downloads\\1221160716379369477920-128 (1).png"));
                btnSair.setBounds(484, 332, 100, 76);
                btnSair.addActionListener(e -> System.exit(0));
                painel.add(btnSair);
        return wrapper;
    }

    private JPanel criarPainelBoletim() {
        JPanel painel = new JPanel(new BorderLayout());
        JPanel painelSuperior = new JPanel(new FlowLayout());
        txtRgmBoletim = new JTextField(15);
        JButton btnGerar = new JButton("Gerar Boletim");

        painelSuperior.add(new JLabel("RGM:"));
        painelSuperior.add(txtRgmBoletim);
        painelSuperior.add(btnGerar);

        txtAreaBoletim = new JTextArea();
        txtAreaBoletim.setEditable(false);
        txtAreaBoletim.setFont(new Font("Monospaced", Font.PLAIN, 12));

        btnGerar.addActionListener(e -> {
			try {
				acaoGerarBoletim(e);
			} catch (Exception e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
		});

        painel.add(painelSuperior, BorderLayout.NORTH);
        painel.add(new JScrollPane(txtAreaBoletim), BorderLayout.CENTER);
        return painel;
    }

    // MÉTODOS DE VÍNCULO COM O CONTROLADOR
    // Para Aluno
    private void acaoSalvar(ActionEvent e) throws Exception {
        // Verificando se os campos são vazios
        if (txtRgm.getText().trim().isEmpty() || txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "RGM e Nome são campos obrigatórios.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String periodo = rbMatutino.isSelected() ? "Matutino" : rbVespertino.isSelected() ? "Vespertino" : "Noturno";
        
        Aluno aluno = new Aluno(
            txtRgm.getText().trim(), txtNome.getText().trim(), txtDataNasc.getText(), txtCpf.getText(),
            txtEmail.getText().trim(), txtEndereco.getText().trim(), txtMunicipio.getText().trim(),
            cbUf.getSelectedItem().toString(), txtCelular.getText(),
            cbCurso.getSelectedItem().toString(), cbCampus.getSelectedItem().toString(), periodo
        );

        try {
            // Tentando salvar chamando o Controller
            controller.salvarAluno(aluno);
            JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (IllegalArgumentException ex) {
            // Captura de validação de RGM duplicado enviada pelo DAO
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Duplicidade", JOptionPane.ERROR_MESSAGE);
            txtRgm.requestFocus(); // Joga o foco do teclado de volta para o campo RGM
            
        } catch (SQLException ex) {
            // Captura de outros erros genéricos
            JOptionPane.showMessageDialog(this, "Erro de banco de dados ao salvar: " + ex.getMessage(), "Erro Técnico", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void acaoConsultar(ActionEvent e) throws Exception {
        String rgm = txtRgm.getText().trim();
        if (rgm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Insira um RGM para consultar.");
            return;
        }
        try {
            Aluno aluno = controller.consultarAluno(rgm);
            if (aluno != null) {
                txtNome.setText(aluno.getNome());
                txtDataNasc.setText(aluno.getDataNascimento());
                txtCpf.setText(aluno.getCpf());
                txtEmail.setText(aluno.getEmail());
                txtEndereco.setText(aluno.getEndereco());
                txtMunicipio.setText(aluno.getMunicipio());
                cbUf.setSelectedItem(aluno.getUf());
                txtCelular.setText(aluno.getCelular());
                cbCurso.setSelectedItem(aluno.getCurso());
                cbCampus.setSelectedItem(aluno.getCampus());
                
                if ("Matutino".equals(aluno.getPeriodo())) rbMatutino.setSelected(true);
                else if ("Vespertino".equals(aluno.getPeriodo())) rbVespertino.setSelected(true);
                else rbNoturno.setSelected(true);

                JOptionPane.showMessageDialog(this, "Aluno localizado!");
            } else {
                JOptionPane.showMessageDialog(this, "Aluno não localizado.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro na busca: " + ex.getMessage());
        }
    }

    private void acaoAlterar(ActionEvent e) throws HeadlessException, Exception {
        String periodo = rbMatutino.isSelected() ? "Matutino" : rbVespertino.isSelected() ? "Vespertino" : "Noturno";
        Aluno aluno = new Aluno(
            txtRgm.getText(), txtNome.getText(), txtDataNasc.getText(), txtCpf.getText(),
            txtEmail.getText(), txtEndereco.getText(), txtMunicipio.getText(),
            cbUf.getSelectedItem().toString(), txtCelular.getText(),
            cbCurso.getSelectedItem().toString(), cbCampus.getSelectedItem().toString(), periodo
        );

        try {
            if (controller.alterarAluno(aluno)) {
                JOptionPane.showMessageDialog(this, "Dados atualizados com sucesso!");
            } else {
                JOptionPane.showMessageDialog(this, "RGM não encontrado para atualizar.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro na atualização: " + ex.getMessage());
        }
    }

    private void acaoExcluir(ActionEvent e) throws HeadlessException, Exception {
        String rgm = txtRgm.getText().trim();
        if (rgm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Insira o RGM do aluno que será excluído.");
            return;
        }
        int conf = JOptionPane.showConfirmDialog(this, "Deseja excluir o aluno? (Notas e faltas também sumirão!)", "Aviso", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        try {
            if (controller.excluirAluno(rgm)) {
                JOptionPane.showMessageDialog(this, "Aluno excluído.");
                // Limpar campos
                txtRgm.setText(""); txtNome.setText(""); txtDataNasc.setText(""); txtCpf.setText("");
                txtEmail.setText(""); txtEndereco.setText(""); txtMunicipio.setText(""); txtCelular.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "RGM inválido.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
        }
    }
    // Para Nota e Falta
    private void acaoBuscarAlunoParaNota() throws Exception {
        try {
            Aluno a = controller.consultarAluno(txtRgmNotas.getText().trim());
            if (a != null) {
                lblNomeAlunoNotas.setText(a.getNome());
                lblCursoAlunoNotas.setText(a.getCurso());
            } else {
                JOptionPane.showMessageDialog(this, "Aluno não existe.");
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    private void acaoSalvarNota(ActionEvent e) {
        if (txtRgmNotas.getText().trim().isEmpty() || txtFaltas.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "RGM e Faltas são campos obrigatórios.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Capturando os dados selecionados nos ComboBoxes
            String disciplinaSelecionada = cbDisciplina.getSelectedItem().toString();
            String semestreSelecionado = cbSemestre.getSelectedItem().toString();
            double notaSelecionada = Double.parseDouble(cbNota.getSelectedItem().toString());
            int totalFaltas = Integer.parseInt(txtFaltas.getText().trim());
            // Objeto modelo
            NotaFalta nf = new NotaFalta(
                txtRgmNotas.getText().trim(), 
                disciplinaSelecionada, 
                semestreSelecionado,
                notaSelecionada, 
                totalFaltas
            );
            
            // Envia para o controller
            controller.salvarNotaFalta(nf);
            JOptionPane.showMessageDialog(this, "Nota e Faltas registradas com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            //
            txtFaltas.setText(""); 
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Validação", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro nos dados informados: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void acaoAlterarNota(ActionEvent e) {
        try {
            // Criamos o objeto passando os valores da tela
            NotaFalta nf = new NotaFalta(
                txtRgmNotas.getText(), 
                cbDisciplina.getSelectedItem().toString(), 
                cbSemestre.getSelectedItem().toString(),
                Double.parseDouble(cbNota.getSelectedItem().toString().replace(",", ".")), 
                Integer.parseInt(txtFaltas.getText())
            );

            if (controller.alterarNotaFalta(nf)) {
                JOptionPane.showMessageDialog(this, "Nota/Falta atualizada com sucesso!");
            } else {
                JOptionPane.showMessageDialog(this, "Registro não localizado para alteração.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar nota: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void acaoExcluirNota(ActionEvent e) throws HeadlessException, Exception {
        String rgm = txtRgmNotas.getText().trim();
        String disciplina = cbDisciplina.getSelectedItem().toString();
        String semestre = cbSemestre.getSelectedItem().toString();

        if (rgm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o RGM do aluno.");
            return;
        }

        int conf = JOptionPane.showConfirmDialog(this, "Deseja apagar a nota de " + disciplina + "?", "Confirmação", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;

        try {
            // Executa a exclusão usando os campos que já estão visíveis na tela
            if (controller.excluirNotaFalta(rgm, disciplina, semestre)) {
                JOptionPane.showMessageDialog(this, "Nota/Falta excluída com sucesso!");
                txtFaltas.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Nenhum registro encontrado com esses dados.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
        }
    }
    private void acaoGerarBoletim(ActionEvent e) throws Exception {
        // Obtém e valida o RGM digitado no campo da aba Boletim
        String rgm = txtRgmBoletim.getText().trim();
        if (rgm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, insira um RGM válido.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Consulta os dados do Aluno e a sua respetiva lista de notas e faltas
            Aluno aluno = controller.consultarAluno(rgm);
            if (aluno == null) {
                JOptionPane.showMessageDialog(this, "Aluno não encontrado no sistema.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            List<NotaFalta> notas = controller.buscarNotasFaltas(rgm);

            // Define o nome dinâmico do ficheiro PDF
            String nomeArquivo = "Boletim_Academico_" + rgm + ".pdf";
            
            // Inicializa o fluxo de criação do documento iText
            Document documento = new Document();
            PdfWriter.getInstance(documento, new FileOutputStream(nomeArquivo));
            documento.open();

            // ESTILIZAÇÃO E CONFIGURAÇÃO DO LAYOUT DO PDF
            
            // Definição de Fontes
            com.itextpdf.text.Font fonteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            com.itextpdf.text.Font fonteSubtitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            com.itextpdf.text.Font fonteTexto = FontFactory.getFont(FontFactory.HELVETICA, 11);
            com.itextpdf.text.Font fonteNegritoTabela = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);

            // Cabeçalho Principal do Boletim
            Paragraph titulo = new Paragraph("SISTEMA ACADÉMICO - BOLETIM", fonteTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            documento.add(titulo);

            // Bloco de Informações Pessoais do Aluno
            documento.add(new Paragraph("RGM: " + aluno.getRgm() + "    |    Nome: " + aluno.getNome(), fonteTexto));
            documento.add(new Paragraph("Curso: " + aluno.getCurso(), fonteTexto));
            documento.add(new Paragraph("Campus: " + aluno.getCampus() + "    |    Período: " + aluno.getPeriodo(), fonteTexto));
            
            // Espaçador visual
            Paragraph espaco = new Paragraph(" ");
            espaco.setSpacingAfter(15);
            documento.add(espaco);

            // Construção da Tabela de Notas e Faltas (4 Colunas)
            PdfPTable tabela = new PdfPTable(4);
            tabela.setWidthPercentage(100); 
            tabela.setWidths(new float[]{4.5f, 2.0f, 1.7f, 1.8f}); 

            // Definição das células de Cabeçalho da Tabela
            String[] cabecalhos = {"Disciplina", "Semestre", "Nota Final", "Faltas"};
            for (String col : cabecalhos) {
                PdfPCell celulaHeader = new PdfPCell(new Phrase(col, fonteNegritoTabela));
                celulaHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
                celulaHeader.setBackgroundColor(com.itextpdf.text.BaseColor.LIGHT_GRAY); // Fundo cinza para destaque
                celulaHeader.setPadding(8);
                tabela.addCell(celulaHeader);
            }

            // População dos dados provenientes do Banco de Dados
            if (notas.isEmpty()) {
                PdfPCell celulaVazia = new PdfPCell(new Phrase("Nenhum registo de nota ou falta lançado para este aluno.", fonteTexto));
                celulaVazia.setColspan(4);
                celulaVazia.setHorizontalAlignment(Element.ALIGN_CENTER);
                celulaVazia.setPadding(12);
                tabela.addCell(celulaVazia);
            } else {
                for (NotaFalta nf : notas) {
                    // Alinhamento à esquerda para nomes de disciplinas
                    PdfPCell cDisc = new PdfPCell(new Phrase(nf.getDisciplina(), fonteTexto));
                    cDisc.setPadding(6);
                    tabela.addCell(cDisc);
                    
                    // Alinhamentos centralizados para dados numéricos/períodos
                    PdfPCell cSem = new PdfPCell(new Phrase(nf.getSemestre(), fonteTexto));
                    cSem.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cSem.setPadding(6);
                    tabela.addCell(cSem);
                    
                    PdfPCell cNota = new PdfPCell(new Phrase(String.format("%.1f", nf.getNota()), fonteTexto));
                    cNota.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cNota.setPadding(6);
                    tabela.addCell(cNota);
                    
                    PdfPCell cFaltas = new PdfPCell(new Phrase(String.valueOf(nf.getFaltas()), fonteTexto));
                    cFaltas.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cFaltas.setPadding(6);
                    tabela.addCell(cFaltas);
                }
            }

            // Adiciona a tabela estruturada ao documento e finaliza o ficheiro
            documento.add(tabela);
            documento.close();

            JOptionPane.showMessageDialog(this, "Boletim gerado com sucesso!\nSalvo como: " + nomeArquivo, "Sucesso", JOptionPane.INFORMATION_MESSAGE);

            // DISPARO AUTOMÁTICO: Tenta abrir o PDF imediatamente no leitor do utilizador
            try {
                File ficheiroPdf = new File(nomeArquivo);
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(ficheiroPdf);
                }
            } catch (IOException ex) {
                System.out.println("Ficheiro guardado, mas o sistema não suporta abertura automática: " + ex.getMessage());
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao consultar o Banco de Dados: " + ex.getMessage(), "Erro Técnico", JOptionPane.ERROR_MESSAGE);
        } catch (DocumentException | java.io.FileNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "Erro de E/S ao estruturar o arquivo PDF: " + ex.getMessage(), "Erro de Escrita", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SistemaAcademicoView().setVisible(true));
    }
}