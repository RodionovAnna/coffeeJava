package ru.vsu.helloworld;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@WebServlet("/hello-vsu")
public class HelloWorldServlet extends HttpServlet {
    //здесь обычный оверрайд, это все вк добавляет ебанный айди
    @id86240433 (@Override)
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        resp.getOutputStream().write(String.format("Hello %s" , name).getBytes(StandardCharsets.UTF_8));
    }
}