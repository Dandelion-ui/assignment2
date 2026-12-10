import java.awt.*;

void main() {
    CarModel model = new CarModel();
    CarView view = new CarView();
    CarController cc = new CarController(model, view);

    model.addObserver(view);


    model.cars.add(CarFactory.createCar("volvo", 4, (double)150.0F, Color.yellow, "Volvo240").setPosition(300, 100));
    model.cars.add(CarFactory.createCar("saab", 4, (double)150.0F, Color.blue, "Saab95").setPosition(0, 0));


    // Start a new view and send a reference to the controller
    view.startView("CarSim 1.0", model);
    cc.startTimer();
}