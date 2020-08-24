package uicontrollers;

import model.entities.AttackType;
import model.entities.Entities;
import model.entities.MovementType;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

import javax.imageio.ImageIO;

import javafx.application.Platform;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
//import model.CharacterModel;

public class CharacterEditorController implements Initializable {

    @FXML
    private Button btnMinusStrenght;
    @FXML
    private Button btnPlusStrenght;
    @FXML
    private Button btnMinusHP;
    @FXML
    private Button btnPlusHP;
    @FXML
    private Button btnMinusDefense;
    @FXML
    private Button btnPlusDefense;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnImport;
    @FXML
    private Button btnQuit;
    @FXML
    private Button btnLoad;
    @FXML
    private Text txtForza;
    @FXML
    private Text txtHP;
    @FXML
    private Text txtDefense;
    @FXML
    private TextField txtFPgName;
    @FXML
    private ToggleGroup classGroup;
    @FXML
    private ImageView pgImage;
    @FXML
    private RadioButton rbuttonMage;
    @FXML
    private RadioButton rbuttonArcher;
    @FXML
    private RadioButton rbuttonWarrior;
    @FXML
    private StackPane sPaneImg;
    @FXML
    private VBox vboxRight;
    @FXML
    private AnchorPane ap;
    @FXML
    private ComboBox<MovementType> cbMovType;
    @FXML
    private ComboBox<AttackType> cbAtkType;

    private CharacterEditorController cec;

    private static final int NUMSTAT = 3;
    private static final int MAXSTRENGHT = 20;
    private static final int MAXHP = 25;
    private static final int MAXDEFENSE = 17;

    private static final int MIN = 1;

    /**
     * Tutto ciò che definisce la classe Warrior/Guerriero.
     */
    private static final int WARR_STRENGHT = 25;
    private static final int WARR_DEFENSE = 20;
    private static final int WARR_HP = 25;
    private static final MovementType WARR_MOVTYPE = MovementType.FEET;
    private static final AttackType WARR_ATKTYPE = AttackType.SWORD;

    /**
     * Tutto ciò che definisce la classe Mage/Mago.
     */
    private static final int MAGE_STRENGHT = 12;
    private static final int MAGE_DEFENSE = 9;
    private static final int MAGE_HP = 15;
    private static final MovementType MAGE_MOVTYPE = MovementType.FLYING;
    private static final AttackType MAGE_ATKTYPE = AttackType.POLEARM;

    /**
     * Tutto ciò che definisce la classe Archer/arciere.
     */
    private static final int ARCH_STRENGHT = 17;
    private static final int ARCH_DEFENSE = 13;
    private static final int ARCH_HP = 17;
    private static final MovementType ARCH_MOVTYPE = MovementType.FEET;
    private static final AttackType ARCH_ATKTYPE = AttackType.BOW;

    private List<MovementType> movTypes = Entities.getAllMovementTypes();
    private List<AttackType> atkTypes = Entities.getAllAttackTypes();

    private String separator = System.getProperty("file.separator");

    // private Main main;

    /**
     * @param Array
     *            delle classi, modificare questo se si vogliono applicare delle
     *            modifiche/aggiungere qualcosa
     *//*
        * private final String[] Classes = {"Warrior", "Mage", "Alchemist"};
        * 
        * private final String WarriorDescription =
        * "Sei un guerriero. Tutto ci� che ti si para davanti dovr� vedersela con il tuo possente fisico e la tua lama affilata. Forte negli scontri ravvicinati. Debole a distanza"
        * ; private final String MageDescription =
        * "Sei un mago.E come ogni bravo mago, tenere i nemici a distanza facendoli esplodere con palle di fuoco, � la tua speciatlit�. Forte nella distanza. Debole nel corpo a corpo"
        * ; private final String AlchemistDescription =
        * "Sei un alchimista. Per te vivere vuol dire sperimentare, anche se si tratta delle vite altrui.Piuttosto versatile"
        * ; private final String ArcherDesc =
        * "Sei un arciere. Tutti i tuoi nemici devono stare a debita distanza e con una freccia nel ginocchio. Forte nella distanza. Debole nel corpo a corpo"
        * ;
        * 
        * private CharacterModel model; private ActionListener acTitlePane; private
        * Accordion accordionClass = new Accordion();
        * 
        * //@FXML protected void handleSubmitButtonAction(ActionEvent event) { //
        * actiontarget.setText("Sign in button pressed"); //}
        */

