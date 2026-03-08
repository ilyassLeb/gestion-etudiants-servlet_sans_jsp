package com.ilyass.dao;

import com.ilyass.model.Matiere;
import com.ilyass.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatiereDAO {

public List<Matiere> getMatieresByEtudiantId(int etudiantId) {
    List<Matiere> matieres = new ArrayList<>();
    String sql = "SELECT m.code, m.designation, m.volume_horaire, n.note " +
                 "FROM matiere m " +
                 "JOIN notes n ON m.id = n.matiere_id " +
                 "WHERE n.etudiant_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, etudiantId);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Matiere m = new Matiere(
                rs.getString("code"),
                rs.getString("designation"),
                rs.getInt("volume_horaire")
            );
            matieres.add(m);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return matieres;
}


}
