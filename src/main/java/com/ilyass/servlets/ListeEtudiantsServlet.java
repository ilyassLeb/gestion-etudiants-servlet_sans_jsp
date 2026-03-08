package com.ilyass.servlets;

import com.ilyass.dao.EtudiantDAO;
import com.ilyass.model.Etudiant;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ListeEtudiantsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        EtudiantDAO dao = new EtudiantDAO();
        List<Etudiant> etudiants = dao.getAll();

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><head><title>Liste des étudiants</title></head><body>");
        out.println("<h1>Liste des étudiants</h1>");

        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Nom</th><th>Prénom</th><th>Actions</th></tr>");

        for (Etudiant e : etudiants) { 
            out.println("<tr>");
            out.println("<td>" + e.getId() + "</td>");
            out.println("<td>" + e.getNom() + "</td>");
            out.println("<td>" + e.getPrenom() + "</td>");
            out.println("<td>");
            out.println("<form action='ListeMatieresServlet' method='get'>");
            out.println("<input type='hidden' name='etudiantId' value='" + e.getId() + "'/>");
            out.println("<input type='submit' value='Voir matières'/>");
            out.println("</form>");
            out.println("</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("</body></html>");
    }
}
