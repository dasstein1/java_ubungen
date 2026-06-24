import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        MyGraphics game = new Game();
        PaintArea paintArea = new PaintArea(game);

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Frame(paintArea).setVisible(true);
            }
        });
    }
}
