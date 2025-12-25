package service;

import entity.coffee;
import exception.ServiceException;
import repository.CoffeeRepository;

import java.util.List;

public class CoffeeService {
    private final CoffeeRepository coffeeRepository;

    public CoffeeService(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    public boolean saveCoffee(String type, int intensity, int currentUserId) {
        if (type == null || type.isBlank()) {
            throw new ServiceException("Тип кофе не может быть пустым.");
        }
        if (intensity <= 0) {
            throw new ServiceException("Интенсивность должна быть положительной.");
        }
        coffee coffee = new coffee();
        coffee.setTypeCoffee(type);
        coffee.setIntensity(intensity);
        return coffeeRepository.saveCoffee(coffee, currentUserId);
    }

    public List<coffee> getByTypeCoffee(int currentUserId) {
        return coffeeRepository.getByTypeCoffee(currentUserId);
    }

    public List<coffee> getByTypeCoffeeAndIntensity(int currentUserId, String type) {
        return coffeeRepository.getByTypeCoffeeAndIntensity(currentUserId, type);
    }

    public boolean updateCoffee(int id, String typeCoffee, int intensity, int currentUserId) throws ServiceException {
        if (typeCoffee == null || typeCoffee.isBlank()) {
            throw new ServiceException("Тип кофе не может быть пустым.");
        }
        if (intensity <= 0) {
            throw new ServiceException("Интенсивность должна быть положительной.");
        }
        coffee coffee = new coffee();
        coffee.setId((long) id);
        coffee.setTypeCoffee(typeCoffee);
        coffee.setIntensity(intensity);
        return coffeeRepository.updateCoffee(coffee, currentUserId);
    }

    public boolean deleteCoffee(int id, int idProfile) {
        return coffeeRepository.deleteCoffee(id, idProfile);
    }
}
