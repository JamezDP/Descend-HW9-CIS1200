package org.cis1200.descend;

import java.awt.*;

public abstract class Enemy extends GameObj {
    public static final int SIZE = 16;
    private int hp;
    private int atk;
    private boolean isDead;
    //INIT_VEL_X, INIT_VEL_Y, INIT_POS_X, INIT_POS_Y, SIZE, SIZE, courtWidth, courtHeight
    public Enemy(int INIT_VEL_X, int INIT_VEL_Y, int INIT_POS_X, int INIT_POS_Y, int courtWidth, int courtHeight){
       super(INIT_VEL_X, INIT_VEL_Y, INIT_POS_X, INIT_POS_Y, SIZE, SIZE, courtWidth, courtHeight);

    }

    public abstract void draw(Graphics g);

}
