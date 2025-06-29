package PoolGame.menento;

import PoolGame.objects.Ball;

import java.util.ArrayList;
/** Used to save states, recover states and get current state (with getters) */
public class Originator {
    private String time;
    private int score;
    private ArrayList<Ball> balls;

    private int displayScore;

    public Memento saveState() {

        return new Memento(time, score,displayScore , balls);
    }

    /**
     * Recovers a state
     * @param m
     */
    public void recoverState(Memento m) {
        this.score = m.getScore();
        this.time = m.getTime();
        this.balls = m.getBalls();
        this.displayScore = m.getDisplayScore();
    }

    /**
     * Stets the current state, the state then can be used to save
     * @param time
     * @param score
     * @param displayScore
     * @param ballsC
     */
    public void setState(String time, int score, int displayScore, ArrayList<Ball> ballsC) {
        ArrayList<Ball> ballss = new ArrayList<>();

        for (Ball b : ballsC) {
            ballss.add(b.clone());
        }

        this.time = time;
        this.score = score;
        this.balls = ballss;
        this.displayScore = displayScore;

    }

    /**
     * gets time object
     * @return String
     */
    public String getTime() {
        return this.time;
    }

    /**
     * gets score object
     * @return int
     */
    public int getScore() {
        return this.score;
    }

    /**
     * gets balls object
     * @return ArrayList<Ball>
     */
    public ArrayList<Ball> getBalls() {
        return this.balls;
    }

    /**
     * gets displayScore object
     * @return int
     */
    public int getDisplayScore() {

        return this.displayScore;
    }


}
