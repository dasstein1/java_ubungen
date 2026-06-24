import java.awt.*;

public class Rectangle extends Moveable implements GenericGraphic{

    private int width;
    private int height;

    public Rectangle(int x, int y, int width, int height) {
        this.width = width;
        this.height = height;

        this.location =  new Vector(x, y);
        this.velocity = new Vector(1.0f,1.0f);
        this.acceleration = new Vector(0,0.05f);
    }


    @Override
    public void update(int width, int height) {
        velocity.add(this.acceleration);
        location.add(this.velocity);

        if (location.y + this.height > height) {
            this.velocity.y *= -1;
            this.location.y = height - this.height;
            this.velocity.y *= 0.8f;
        }

        if (location.x + this.width > width || location.x <= 0) {
            this.velocity.x *= -1;
        }
    }

    @Override
    public void paint(Graphics2D g2d) {
        g2d.drawRect((int)location.x, (int)location.y, width, height);
        g2d.drawString(String.format("%.2f", velocity.magnitude()), (int)location.x, (int)location.y);
    }
}
