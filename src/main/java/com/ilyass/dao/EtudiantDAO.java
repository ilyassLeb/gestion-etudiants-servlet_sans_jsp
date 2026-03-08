package com.ilyass.dao;

import com.ilyass.model.Etudiant;
import com.ilyass.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {

    public List<Etudiant> getAll() {
        List<Etudiant> etudiants = new ArrayList<>();

        String sql = "SELECT id, nom, prenom, adresse, telephone FROM etudiant";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
				Etudiant e = new Etudiant(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("adresse"),
                        rs.getString("telephone")
                );
                etudiants.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erreur DAO !");
        }

        return etudiants;
    }
}
