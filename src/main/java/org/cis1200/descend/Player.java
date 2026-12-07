package org.cis1200.descend;

import java.awt.*;

/**
 * A basic game object starting in the upper left corner of the game court. It
 * is displayed as a square of a specified color.
 */
public class Player extends GameObj {
    public static final int SIZE = 16;
    public static final int INIT_POS_X = 300;
    public static final int INIT_POS_Y = 300;
    public static final int INIT_VEL_X = 0;
    public static final int INIT_VEL_Y = 0;

    public static int maxHP = 100;
    public static int immunityFrames = 20;
    private int hp = maxHP;
    private int hurtCooldown = 0;
    public int attack = 10;

    public static final Color PLAYER_COLOR = new Color(28, 28, 30);

    /**
     * Note that, because we don't need to do anything special when constructing
     * a Square, we simply use the superclass constructor called with the
     * correct parameters.
     */
    public Player(int courtWidth, int courtHeight) {
        super(INIT_VEL_X, INIT_VEL_Y, INIT_POS_X, INIT_POS_Y, SIZE, SIZE, courtWidth, courtHeight);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(PLAYER_COLOR);
        g.fillRect(this.getPx(), this.getPy(), this.getWidth(), this.getHeight());
    }

    public void takeDamage(int damageTaken) {
        if (hurtCooldown == 0) {
            hp -= damageTaken;
            hurtCooldown = immunityFrames;
        }
    }

    public int getAttack() {
        return attack;
    }
    
    public boolean isDead() {
        return (hp <= 0);
    }

    public boolean isInvincible() {
        return (hurtCooldown > 0);
    }

    public void setHurtCooldown() {
        if (hurtCooldown > 0) {
            hurtCooldown--;
        }
    }

}