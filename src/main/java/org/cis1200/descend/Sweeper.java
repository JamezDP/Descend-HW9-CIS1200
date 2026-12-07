package org.cis1200.descend;

import java.awt.*;

public class Sweeper extends Enemy {

    private final int speed;
    private final Color color;

    public static final Color SWEEPER_SWIFT = new Color(80, 0, 100);
    public static final Color SWEEPER_STEADY = new Color(50, 0, 100);

    public Sweeper(int courtWidth, int courtHeight, int px, int py, EnemyType type) {
        super(0, 0, px, py, courtWidth, courtHeight, type.getHP(), type.getAttack());
        speed = type.getSpeed();
        color = type.getColor();
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(this.getPx(), this.getPy(), this.getWidth(), this.getHeight());
    }

    @Override
    public void update(DescendModel model) {


    }

}
