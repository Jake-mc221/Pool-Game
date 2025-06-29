package PoolGame.strategy;

import PoolGame.prototype.Prototype;

public class BlackStrategy extends PocketStrategy {
    /** Creates a new black strategy. */
    public BlackStrategy() {
        this.lives = 3;
    }

    public BlackStrategy(int n) {
        this.lives = n;
    }

    public void reset() {
        this.lives = 3;
    }
    

    @Override
    public PocketStrategy clone() {
        return new BlackStrategy(this.lives);
    }
}
