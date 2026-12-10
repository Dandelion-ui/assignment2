import com.sun.jdi.CharType;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());


    // The frame that represents this instance View of the MVC pattern
    private CarModel model;
    public CarView frame;

    public CarController(CarModel model, CarView frame) {
        this.model = model;
        this.frame = frame;
        attachListeners();
    }

    private void attachListeners() {
        frame.gasButton.addActionListener(e -> model.gas(model.gasAmount));
        frame.brakeButton.addActionListener(e -> model.brake(model.gasAmount));
        frame.leftButton.addActionListener(e -> model.turnLeft());
        frame.rightButton.addActionListener(e -> model.turnRight());
        frame.startButton.addActionListener(e -> model.startEngine());
        frame.stopButton.addActionListener(e -> model.stopEngine());
        frame.turboOnButton.addActionListener(e -> model.turboOn());
        frame.turboOffButton.addActionListener(e -> model.turboOff());
        frame.removeButton.addActionListener(e -> model.removeCar());
        frame.addButton.addActionListener(e -> model.addCar("volvo"));
        frame.gasSpinner.addChangeListener(e -> {model.gasAmount = (int) ((JSpinner)e.getSource()).getValue();
        });
    }


    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images.
     */
    private class TimerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.update();
        }
    }
}