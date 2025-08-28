package TestApp;

import Controller.Controller;
import Model.Deltager;
import Model.Hotel;
import Model.Ledsager;
import Model.Tilmelding;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;

public class Gui extends Application {

    private ComboBox<String> hotelComboBox = new ComboBox<>();  // Gøres til klassefelt

    @Override
    public void start(Stage primaryStage) {
        // Kald initStorage, så der er lidt data fra start
        Controller.initStorage();

        BorderPane root = new BorderPane();

        // Menu bar
        MenuBar menuBar = new MenuBar();
        Menu menu = new Menu("Funktioner");

        MenuItem opretKonference = new MenuItem("Opret Konference");
        MenuItem opretHotel = new MenuItem("Opret Hotel");
        MenuItem opretTilmelding = new MenuItem("Opret Tilmelding");

        menu.getItems().addAll(opretKonference, opretHotel, opretTilmelding);
        menuBar.getMenus().add(menu);

        root.setTop(menuBar);

        TabPane tabPane = new TabPane();

        Tab konferenceTab = new Tab("Opret Konference");
        konferenceTab.setContent(createKonferenceTab());
        konferenceTab.setClosable(false);

        Tab hotelTab = new Tab("Opret Hotel");
        hotelTab.setContent(createHotelTab());
        hotelTab.setClosable(false);

        Tab tilmeldingTab = new Tab("Opret Tilmelding");
        tilmeldingTab.setContent(createTilmeldingTab());
        tilmeldingTab.setClosable(false);

        tabPane.getTabs().addAll(konferenceTab, hotelTab, tilmeldingTab);
        root.setCenter(tabPane);

        Scene scene = new Scene(root, 800, 600);
        primaryStage.setTitle("Konference Tilmelding System");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Initial opdatering af hotelComboBox ved start
        opdaterHotelComboBox();
    }

    private VBox createKonferenceTab() {
        VBox vbox = new VBox(10);

        TextField navnField = new TextField();
        navnField.setPromptText("Konference Navn");

        DatePicker startDatePicker = new DatePicker();
        startDatePicker.setPromptText("Start Dato");

        DatePicker endDatePicker = new DatePicker();
        endDatePicker.setPromptText("Slut Dato");

        TextField prisField = new TextField();
        prisField.setPromptText("Dagspris");

        Button opretButton = new Button("Opret Konference");
        opretButton.setOnAction(e -> {
            try {
                String navn = navnField.getText();
                LocalDate startDato = startDatePicker.getValue();
                LocalDate slutDato = endDatePicker.getValue();
                double dagspris = Double.parseDouble(prisField.getText());

                Controller.opretKonference(navn, startDato, slutDato, dagspris);
                System.out.println("Konference oprettet: " + navn);
            } catch (Exception ex) {
                System.out.println("FEJL: " + ex.getMessage());
            }
        });

        vbox.getChildren().addAll(navnField, startDatePicker, endDatePicker, prisField, opretButton);
        return vbox;
    }

    private VBox createHotelTab() {
        VBox vbox = new VBox(10);

        TextField navnField = new TextField();
        navnField.setPromptText("Hotel Navn");

        TextField adresseField = new TextField();
        adresseField.setPromptText("Hotel Adresse");

        TextField enkeltPrisField = new TextField();
        enkeltPrisField.setPromptText("Enkeltværelse Pris");

        TextField dobbeltPrisField = new TextField();
        dobbeltPrisField.setPromptText("Dobbeltværelse Pris");

        Button opretButton = new Button("Opret Hotel");
        opretButton.setOnAction(e -> {
            try {
                String navn = navnField.getText();
                String adresse = adresseField.getText();
                double enkeltPris = Double.parseDouble(enkeltPrisField.getText());
                double dobbeltPris = Double.parseDouble(dobbeltPrisField.getText());

                Controller.opretHotel(navn, adresse, enkeltPris, dobbeltPris);
                System.out.println("Hotel oprettet: " + navn);

                opdaterHotelComboBox();  // Opdater ComboBox i tilmelding-tabben
            } catch (Exception ex) {
                System.out.println("FEJL: " + ex.getMessage());
            }
        });

        vbox.getChildren().addAll(navnField, adresseField, enkeltPrisField, dobbeltPrisField, opretButton);
        return vbox;
    }

