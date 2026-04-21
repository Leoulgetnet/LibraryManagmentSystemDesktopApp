package sq;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class CustomPanel extends JPanel {

  // Declare a constant for the color
  public static final Color PANEL_COLOR = new Color(0x203A43);

  // Define a constructor that calls the superclass constructor and sets the background color
  public CustomPanel() {
    super();
    setBackground(PANEL_COLOR);
  }

  // Override the paintComponent method to draw the gradient
  @Override
  public void paintComponent(Graphics g) {
    // Call the superclass method
    super.paintComponent(g);

    // Cast the Graphics object to Graphics2D
    Graphics2D g2d = (Graphics2D) g;

    // Create a LinearGradientPaint object with the same gradient as the CSS code
    Point2D startPoint = new Point2D.Float(0, 0);
    Point2D endPoint = new Point2D.Float(getWidth(), 0);
    // Change the fractions and colors arrays according to the CSS code
    float[] fractions = {0f, 1f};
    
    
    
  //  Color[] colors = {new Color(0, 0, 0), new Color(67, 67, 67)};    //if you change this everything will change
    Color[] colors = {new Color(185,43, 39), new Color(21, 101, 192)};    //if you change this everything will change
    //first change the first color from hex to rgb and fill it on the first () then the second too  
    
    
    
    
    
    LinearGradientPaint gradient = new LinearGradientPaint(startPoint, endPoint, fractions, colors);

    // Set the paint of the Graphics2D object to the LinearGradientPaint object
    g2d.setPaint(gradient);

    // Fill the panel with the gradient
    g2d.fillRect(0, 0, getWidth(), getHeight());
  }

  // Add any other methods or fields that you need for your panel
  // For example, you can add a label to the panel
  public void addLabel(String text) {
    JLabel label = new JLabel(text);
    label.setForeground(Color.WHITE);
    add(label);
  }
}
