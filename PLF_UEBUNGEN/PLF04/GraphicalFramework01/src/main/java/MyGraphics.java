import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public abstract class MyGraphics {
    protected List<GenericGraphic> graphics = new ArrayList<>();

    public void addFigure(GenericGraphic figure) {
        graphics.add(figure);
    }

    public void update(int width, int height) {
        for (GenericGraphic figure : graphics) {
            figure.update(width, height);
        }
    }

    public void paint(Graphics2D g2d) {
        for (GenericGraphic figure : graphics) {
            figure.paint(g2d);
        }
    }

    abstract public void handleMouseClickEvent(MouseEvent event);
}