    private VBox createTilmeldingTab() {
        VBox vbox = new VBox(10);
        vbox.setStyle("-fx-padding: 10");

        HBox navnOgForedrag = new HBox(10);
        TextField deltagerNavnField = new TextField();
        deltagerNavnField.setPromptText("Deltager Navn");
        CheckBox foredragsholderCheckBox = new CheckBox("Foredragsholder");
        navnOgForedrag.getChildren().addAll(deltagerNavnField, foredragsholderCheckBox);

        HBox adresse = new HBox();
        TextField adresseField = new TextField();
        adresseField.setPromptText("Adresse");
        adresse.getChildren().addAll(adresseField);

        HBox byTlf = new HBox(36);
        TextField byLand = new TextField();
        byLand.setPromptText("By/Land");
        TextField tlfNr = new TextField();
        tlfNr.setPromptText("Telefonnummer");
        byTlf.getChildren().addAll(byLand, tlfNr);

        CheckBox firmaCheckBox = new CheckBox("Tilknyttet firma");
        HBox firma1 = new HBox(36);
        TextField firmaNavnField = new TextField();
        firmaNavnField.setPromptText("Firmanavn");
        TextField firmaTlfField = new TextField();
        firmaTlfField.setPromptText("Firmatelefon");
        firma1.getChildren().addAll(firmaNavnField, firmaTlfField);

        firmaNavnField.setVisible(false);
        firmaTlfField.setVisible(false);

        firmaCheckBox.setOnAction(e -> {
            boolean visible = firmaCheckBox.isSelected();
            firmaNavnField.setVisible(visible);
            firmaTlfField.setVisible(visible);
        });

        HBox datoBox = new HBox(10);
        DatePicker ankomst = new DatePicker();
        ankomst.setPromptText("Ankomst");
        DatePicker afrejse = new DatePicker();
        afrejse.setPromptText("Afrejse");
        datoBox.getChildren().addAll(ankomst, afrejse);

        CheckBox ledsagerCheckBox = new CheckBox("Tilknyttet ledsager");
        HBox ledsager1 = new HBox();
        TextField ledsagerField = new TextField();
        ledsagerField.setPromptText("Ledsager Navn");
        ledsager1.getChildren().addAll(ledsagerField);

        ledsager1.setVisible(false);

        ledsagerCheckBox.setOnAction(actionEvent -> {
            ledsager1.setVisible(ledsagerCheckBox.isSelected());
        });

        // Brug klassefeltet hotelComboBox her
        hotelComboBox.setPromptText("Vælg Hotel");

        CheckBox wifiCheckBox = new CheckBox("WiFi (50 DKK)");

        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefRowCount(8);

        Button gemFilButton = new Button("Gem til tekstfil");
        gemFilButton.setOnAction(e -> {
            try {
                java.io.PrintWriter writer = new java.io.PrintWriter("tilmelding.txt", "UTF-8");
                writer.println(resultArea.getText());
                writer.close();
                resultArea.appendText("\nGemte tilmelding i 'tilmelding.txt'");
            } catch (Exception ex) {
                resultArea.setText("FEJL ved filskrivning: " + ex.getMessage());
            }
        });
        Button visAlleButton = new Button("Vis alle tilmeldinger");

        visAlleButton.setOnAction(e -> {
            var tilmeldinger = Controller.getAlleTilmeldinger();

            if (tilmeldinger.isEmpty()) {
                resultArea.setText("Der er ingen tilmeldinger endnu.");
                return;
            }

            StringBuilder sb = new StringBuilder();
            for (Tilmelding t : tilmeldinger) {
                String deltagerNavn = t.getDeltager() != null ? t.getDeltager().getNavn() : "Ukendt deltager";
                String hotelNavn = t.getHotel() != null ? t.getHotel().getNavn() : "Ingen hotel";
                double pris = 0;
                try {
                    pris = t.beregnTotalPris();
                } catch (Exception ex) {
                    pris = -1;  // signal om fejl i prisberegning
                }

                sb.append("Deltager: ").append(deltagerNavn).append("\n")
                        .append("Hotel: ").append(hotelNavn).append("\n")
                        .append("Pris: ").append(pris >= 0 ? pris + " DKK" : "Fejl i pris").append("\n\n");
            }
            resultArea.setText(sb.toString());
        });

        Button opretButton = new Button("Opret Tilmelding");
        opretButton.setOnAction(e -> {
            try {
                String navn = deltagerNavnField.getText();
                String adressen = adresseField.getText();
                String by = byLand.getText();
                String tlf = tlfNr.getText();
                LocalDate ankomstdato = ankomst.getValue();
                LocalDate afrejsedato = afrejse.getValue();
                boolean foredrag = foredragsholderCheckBox.isSelected();

                // Firma
                String firmaNavn = firmaNavnField.getText();
                String firmaTlf = firmaTlfField.getText();
                Model.Firma firma = null;
                if (firmaCheckBox.isSelected() && !firmaNavn.isEmpty() && !firmaTlf.isEmpty()) {
                    firma = Controller.opretFirma(firmaNavn, firmaTlf);
                }

                Deltager deltager = Controller.opretDeltager(navn, adressen, by, ankomstdato, afrejsedato, tlf, firma);

                // Ledsager
                Ledsager ledsager = null;
                if (ledsagerCheckBox.isSelected() && !ledsagerField.getText().isEmpty()) {
                    ledsager = Controller.opretLedsager(ledsagerField.getText());
                }

                // Hotel og tillæg
                String valgtHotelNavn = hotelComboBox.getValue();
                Hotel valgtHotel = Controller.getAlleHoteller().stream()
                        .filter(h -> h.getNavn().equals(valgtHotelNavn)).findFirst().orElse(null);

                boolean tillæg = wifiCheckBox.isSelected();

                // Konference
                Tilmelding tilmelding = Controller.opretTilmelding(
                        foredrag, deltager, ledsager, valgtHotel,
                        Controller.getAlleKonferencer().get(0), tillæg
                );

                // Hotel udvælgelse
                Hotel valgtHotel1 = null;
                String valgtHotelNavn1 = hotelComboBox.getValue();
                if (valgtHotelNavn != null) {
                    for (Hotel h : Controller.getAlleHoteller()) {
                        if (h.getNavn().equals(valgtHotelNavn)) {
                            valgtHotel1 = h;
                            break;
                        }
                    }
                }

                boolean wifiTillæg = wifiCheckBox.isSelected();

                Tilmelding tilmelding1 = Controller.opretTilmelding(foredrag, deltager, ledsager, valgtHotel,
                        Controller.getAlleKonferencer().get(0), wifiTillæg);

                String output = "Tilmelding oprettet:\nNavn: " + deltager.getNavn() +
                        "\nHotel: " + (valgtHotel != null ? valgtHotel.getNavn() : "Ingen") +
                        "\nLedsager: " + (ledsager != null ? ledsager.getNavn() : "Ingen") +
                        "\nTotal pris: " + tilmelding.beregnTotalPris() + " DKK";

                resultArea.setText(output);

            } catch (Exception ex) {
                resultArea.setText("FEJL ved oprettelse: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        vbox.getChildren().addAll(navnOgForedrag, adresse, byTlf, firmaCheckBox, firma1,
                datoBox, ledsagerCheckBox, ledsager1, hotelComboBox, wifiCheckBox,
                opretButton, visAlleButton, gemFilButton, resultArea);

        return vbox;
    }

    // Metode til at opdatere hotelComboBox med aktuelle hoteller
    private void opdaterHotelComboBox() {
        hotelComboBox.getItems().clear();
        Controller.getAlleHoteller().forEach(hotel -> hotelComboBox.getItems().add(hotel.getNavn()));
    }

    public static void main(String[] args) {
        launch(args);
    }
}