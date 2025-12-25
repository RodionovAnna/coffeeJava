package repository;

import entity.coffee;
import exception.DBException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CoffeeRepository {
    private final String INSERT_QUERY = "insert into coffee(typeCoffee, intensity, id_profile) values (?,?,?)";
    private final String GET_BY_TYPE_QUERY = "select * from coffee where id_profile=?";
    private final String GET_BY_TYPE_AND_INTENSITY_QUERY = "select * from coffee where id_profile=? and LOWER(typeCoffee) LIKE LOWER(?)";
    private final String UPDATE_QUERY = "update coffee set typeCoffee=?, intensity=? where id_profile=? and id=?";
    private final String DELETE_QUERY = "delete from coffee where id_profile=? and id=?";

    public boolean saveCoffee(coffee coffee, int currentUserId) throws DBException {
        try (Connection connection = ConnectionFactory.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(INSERT_QUERY);
            preparedStatement.setString(1, coffee.getTypeCoffee());
            preparedStatement.setInt(2, coffee.getIntensity());
            preparedStatement.setInt(3, currentUserId);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public List<coffee> getByTypeCoffee(int currentUserId) {
        List<coffee> coffeeList = new ArrayList<>();
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(GET_BY_TYPE_QUERY)) {
            preparedStatement.setInt(1, currentUserId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    coffee c = new coffee();
                    c.setId(resultSet.getLong("id"));
                    c.setTypeCoffee(resultSet.getString("typeCoffee"));
                    c.setIntensity(resultSet.getInt("intensity"));
                    c.setIdProfile(resultSet.getInt("id_profile"));
                    coffeeList.add(c);
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return coffeeList;
    }

    public List<coffee> getByTypeCoffeeAndIntensity(int currentUserId, String typeCoffee) {
        List<coffee> coffeeList = new ArrayList<>();
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(GET_BY_TYPE_AND_INTENSITY_QUERY)) {
            preparedStatement.setInt(1, currentUserId);
            preparedStatement.setString(2, "%" + typeCoffee + "%");
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    coffee coffee = new coffee();
                    coffee.setId(resultSet.getLong("id"));
                    coffee.setTypeCoffee(resultSet.getString("typeCoffee"));
                    coffee.setIntensity(resultSet.getInt("intensity"));
                    coffee.setIdProfile(resultSet.getInt("id_profile"));
                    coffeeList.add(coffee);
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new DBException(e);
        }
        return coffeeList;
    }

    public boolean updateCoffee(coffee coffee, int currentUserId) {
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_QUERY)) {
            preparedStatement.setString(1, coffee.getTypeCoffee());
            preparedStatement.setInt(2, coffee.getIntensity());
            preparedStatement.setInt(3, currentUserId);
            preparedStatement.setLong(4, coffee.getId());
            return preparedStatement.executeUpdate() == 1;
        } catch (SQLException | ClassNotFoundException e) {
            throw new DBException(e);
        }
    }

    public boolean deleteCoffee(long idCoffee, int currentUserId) {
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_QUERY)) {
            preparedStatement.setInt(1, currentUserId);
            preparedStatement.setLong(2, idCoffee);
            return preparedStatement.executeUpdate() == 1;
        } catch (SQLException | ClassNotFoundException e) {
            throw new DBException(e);
        }
    }
}