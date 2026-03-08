package com.ilyass.servlets;

import com.ilyass.dao.NoteDAO;
import com.ilyass.model.Note;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ListeMatieresServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        int etudiantId = Integer.parseInt(req.getParameter("etudiantId"));
        NoteDAO noteDAO = new NoteDAO();
        List<Note> notes = noteDAO.getNotesByEtudiantId(etudiantId);

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h2>Matières et notes de l'étudiant : " + etudiantId + "</h2>");

        out.println("<table border='1'>");
        out.println("<tr><th>Code</th><th>Note</th><th>Mention</th></tr>");

        for (Note n : notes) {
            out.println("<tr>");
            out.println("<td>" + n.getCodeMatiere() + "</td>");
            out.println("<td>" + n.getNote() + "</td>");
            out.println("<td>" + n.getMention() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='etudiants'>Retour à la liste des étudiants</a>");

        out.println("</body></html>");
    }
}
