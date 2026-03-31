package com.example.demo.controller;

import com.example.demo.daoImpl.ToanhaDAOImpl;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/toanha")
public class ToanhaServlet extends HttpServlet {

    private ToanhaDAOImpl dao = new ToanhaDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("listToa", dao.getAll());
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}