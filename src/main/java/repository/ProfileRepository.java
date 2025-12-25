package repository;

import entity.profile;
import exception.DBException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProfileRepository {
    private final String INSERT_BY_TEMPLATE = "insert into profile (login, password_hash, salt) values (?, ?, ?)";
    private final String GET_BY_TEMPLATE = "select id_profile, login, password_hash, salt from profile where login = ?";
    private static final String CHECK_LOGIN_EXIST_QUERY = "select id_profile from profile where login = ?";

    public profile getProfileByLogin(String login) {
        try (Connection connection = ConnectionFactory.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(GET_BY_TEMPLATE);
            statement.setString(1, login);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                profile profile = new profile();
                profile.setIdProfile(resultSet.getLong("id_profile"));
                profile.setLogin(resultSet.getString("login"));
                profile.setPasswordHash(resultSet.getString("password_hash"));
                profile.setSalt(resultSet.getString("salt"));
                return profile;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public boolean isLoginExist(String login) {
        try (Connection connection = ConnectionFactory.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(CHECK_LOGIN_EXIST_QUERY);
            preparedStatement.setString(1, login);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new DBException(e);
        }
    }

    public profile saveProfile(profile profile) throws DBException {
        try (Connection connection = ConnectionFactory.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(INSERT_BY_TEMPLATE);
            preparedStatement.setString(1, profile.getLogin());
            preparedStatement.setString(2, profile.getPasswordHash());
            preparedStatement.setString(3, profile.getSalt());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        profile.setIdProfile(generatedKeys.getLong(1));
                    }
                }
                return profile;
            } else {
                throw new DBException("Профиль не создан.");
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new DBException("Ошибка в работе с базой данных", e);
        }
    }
}
