package org.cis1200.descend;

import java.awt.*;
import java.util.Random;

public class Sweeper extends Enemy {

    private final int speed;
    private final Color color;
    private final Random rand = new Random();


    public static final Color SWEEPER_SWIFT = new Color(80, 0, 100);
    public static final Color SWEEPER_STEADY = new Color(50, 0, 100);

    public Sweeper(int courtWidth, int courtHeight, int px, int py, EnemyType type) {
        super(0, 0, px, py, courtWidth, courtHeight, type.getHP(), type.getAttack());
        speed = type.getSpeed();
        color = type.getColor();
        if (rand.nextBoolean()){
            if (rand.nextBoolean()) {
                setVx(speed);
            }
            else {
                setVx(-speed);
            }
        }
        else {
            if (rand.nextBoolean()) {
                setVy(speed);
            }
            else {
                setVy(-speed);
            }
        }
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(this.getPx(), this.getPy(), this.getWidth(), this.getHeight());
    }

    @Override
    public void update(DescendModel model) {
        if (!model.moveGameObj(this)) {
            setVx(-getVx());
            setVy(-getVy());
        }
    }

}
