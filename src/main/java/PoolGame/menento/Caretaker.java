package PoolGame.menento;

/** Looks after a single menento state object . */
public class Caretaker {

    private Memento m;

    public Memento getMenento() {return m;}

    /**
     * sets the current Memento
     * @return String
     */
    public void setMenento(Memento men) {this.m = men;}
}
