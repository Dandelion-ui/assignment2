import java.util.ArrayList;
import java.util.List;
import java.awt.Color;

public class CarModel {
    public List<Car> cars;
    private List<ModelObserver> observers = new ArrayList<>();
    int gasAmount = 50;

    public void addObserver(ModelObserver observer) {
        observers.add(observer);
    }
    public void removeObserver(ModelObserver observer) {
        observers.remove(observer);
    }
    public void notifyObservers() {
        for (ModelObserver observer : observers) {
            observer.onModelUpdated();
        }
    }

    public void update() {
        for (Car car : cars) {
            car.move();
            int x = (int) Math.round(car.getPosition().getX());
            int y = (int) Math.round(car.getPosition().getY());
            if ((x > 800 - 100 || x < 0) || (y > 800 - 240 - 60 || y < 0)) {
                car.uTurn();
                car.stopEngine();
                car.startEngine();
            }
        }
        notifyObservers();
        }

    public CarModel() {
        this.cars = new ArrayList<>();
    }

    void gas(int amount) {

        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }

    void brake(int amount) {

        double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }

    void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    void startEngine() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    void stopEngine() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    void turboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab) {
                saab.setTurboOn();
            }
        }
    }

    void turboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab) {
                saab.setTurboOff();
            }
        }
    }

    void removeCar() {
        if (cars != null && !cars.isEmpty()) {
            cars.remove(0);
            notifyObservers();
    }
    }
    void addCar(String carType) {
        if (cars == null || cars.size() > 4) {
            return;
        }
        Car newCar;
        int offset = cars.size() * 40;
        if ("volvo".equalsIgnoreCase(carType)) {
            newCar = CarFactory.createCar("volvo", 4, 150.0, Color.yellow, "Volvo240").setPosition(300 + offset, 100);
        } else if ("saab".equalsIgnoreCase(carType)) {
            newCar = CarFactory.createCar("saab", 4, 150.0, Color.blue, "Saab95").setPosition(0, offset);
            } else {
            return;
        }
        cars.add(newCar);
        notifyObservers();
    }
}