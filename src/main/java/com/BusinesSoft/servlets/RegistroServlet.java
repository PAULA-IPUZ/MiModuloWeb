package com.BusinesSoft.servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String nombre = req.getParameter("nombre");
        String email = req.getParameter("email");

        req.setAttribute("mensajePost", "Usuario registrado: " + nombre + " (" + email + ")");
        req.getRequestDispatcher("resultado.jsp").forward(req, resp);
    }
}
