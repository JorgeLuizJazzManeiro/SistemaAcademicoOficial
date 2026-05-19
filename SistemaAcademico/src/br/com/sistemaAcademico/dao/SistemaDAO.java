package br.com.sistemaAcademico.dao;


import br.com.sistemaAcademico.model.Aluno;
import br.com.sistemaAcademico.model.NotaFalta;
import br.com.sistemaAcademico.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaDAO {

    // Classe Dao para funcionalidade de salvar aluno
    public void salvarAluno(Aluno aluno) throws Exception {
    	// verificação se rmg ja existe
    	String sqlCheck = "SELECT COUNT(*) FROM aluno WHERE rgm = ?";
        try (Connection conn = ConnectionFactory.getConnection(); 
             PreparedStatement stmtCheck = conn.prepareStatement(sqlCheck)) {
            
            stmtCheck.setString(1, aluno.getRgm());
            try (ResultSet rs = stmtCheck.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    // Dispara o erro (que será capturado pela View)
                    throw new IllegalArgumentException("O RGM " + aluno.getRgm() + " já está cadastrado no sistema!");
                }
            }
        }
    	// sql para acesso ao banco
        String sql = "INSERT INTO aluno VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        // Função/statement da ação desejada
        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, aluno.getRgm());
            ps.setString(2, aluno.getNome());
            ps.setString(3, aluno.getDataNascimento());
            ps.setString(4, aluno.getCpf());
            ps.setString(5, aluno.getEmail());
            ps.setString(6, aluno.getEndereco());
            ps.setString(7, aluno.getMunicipio());
            ps.setString(8, aluno.getUf());
            ps.setString(9, aluno.getCelular());
            ps.setString(10, aluno.getCurso());
            ps.setString(11, aluno.getCampus());
            ps.setString(12, aluno.getPeriodo());
            ps.executeUpdate();
        } catch (Exception e) {
			e.printStackTrace();
		}
    }

    // Consultar Aluno por RGM
    public Aluno consultarAluno(String rgm) throws Exception {
    	// sql para acesso ao banco
        String sql = "SELECT * FROM aluno WHERE rgm = ?";
        // 	Função/statement da ação desejada
        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rgm);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Aluno(
                        rs.getString("rgm"), rs.getString("nome"), rs.getString("data_nascimento"),
                        rs.getString("cpf"), rs.getString("email"), rs.getString("endereco"),
                        rs.getString("municipio"), rs.getString("uf"), rs.getString("celular"),
                        rs.getString("curso"), rs.getString("campus"), rs.getString("periodo")
                    );
                }
            }
        }
        return null;
    }

    // Alterar aluno
    public boolean alterarAluno(Aluno aluno) throws Exception {
    	// sql para acesso ao banco
        String sql = "UPDATE aluno SET nome=?, data_nascimento=?, cpf=?, email=?, endereco=?, municipio=?, uf=?, celular=?, curso=?, campus=?, periodo=? WHERE rgm=?";
        // Função/statement da ação desejada
        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getDataNascimento());
            ps.setString(3, aluno.getCpf());
            ps.setString(4, aluno.getEmail());
            ps.setString(5, aluno.getEndereco());
            ps.setString(6, aluno.getMunicipio());
            ps.setString(7, aluno.getUf());
            ps.setString(8, aluno.getCelular());
            ps.setString(9, aluno.getCurso());
            ps.setString(10, aluno.getCampus());
            ps.setString(11, aluno.getPeriodo());
            ps.setString(12, aluno.getRgm());
            return ps.executeUpdate() > 0;
        }
    }

    // Excluir aluno (o banco remove as notas em cascata)
    public boolean excluirAluno(String rgm) throws Exception {
    	// sql para acesso ao banco
        String sql = "DELETE FROM aluno WHERE rgm = ?";
        String sqlNotas = "DELETE FROM notas_faltas WHERE aluno_rgm = ?";
        Connection conn = null;
        // Função/statement da ação desejada
        try {
        	conn = ConnectionFactory.getConnection();
        	conn.setAutoCommit(false);
        		try (PreparedStatement ps = conn.prepareStatement(sql)) {
        			ps.setString(1, rgm);
        			ps.executeUpdate();
        		}
        		int rowsNota = 0;
        		try (PreparedStatement psNota = conn.prepareStatement(sqlNotas)){
        			psNota.setString(1, sqlNotas);
        			rowsNota = psNota.executeUpdate();
        		}
        		conn.commit();
        		return rowsNota>0;
        }finally {
            if (conn != null) {
                conn.close();
            }
        }
    }

    // Salvar Notas e faltas
    public void salvarNotaFalta(NotaFalta nf) throws Exception {
    	// sql para acesso ao banco
        String sql = "INSERT INTO notas_faltas (aluno_rgm, disciplina, semestre, nota, faltas) VALUES (?, ?, ?, ?, ?)";
        // Função/statement da ação desejada
        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nf.getAlunoRgm());
            ps.setString(2, nf.getDisciplina());
            ps.setString(3, nf.getSemestre());
            ps.setDouble(4, nf.getNota());
            ps.setInt(5, nf.getFaltas());
            ps.executeUpdate();
        }
    }
    //Alterar Notas e faltas
    public boolean alterarNotaFalta(NotaFalta nf) throws Exception {
        String sql = "UPDATE notas_faltas SET nota = ?, faltas = ? " +
                     "WHERE aluno_rgm = ? AND disciplina = ? AND semestre = ?";
        try (Connection conn = ConnectionFactory.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setDouble(1, nf.getNota());
            ps.setInt(2, nf.getFaltas());
            ps.setString(3, nf.getAlunoRgm());
            ps.setString(4, nf.getDisciplina());
            ps.setString(5, nf.getSemestre());
            
            return ps.executeUpdate() > 0;
        }
    }
    // Buscar todas as notas e faltas de um aluno por rgm
    public List<NotaFalta> buscarNotasFaltas(String rgm) throws SQLException, Exception {
        List<NotaFalta> lista = new ArrayList<>();
        // sql para acesso ao banco
        String sql = "SELECT * FROM notas_faltas WHERE aluno_rgm = ?";
        // Função/statement da ação desejada
        try (Connection conn = ConnectionFactory.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rgm);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    NotaFalta nf = new NotaFalta(
                        rs.getString("aluno_rgm"), rs.getString("disciplina"),
                        rs.getString("semestre"), rs.getDouble("nota"), rs.getInt("faltas")
                    );
                    lista.add(nf);
                }
            }
        }
        return lista;
    }
    // excluir notas e faltas 
    public boolean excluirNotaFalta(String rgm, String disciplina, String semestre) throws Exception {
        String sql = "DELETE FROM notas_faltas WHERE aluno_rgm = ? AND disciplina = ? AND semestre = ?";
        try (Connection conn = ConnectionFactory.getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, rgm);
            stmt.setString(2, disciplina);
            stmt.setString(3, semestre);
            
            return stmt.executeUpdate() > 0;
        }
    }
}