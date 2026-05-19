package br.com.sistemaAcademico.model;

public class NotaFalta {
    private int id;
    private String alunoRgm;
    private String disciplina;
    private String semestre;
    private double nota;
    private int faltas;

    public NotaFalta() {}

    public NotaFalta(String rgm, String disciplina, String semestre, double nota, int faltas) {
        this.alunoRgm = rgm;
        this.disciplina = disciplina;
        this.semestre = semestre;
        this.nota = nota;
        this.faltas = faltas;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAlunoRgm() { return alunoRgm; }
    public void setAlunoRgm(String rgm) { this.alunoRgm = rgm; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    public int getFaltas() { return faltas; }
    public void setFaltas(int faltas) { this.faltas = faltas; }
}