    public void initData(final CharacterEditorController cec) {
        // TODO Auto-generated method stub
        if (this.cec == null) {
            this.cec = cec;
        }
    }

    public final void initialize(final URL arg0, final ResourceBundle arg1) {
        /*
         * addClass("Warrior", WarriorDescription); addClass("Mage", MageDescription);
         * addClass("Archer", ArcherDesc); addClass("Alchemist", AlchemistDescription);
         * 
         * 
         * VBoxRight.getChildren().add(accordionClass);
         */

        cbMovType.getItems().addAll(movTypes);
        cbAtkType.getItems().addAll(atkTypes);

    }

    // private void addClass(final String classname, final String classdescription)
    // { // NOPMD
    /*
     * TextArea description_area = new TextArea(classdescription);
     * description_area.setWrapText(true); description_area.setEditable(false);
     * TitledPane pane = new TitledPane(classname , description_area);
     * pane.expandedProperty().addListener((obs, wasExpanded, isNowExpanded) -> {
     * }); accordionClass.getPanes().add(pane);
     */
    // }

    @FXML
    private void handleButtonAction(final ActionEvent event) {
        System.out.println("ButtonPushed received");
        if (event.getTarget() == btnMinusStrenght) {
            decreaseStat(txtForza);
        }
        if (event.getTarget() == btnPlusStrenght) {
            if (Integer.parseInt(txtForza.getText()) < MAXSTRENGHT) {
                txtForza.setText(Integer.toString(Integer.parseInt(txtForza.getText()) + 1));
            }
        }
        if (event.getTarget() == btnMinusHP) {
            decreaseStat(txtHP);
        }
        if (event.getTarget() == btnPlusHP) {
            if (Integer.parseInt(txtHP.getText()) < MAXHP) {
                txtHP.setText(Integer.toString(Integer.parseInt(txtHP.getText()) + 1));
            }
        }
        if (event.getTarget() == btnMinusDefense) {
            decreaseStat(txtDefense);
        }
        if (event.getTarget() == btnPlusDefense) {
            if (Integer.parseInt(txtDefense.getText()) < MAXDEFENSE) {
                txtDefense.setText(Integer.toString(Integer.parseInt(txtDefense.getText()) + 1));
            }
        }

        if (event.getTarget() == btnSave) {

            try {
                if (!txtFPgName.getText().equals("") || txtFPgName.getText().isEmpty() || pgImage.getImage() != null) {
                    File myObj = new File("src" 
                                            + separator + "main" 
                                                + separator + "resources" 
                                                    + separator + "heroes" 
                                                        + separator + txtFPgName.getText() + ".txt");
                    // String newFileName = "";
                    System.out.println("ho creato il file");

                    final FileWriter myWriter = new FileWriter(myObj);
                    System.out.println("Creato il filewriter");

                    ImageIO.write(SwingFXUtils.fromFXImage(pgImage.getImage(), null), "png", new File("." + separator + "src" + separator + "main" + separator + "resources" + separator + "heroes" + separator + txtFPgName.getText() + ".png"));

                    System.out.println("Immagine salvata correttamente");
                    // DA RIVEDERE PER RISOLVERE FATTO DELLA CLASSE
                    /*
                     * CharacterModel PgCreated = new
                     * CharacterModel(Integer.parseInt(TextForza.getText()),
                     * Integer.parseInt(TextHP.getText()), Integer.parseInt(TextMP.getText()),
                     * Integer.parseInt(TextRange.getText()),
                     * 
                     * myWriter.write(PgCreated.CharacterToString());
                     */

                    // Hero PgCreated = new Hero();

                    myWriter.write(this.getCharacterToString());

                    System.out.println("Save has been successfully executed");
                    System.out.println("Closing file...");
                    myWriter.close();
                    System.out.println("File closed");

                } else {
                    Alert alertName = new Alert(AlertType.WARNING);
                    alertName.setTitle("Information Dialog");
                    alertName.setHeaderText(null);
                    alertName.setContentText("OPS, sembra che al tuo eroe manchi il nome o l'immagine!");

                    alertName.showAndWait();
                }
            } catch (IOException e) {
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Information Dialog");
                alert.setHeaderText(null);
                alert.setContentText("OPS, qualcosa e' andato storto nel salvataggio del tuo eroe!");

                alert.showAndWait();
            }

        }

        if (event.getTarget() == btnQuit) {

            System.out.println("Quitting...");
            Platform.exit();
        }

        if (event.getTarget() == btnImport) {
            try {

                // Inizializzo il FileChooser
                FileChooser fileChooser = new FileChooser();
                fileChooser.setInitialDirectory(new File("." + separator + "src" + separator + "main" + separator + "resources"));
                fileChooser.getExtensionFilters().addAll(new ExtensionFilter("Text Files", "*.txt"));

                //int returnVal = fileChooser.showOpenDialog(null);
                File f = fileChooser.showOpenDialog(null);

                // se il file chooser ritorna un valore di approvazione posso lavorare al file
                if (f != null) {

                    BufferedReader br = new BufferedReader(new FileReader(f));
                    // String words = line.replaceAll("\\s", "");

                    // Inizializzo quello che sar� il mio array di stringhe, ma non potendo sapere
                    // la lunghezza
                    // utilizzer� uno stringBuffer per poter aggiungere e rimuovere elementi String
                    // quando pi� mi pare e piace
                    StringBuffer sb = new StringBuffer(); // constructs a string buffer with no characters
                    String line;

                    // Per ogni linea letta dal BufferedReader aggiungila nello string buffer
                    // Delimitando ogni linea dal new line.separator ovvero "%n" che aggiungo io
                    while ((line = br.readLine()) != null) {
                        sb.append(line); // appends line to string buffer
                        sb.append(System.getProperty("line.separator"));
                    }
                    br.close();

                    // A questo punto trasformiamo lo stringBuffer in un unica String : Oneline
                    String oneline = sb.toString();

                    // Facciamo lo split su "\\s+" ovvero ogni carattere di white space come
                    // delimitatore
                    // E creiamo l'array stat dove inseriremo le statistiche del nostro personaggio
                    String[] arrayString = oneline.split("\\s+");
                    String[] stat = new String[3];
                    int i = 0;

                    // Per ogni stringa all'interno dell'arrayString controlliamo se sia composta da
                    // numeri
                    // In caso affermativo lo inseriamo nell'array stat
                    for (String s : arrayString) {
                        if (s.matches(".*\\d.*")) {
                            stat[i] = s;
                            i++;
                        }
                    }

                    System.out.println(Arrays.toString(stat));
                    System.out.println(Arrays.toString(arrayString));

                    // Se il numero di statistiche combaciano con la lunghezza dell'array stat
                    // procediamo ad assegnare gli attributi
                    if (stat.length == NUMSTAT) {
                        txtFPgName.setText(arrayString[1]);
                        if (Integer.parseInt(stat[0]) < MAXSTRENGHT || Integer.parseInt(stat[0]) > MIN) {
                            txtForza.setText(stat[0]);
                        } else {

                            alarmLaunch("Forza");

                        }
                        if (Integer.parseInt(stat[1]) < MAXHP || Integer.parseInt(stat[1]) > MIN) {
                            txtHP.setText(stat[1]);
                        } else {

                            alarmLaunch("Salute");
                        }
                        if (Integer.parseInt(stat[2]) < MAXDEFENSE || Integer.parseInt(stat[2]) > MIN) {
                            txtDefense.setText(stat[2]);
                        } else {
                            alarmLaunch("Difesa");
                        }
                        /*
                        if (Integer.parseInt(stat[3]) < MAXRANGE || Integer.parseInt(stat[3]) > MIN) {
                            txtRange.setText(stat[3]);
                        } else {
                            alarmLaunch("Range");
                        }*/
                    }

                    //Vado ad assegnare il tipo di movimento
                    for (MovementType mt : movTypes) {
                        if ((arrayString[arrayString.length - 3]).equals(mt.toString())) {
                            cbMovType.setValue(mt);
                        }
                    }
                    //Vado ad assegnare il tipo di attacco
                    for (AttackType at : atkTypes) {
                        if ((arrayString[arrayString.length - 1]).equals(at.toString())) {
                            cbAtkType.setValue(at);
                        }
                    }
                    //N.B. Ovviamente si presuppone che il file dato in input non sia stato modificato e/o creato da zero
                    //     Nonostante alcuni controlli vengano comunque fatti per eventuali mal formattazioni del testo.
                    //     Questo metodo non è infallibile!


                    File directoryname = new File("." + separator + "src" + separator + "main" + separator + "resources" + separator + "heroes");
                    File[] list = directoryname.listFiles();
                    if (list != null) {
                        for (File fil : list) {
                            System.out.println("Searching on " + directoryname.toString());
                            if ((arrayString[1] + ".png").equalsIgnoreCase(fil.getName())) {
                                System.out.println("Image Founded correctly in: " + directoryname.toString());
                                Image imageFounded = new Image(fil.toURI().toString());
                                pgImage.setImage(imageFounded);
                                System.out.println(fil.getParentFile());
                            }
                        }
                    }
                }

            } catch (IOException E) {
                Alert alert = new Alert(AlertType.WARNING);
                alert.setTitle("WARNING");
                alert.setHeaderText(null);
                alert.setContentText("OPS, qualcosa e' andato storto nell'import del tuo eroe!");

                alert.showAndWait();
            }
        }

        if (event.getTarget() == btnLoad) {

            FileChooser fileChooser = new FileChooser();

            fileChooser.getExtensionFilters().addAll(new ExtensionFilter("Png files", "*.png"));

            File f = fileChooser.showOpenDialog(null);

            if (f != null) {

                Image imageLoaded = new Image(f.toURI().toString());

                pgImage.setImage(imageLoaded);

            } else {

                System.out.println("Nessun file selezionato dall'utente");
            }

        }
    }

