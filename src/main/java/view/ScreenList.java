package view;
/**.
 * 
 * Enumerator for the scenes
 * 
 */
public enum ScreenList {    
   /**.
    * The main menu scene
    */
    MAIN("layouts/main.fxml");
    
    
    
    

    
    private final String scene;
    
    private ScreenList(final String scene) {
        this.scene = scene;
    }
 
}
