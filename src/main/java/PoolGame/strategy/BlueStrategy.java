package PoolGame.strategy;

import PoolGame.prototype.Prototype;

public class BlueStrategy extends PocketStrategy {
    /** Creates a new blue strategy. */
    public BlueStrategy() {
        this.lives = 2;
    }

    public BlueStrategy(int n) {
        this.lives = n;
    }

    public void reset() {
        this.lives = 2;
    }


    @Override
    public PocketStrategy clone() {
        return new BlueStrategy(this.lives);
    }
}
