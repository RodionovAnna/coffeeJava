package Servlet;

import entity.coffee;
import exception.DBException;
import exception.ServiceException;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import repository.CoffeeRepository;
import service.CoffeeService;

import java.io.IOException;
import java.util.List;

@WebServlet("/coffee")
public class CoffeeServlet extends HttpServlet {
    private CoffeeService coffeeService;

    @Override
    public void init(ServletConfig config) throws SecurityException, ServletException {
        super.init(config);
        try {
            CoffeeRepository coffeeRepository = new CoffeeRepository();
            this.coffeeService = new CoffeeService(coffeeRepository);
        } catch (DBException e) {
            throw new ServletException("Ошибка подключения к базе данных", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long userIdLong = (Long) request.getSession().getAttribute("userId");
        if (userIdLong == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        int userId = userIdLong.intValue();
        String search = request.getParameter("search");
        String intensity = request.getParameter("intensity");
        if (search != null && search.isBlank()) {
            search = null;
        }
        if (intensity != null && intensity.isBlank()) {
            intensity = null;
        }
        List<coffee> coffeeList;
        try {
            if (search == null && intensity == null) {
                coffeeList = coffeeService.getByTypeCoffee(userId);
            } else if (search != null) {
                coffeeList = coffeeService.getByTypeCoffeeAndIntensity(userId, search);
            } else {
                coffeeList = coffeeService.getByTypeCoffeeAndIntensity(userId, "");
            }
            request.setAttribute("coffeeList", coffeeList);
            request.getRequestDispatcher("/WEB-INF/users/coffee.jsp").forward(request, response);
        } catch (DBException e) {
            request.setAttribute("ошибка", "Произошла при загрузке информации о кофе.");
            request.getRequestDispatcher("/WEB-INF/users/coffee.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        Long userIdLong = (Long) request.getSession().getAttribute("userId");
        if (userIdLong == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        int userId = userIdLong.intValue();
        try {
            switch (action) {
                case "add": {
                    String typeCoffee = request.getParameter("coffee");
                    int intensity = Integer.parseInt(request.getParameter("intensity"));
                    coffee coffee = new coffee();
                    coffee.setTypeCoffee(typeCoffee);
                    coffee.setIntensity(intensity);
                    coffee.setIdProfile(userId);
                    coffeeService.saveCoffee(typeCoffee, intensity, userId);
                    break;
                }
                case "update": {
                    int id = Integer.parseInt(request.getParameter("id"));
                    String updatedTypeCoffee = request.getParameter("typeCoffee");
                    int updatedIntensity = Integer.parseInt(request.getParameter("intensity"));
                    coffeeService.updateCoffee(id, updatedTypeCoffee, updatedIntensity, userId);
                    break;
                }
                case "delete": {
                    int deleteId = Integer.parseInt(request.getParameter("id"));
                    coffeeService.deleteCoffee(deleteId, userId);
                    break;
                }
            }
            response.sendRedirect(request.getContextPath() + "/coffee");
        } catch (NumberFormatException e) {
            request.setAttribute("ошибка", "Неверный формат числа.");
            request.getRequestDispatcher("/WEB-INF/users/coffeeList.jsp").forward(request, response);
        } catch (DBException e) {
            request.setAttribute("ошибка", "Ошибка при работе с базой данных.");
            request.getRequestDispatcher("/WEB-INF/users/coffeeList.jsp").forward(request, response);
        }
    }
}
