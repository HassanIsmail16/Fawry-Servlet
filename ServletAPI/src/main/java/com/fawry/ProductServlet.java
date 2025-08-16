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
}
