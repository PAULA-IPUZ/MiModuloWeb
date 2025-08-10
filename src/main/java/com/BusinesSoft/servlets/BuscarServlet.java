package com.BusinesSoft.servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/BuscarServlet")
public class BuscarServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String usuario = req.getParameter("usuario");
        req.setAttribute("mensajeGet", "Resultado de búsqueda: " + usuario);
        req.getRequestDispatcher("resultado.jsp").forward(req, resp);
    }
}
