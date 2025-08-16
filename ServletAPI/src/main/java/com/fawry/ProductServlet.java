package com.fawry;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/product")
public class ProductServlet extends HttpServlet {
    private final ProductRepository productRepository = new ProductRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Optional<Long> id;
        try {
            id = Optional.of(Long.parseLong(req.getParameter("id")));
        } catch (NumberFormatException e) {
            id = Optional.empty();
        }

        resp.setContentType("application/json");
        var writer = resp.getWriter();
        Gson gson = new Gson();

        if (id.isPresent()) {
            writer.write(gson.toJson(productRepository.getById(id.get())));
        } else {
            writer.write(gson.toJson(productRepository.getAll()));
        }

        resp.setStatus(200);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        var writer = resp.getWriter();
        Gson gson = new Gson();

        try {
            Product product = gson.fromJson(req.getReader(), Product.class);
            productRepository.add(product);
            writer.write(gson.toJson(product));
            resp.setStatus(201);
        } catch (IllegalArgumentException e) {
            writer.write(gson.toJson(e.getMessage()));
            resp.setStatus(400);
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        var writer = resp.getWriter();
        Gson gson = new Gson();

        try {
            Product product = gson.fromJson(req.getReader(), Product.class);
            productRepository.update(product);
            writer.write(gson.toJson(product));
            resp.setStatus(200);
        } catch (IllegalArgumentException e) {
            writer.write(gson.toJson(e.getMessage()));
            resp.setStatus(400);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Optional<Long> id;
        try {
            id = Optional.of(Long.parseLong(req.getParameter("id")));
        } catch (NumberFormatException e) {
            id = Optional.empty();
        }

        resp.setContentType("application/json");
        var writer = resp.getWriter();
        Gson gson = new Gson();

        if (id.isPresent()) {
            try {
                productRepository.delete(id.get());
                writer.write(gson.toJson("Product with id = " + id.get() + " deleted successfully"));
                resp.setStatus(200);
            } catch (IllegalArgumentException e) {
                writer.write(gson.toJson(e.getMessage()));
                resp.setStatus(400);
            }
        } else {
            writer.write(gson.toJson("Product ID is required"));
            resp.setStatus(400);
        }
    }
}
