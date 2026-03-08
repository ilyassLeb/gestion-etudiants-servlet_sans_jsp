package com.ilyass.dao;

import com.ilyass.model.Note;
import com.ilyass.model.Matiere;
import com.ilyass.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoteDAO {

    public List<Note> getNotesByEtudiantId(int etudiantId) {

        List<Note> notes = new ArrayList<>();

        String sql = "SELECT m.code, m.designation, m.volume_horaire, "
                   + "n.id, n.note, n.mention "
                   + "FROM note n "
                   + "JOIN matiere m ON n.code_matiere = m.code "
                   + "WHERE n.id_etudiant = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, etudiantId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Note note = new Note(
                    rs.getInt("id"),
                    etudiantId,
                    rs.getString("code"),
                    rs.getDouble("note"),
                    rs.getString("mention")
                );

                notes.add(note);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return notes;
    }
}
