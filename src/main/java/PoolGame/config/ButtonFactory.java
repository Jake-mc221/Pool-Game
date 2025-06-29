package PoolGame.config;

import javafx.scene.control.Button;
import javafx.scene.paint.Paint;

/** Interface for Button factories to build buttons . */
public interface ButtonFactory {
    /**
     * Builds a button.
     *
     * @return button.
     */
    public Button buildButton(Paint p);
}
