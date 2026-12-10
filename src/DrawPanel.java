import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.List;

// This panel represents the animated part of the view with the car images.


public class DrawPanel extends JPanel {
    BufferedImage volvoImage;
    Point volvoPoint = null;
    BufferedImage saabImage;
    Point saabPoint = null;

    private static class DrawnCar {
        final BufferedImage image;
        final int x;
        final int y;

        DrawnCar(BufferedImage image, int x, int y) {
            this.image = image;
            this.x = x;
            this.y =y;
        }
    }
    private final List<DrawnCar> drawnCars = new ArrayList<>();

    public void syncCars(List<Car> cars) {
        drawnCars.clear();

        if (cars != null) {
            for (Car car : cars) {
                int x = (int) Math.round(car.getPosition().getX());
                int y = (int) Math.round(car.getPosition().getY());
                if ("Volvo240".equals(car.getModelName())) {
                    drawnCars.add(new DrawnCar(volvoImage, x, y));
                } else if ("Saab95".equals(car.getModelName())) {
                    drawnCars.add(new DrawnCar(saabImage, x, y));
            }
        }
    }
            revalidate();
            repaint();
        }





    // Initializes the panel and reads the images
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        // Print an error message in case file is not found with a try/catch block
        try {
            volvoImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg"));
            saabImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Saab95.jpg"));
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    @Override
    protected void paintComponent(Graphics g) {
                super.paintComponent(g);
               for (DrawnCar dc : drawnCars) {
                   g.drawImage(dc.image, dc.x, dc.y, null);
               }
            }
}
