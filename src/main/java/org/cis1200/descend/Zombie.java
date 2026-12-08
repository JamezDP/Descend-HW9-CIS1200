package org.cis1200.descend;

import java.awt.*;

public class Zombie extends Enemy {

    private final int speed;
    private final Color color;

    public static final Color ZOMBIE_FAST = new Color(200, 0, 0);
    public static final Color ZOMBIE_NORMAL = new Color(120, 0, 0);
    public static final Color ZOMBIE_SLOW = new Color(60, 0, 0);

    public Zombie(int courtWidth, int courtHeight, int px, int py, EnemyType type) {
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
        Player player = model.getPlayer();
        int dx = player.getPx() - this.getPx();
        int dy = player.getPy() - this.getPy();
        if (dx > speed) {
            this.setVx(speed);
        } else if (dx < -speed) {
            this.setVx(-speed);
        } else {
            this.setVx(0);
        }
        if (dy > speed) {
            this.setVy(speed);
        } else if (dy < -speed) {
            this.setVy(-speed);
        } else {
            this.setVy(0);
        }
        model.moveGameObj(this);
    }

}
