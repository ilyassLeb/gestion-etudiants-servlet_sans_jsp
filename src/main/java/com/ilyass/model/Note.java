package com.ilyass.model;

public class Note {

    private int id;
    private int idEtudiant;
    private String codeMatiere;
    private double note;
    private String mention;

    
    public Note(int id, int idEtudiant, String codeMatiere, double note, String mention) {
        this.id = id;
        this.idEtudiant = idEtudiant;
        this.codeMatiere = codeMatiere;
        this.note = note;
        this.mention = mention;
    }

    public Note(int idEtudiant, String codeMatiere, double note, String mention) {
        this.idEtudiant = idEtudiant;
        this.codeMatiere = codeMatiere;
        this.note = note;
        this.mention = mention;
    }

    public int getId() { return id; }
    public int getIdEtudiant() { return idEtudiant; }
    public String getCodeMatiere() { return codeMatiere; }
    public double getNote() { return note; }
    public String getMention() { return mention; }

    // --- Setters ---
    public void setId(int id) { this.id = id; }
    public void setIdEtudiant(int idEtudiant) { this.idEtudiant = idEtudiant; }
    public void setCodeMatiere(String codeMatiere) { this.codeMatiere = codeMatiere; }
    public void setNote(double note) { this.note = note; }
    public void setMention(String mention) { this.mention = mention; }
}
