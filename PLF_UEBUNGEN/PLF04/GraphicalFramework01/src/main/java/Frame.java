import javax.swing.*;

public class Frame extends JFrame {

    private int width = 400;
    private int height = 400;
    private String title = "First Framework";
    private PaintArea paintArea;

    public Frame(PaintArea paintArea) {

        this.paintArea = paintArea;

        setTitle(title);
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(paintArea);

        Timer timer = new Timer(
                20, (e) -> paintArea.repaint()
        );
        timer.start();

    }

}
