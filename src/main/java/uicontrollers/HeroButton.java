package uicontrollers;

import javafx.scene.control.Button;
/**
 * Rappresents a button dedicated to an hero during the hero picking stage.
 */
public final class HeroButton extends Button {

    private int btnIndex;
    /**
     * Getter of the button index.
     * @return the index of the button
     */
    public int getIndex() {
        return this.btnIndex;
    }
    /**
     * Setter of the button index.
     * @param newIndex
     *          new index of the button
     */
    public void setIndex(final int newIndex) {
        this.btnIndex = newIndex;
    }
 
}
