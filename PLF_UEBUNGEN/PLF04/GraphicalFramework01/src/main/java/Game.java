import java.awt.event.MouseEvent;

public class Game extends MyGraphics {

    public Game() {}

    @Override
    public void handleMouseClickEvent(MouseEvent event) {
        graphics.add(new Rectangle(
                event.getX(),
                event.getY(),
                20, 20
        ));
    }
}
