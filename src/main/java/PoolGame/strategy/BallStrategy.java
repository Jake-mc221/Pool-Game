package PoolGame.strategy;

import PoolGame.prototype.Prototype;

public class BallStrategy extends PocketStrategy {
    /**
     * Creates a new ball strategy.
     */
    public BallStrategy() {
        this.lives = 1;
    }

    public BallStrategy(int n) {
        this.lives = n;
    }

    public void reset() {this.lives = 1;}


    @Override
    public PocketStrategy clone() {
        return new BallStrategy(this.lives);
    }
}
