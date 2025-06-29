package PoolGame.config;

import javafx.scene.control.Button;
import javafx.scene.paint.Paint;

/** Factory for building buttons with different names. */
public class DifficultyButtonFactory implements ButtonFactory {

    /**
     * Builds a button with the corresponding colour
     * as its label.
     *
     * @return button.
     */
    @Override
    public Button buildButton(Paint p) {
        if (p.equals(Paint.valueOf("RED"))) {
            return new Button("Remove Red");

        } else if (p.equals(Paint.valueOf("YELLOW"))) {
            return new Button("Remove Yellow");

        } else if (p.equals(Paint.valueOf("GREEN"))) {
            return new Button("Remove Green");

        } else if (p.equals(Paint.valueOf("BROWN"))) {
            return new Button("Remove Brown");

        } else if (p.equals(Paint.valueOf("BLUE"))) {
            return new Button("Remove Blue");

        } else if (p.equals(Paint.valueOf("PURPLE"))) {
            return new Button("Remove Purple");

        } else if (p.equals(Paint.valueOf("BLACK"))) {
            return new Button("Remove Black");

        } else if (p.equals(Paint.valueOf("ORANGE"))) {
            return new Button("Remove Orange");

        }
      return null;
    }
}