    @FXML
    private void radioButtonListener(final ActionEvent e) {
        if (rbuttonWarrior.isSelected()) {
            this.setWarriorStat();
        }
        if (rbuttonMage.isSelected()) {
            this.setMageStat();
        }
        if (rbuttonArcher.isSelected()) {
            this.setArcherStat();
        }
    }

    private void setMageStat() {
        txtForza.setText(Integer.toString(MAGE_STRENGHT));
        txtHP.setText(Integer.toString(MAGE_HP));
        txtDefense.setText(Integer.toString(MAGE_DEFENSE));
        cbMovType.setValue(MAGE_MOVTYPE);
        cbAtkType.setValue(MAGE_ATKTYPE);
    }

    private void setArcherStat() {
        txtForza.setText(Integer.toString(ARCH_STRENGHT));
        txtHP.setText(Integer.toString(ARCH_HP));
        txtDefense.setText(Integer.toString(ARCH_DEFENSE));
        cbMovType.setValue(ARCH_MOVTYPE);
        cbAtkType.setValue(ARCH_ATKTYPE);
    }

    private void setWarriorStat() {
        txtForza.setText(Integer.toString(WARR_STRENGHT));
        txtHP.setText(Integer.toString(WARR_HP));
        txtDefense.setText(Integer.toString(WARR_DEFENSE));
        cbMovType.setValue(WARR_MOVTYPE);
        cbAtkType.setValue(WARR_ATKTYPE);
    }

    private void alarmLaunch(final String errorType) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("WARNING");
        alert.setHeaderText(null);
        alert.setContentText("OPS, sembrerebbe che i tuoi punti " + errorType + " siano un po sbilanciati");

        alert.showAndWait();
    }

    private void decreaseStat(final Text textstat) { // NOPMD
        if (MIN < Integer.parseInt(textstat.getText())) {
            textstat.setText(Integer.toString(Integer.parseInt(textstat.getText()) - 1));
        }
    }

    /*
     * private void increaseStat(final Text textstat) { // NOPMD if
     * (Integer.parseInt(textstat.getText()) < MAXRANGE) {
     * textstat.setText(Integer.toString(Integer.parseInt(textstat.getText()) + 1));
     * } }
     */
    private String getCharacterToString() {
        return ("Nome: " + txtFPgName.getText() + System.getProperty("line.separator")
                    + "Forza: " + txtForza.getText() + System.getProperty("line.separator")
                          + "Salute: " + txtHP.getText() + System.getProperty("line.separator")
                              + "Difesa: " + txtDefense.getText() + System.getProperty("line.separator")
                                      + "MovementType: " + cbMovType.getValue() + System.getProperty("line.separator")
                                             + "AttackType: " + cbAtkType.getValue());

    }

}
