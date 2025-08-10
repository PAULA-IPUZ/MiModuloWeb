package com.BusinesSoft.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/FormServlet")
public class FormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String nombre = req.getParameter("nombre");
        if (nombre == null || nombre.isEmpty()) nombre = "No proporcionado";
        req.setAttribute("mensajeGet", "Nombre (GET): " + nombre);
        req.getRequestDispatcher("/resultado.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String edad = req.getParameter("edad");
        if (edad == null || edad.isEmpty()) edad = "No proporcionada";
        req.setAttribute("mensajePost", "Edad (POST): " + edad);
        req.getRequestDispatcher("/resultado.jsp").forward(req, resp);
    }
}
