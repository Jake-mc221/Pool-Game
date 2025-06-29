package PoolGame.menento;

import PoolGame.objects.Ball;

import java.util.ArrayList;
/** stores a single sate to be used to restore. */
public class Memento {
    private String time;
    private int score;
    private ArrayList<Ball> balls;

    private int displayScore;

    public Memento(String time, int score, int displayScore, ArrayList<Ball> ballsC) {
        this.time = time;
        this.score = score;
        this.balls = ballsC;
        this.displayScore = displayScore;
    }

    public String getTime() {
        return this.time;
    }

    public int getScore() {
        return this.score;
    }

    public ArrayList<Ball> getBalls() {
        return this.balls;
    }

    public int getDisplayScore() {
        return this.displayScore;
    }

}
