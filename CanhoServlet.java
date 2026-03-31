package com.example.demo.controller;
import com.example.demo.daoImpl.CanhoDAOImpl;
import com.example.demo.daoImpl.ToanhaDAOImpl;

import com.example.demo.model.Canho;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/canho")
public class CanhoServlet extends HttpServlet {

    private CanhoDAOImpl dao = new CanhoDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) action = "list";

        switch (action) {

            // a. Danh sách
            case "list":
                request.setAttribute("list", dao.getAll());
                request.setAttribute("listToa", new ToanhaDAOImpl().getAll());
                request.getRequestDispatcher("index.jsp").forward(request, response);

                break;

            // b. Chi tiết
            case "detail":
                String id = request.getParameter("id"); // sửa int -> String
                request.setAttribute("canho", dao.getById(id));
                request.getRequestDispatcher("detail.jsp").forward(request, response);
                break;

            // c. Theo tòa
            case "byToa":
                String maToa = request.getParameter("matoa"); // sửa int -> String
                request.setAttribute("list", dao.getByMaToa(maToa));
                request.getRequestDispatcher("index.jsp").forward(request, response);
                break;

            // d. Search
            case "search":
                String name = request.getParameter("name");
                request.setAttribute("list", dao.searchByName(name));
                request.getRequestDispatcher("index.jsp").forward(request, response);
                break;

            // e. Load form update
            case "edit":
                String editId = request.getParameter("id"); // sửa int -> String
                request.setAttribute("canho", dao.getById(editId));
                request.getRequestDispatcher("edit.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // e. Update
        String id = request.getParameter("id"); // sửa int -> String
        String ten = request.getParameter("ten");
        double gia = Double.parseDouble(request.getParameter("gia"));
        double dientich = Double.parseDouble(request.getParameter("dientich"));
        String hinh = request.getParameter("hinh");
        String maToa = request.getParameter("matoa"); // sửa int -> String

        Canho c = new Canho(id, ten, gia, dientich, hinh, maToa);
        dao.update(c);

        response.sendRedirect("canho?action=list");
    }
}