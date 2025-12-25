package Servlet;

import entity.profile;
import exception.DBException;
import exception.ValidationException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import repository.ProfileRepository;
import service.PasswordService;
import service.ProfileService;

import java.io.IOException;

@WebServlet("/registration")
public class RegistrationServlet extends HttpServlet {
    private final ProfileService profileService = new ProfileService(new ProfileRepository(), new PasswordService());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher requestDispatcher = request.getRequestDispatcher("/WEB-INF/registration.jsp");
        requestDispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String login = request.getParameter("login");
        String password = request.getParameter("password");
        try {
            profile newProfile = profileService.createProfile(login, password);
            HttpSession session = request.getSession();
            session.setAttribute("login", newProfile.getLogin());
            session.setAttribute("userId", newProfile.getIdProfile());
            response.sendRedirect(request.getContextPath() + "/hello");
        } catch (ValidationException e) {
            request.setAttribute("Ошибка", "Пользователь с таким логином уже существует");
            request.getRequestDispatcher("/WEB-INF/registration.jsp").forward(request, response);
        } catch (Exception e) {
            throw new DBException(e);
        }
    }
}
