package org.example;

import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;
import java.io.File;

public class ImageController {

    private final Stage stage;

    private ImageView imageView;
    private WritableImage currentImage;

    private Button saveButton;
    private Button scaleButton;
    private Button rotateLeftButton;
    private Button rotateRightButton;
    private Button negativeButton;
    private Button thresholdButton;
    private Button contourButton;

    public ImageController(Stage stage) {
        this.stage = stage;
    }

    public Parent createView() {

        Label title = new Label("Edytor obrazów JPG");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label author = new Label("Autor: Filip Ząbczyk");

        Button loadButton = new Button("Wczytaj JPG");
        loadButton.setOnAction(e -> loadImage());

        saveButton = new Button("Zapisz obraz");
        saveButton.setDisable(true);
        saveButton.setOnAction(e -> saveImage());

        scaleButton = new Button("Skaluj");
        scaleButton.setDisable(true);
        scaleButton.setOnAction(e -> scaleImage());

        rotateLeftButton = new Button("Obróć w lewo");
        rotateLeftButton.setDisable(true);
        rotateLeftButton.setOnAction(e -> rotateLeft());

        rotateRightButton = new Button("Obróć w prawo");
        rotateRightButton.setDisable(true);
        rotateRightButton.setOnAction(e -> rotateRight());

        negativeButton = new Button("Negatyw");
        negativeButton.setDisable(true);
        negativeButton.setOnAction(e -> negative());

        thresholdButton = new Button("Progowanie");
        thresholdButton.setDisable(true);
        thresholdButton.setOnAction(e -> threshold());

        contourButton = new Button("Konturowanie");
        contourButton.setDisable(true);
        contourButton.setOnAction(e -> contour());

        HBox firstRow = new HBox(10, loadButton, saveButton);
        firstRow.setAlignment(Pos.CENTER);

        HBox secondRow = new HBox(
                10,
                scaleButton,
                rotateLeftButton,
                rotateRightButton,
                negativeButton,
                thresholdButton,
                contourButton
        );
        secondRow.setAlignment(Pos.CENTER);

        imageView = new ImageView();
        imageView.setFitWidth(850);
        imageView.setFitHeight(450);
        imageView.setPreserveRatio(true);

        VBox root = new VBox(
                15,
                title,
                firstRow,
                secondRow,
                imageView,
                author
        );

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        return root;
    }

    private void loadImage() {

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Wybierz obraz JPG");

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Pliki JPG",
                        "*.jpg",
                        "*.jpeg"
                )
        );

        File file = chooser.showOpenDialog(stage);

        if (file == null) {
            return;
        }

        if (!isJpgFile(file)) {
            showError("Niedozwolony format pliku. Wybierz JPG lub JPEG.");
            return;
        }

        try {
            Image image = new Image(file.toURI().toString());

            if (image.isError()) {
                showError("Nie udało się wczytać obrazu.");
                return;
            }

            currentImage = ImageOperations.copyImage(image);
            imageView.setImage(currentImage);

            enableButtons();

            showInfo("Obraz został wczytany.");

        } catch (Exception e) {
            showError("Nie udało się załadować obrazu.");
        }
    }
private void saveImage() {
    if (currentImage == null) {
        showError("Najpierw wczytaj obraz.");
        return;
    }

    TextInputDialog dialog = new TextInputDialog("obraz_zapisany");
dialog.setTitle("Zapis obrazu");
dialog.setHeaderText("Podaj nazwę pliku");
dialog.setContentText("Nazwa:");

dialog.showAndWait().ifPresent(fileName -> {

        fileName = fileName.trim();

        if (fileName.length() < 3 || fileName.length() > 100) {
            showError("Nazwa pliku musi mieć od 3 do 100 znaków.");
            return;
        }

        try {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Zapisz obraz");

            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Plik JPG", "*.jpg")
            );

            fileChooser.setInitialFileName(fileName + ".jpg");

            File outputFile = fileChooser.showSaveDialog(stage);

            if (outputFile == null) {
                return;
            }

            BufferedImage bufferedImage =
                    SwingFXUtils.fromFXImage(currentImage, null);

            BufferedImage rgbImage = new BufferedImage(
                    bufferedImage.getWidth(),
                    bufferedImage.getHeight(),
                    BufferedImage.TYPE_INT_RGB
            );

            rgbImage.getGraphics().drawImage(bufferedImage, 0, 0, null);

            boolean saved = ImageIO.write(rgbImage, "jpg", outputFile);

            if (saved) {
                showInfo("Obraz zapisano poprawnie.");
            } else {
                showError("Nie udało się zapisać obrazu.");
            }

        } catch (Exception e) {
            showError("Błąd podczas zapisu pliku: " + e.getMessage());
        }
    });
}

    private void scaleImage() {

        if (currentImage == null) {
            showError("Najpierw wczytaj obraz.");
            return;
        }

        Dialog<int[]> dialog = new Dialog<>();
        dialog.setTitle("Skalowanie");
        dialog.setHeaderText("Podaj nowe wymiary obrazu");

        ButtonType okButton = new ButtonType("Skaluj", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(okButton, ButtonType.CANCEL);

        TextField widthField = new TextField();
        widthField.setPromptText("Szerokość");

        TextField heightField = new TextField();
        heightField.setPromptText("Wysokość");

        VBox box = new VBox(
                10,
                new Label("Szerokość:"),
                widthField,
                new Label("Wysokość:"),
                heightField
        );

        dialog.getDialogPane().setContent(box);

        dialog.setResultConverter(button -> {
            if (button == okButton) {
                try {
                    int width = Integer.parseInt(widthField.getText());
                    int height = Integer.parseInt(heightField.getText());

                    if (width <= 0 || height <= 0 || width > 3000 || height > 3000) {
                        showError("Wymiary muszą być z zakresu 1-3000.");
                        return null;
                    }

                    return new int[]{width, height};

                } catch (NumberFormatException e) {
                    showError("Podaj poprawne liczby.");
                }
            }

            return null;
        });

        dialog.showAndWait().ifPresent(size -> {
            currentImage = ImageOperations.scale(currentImage, size[0], size[1]);
            imageView.setImage(currentImage);
            showInfo("Obraz został przeskalowany.");
        });
    }

    private void rotateLeft() {
        currentImage = ImageOperations.rotateLeft(currentImage);
        imageView.setImage(currentImage);
    }

    private void rotateRight() {
        currentImage = ImageOperations.rotateRight(currentImage);
        imageView.setImage(currentImage);
    }

    private void negative() {
        currentImage = ImageOperations.negative(currentImage);
        imageView.setImage(currentImage);
    }

    private void threshold() {

        TextInputDialog dialog = new TextInputDialog("128");
        dialog.setTitle("Progowanie");
        dialog.setHeaderText("Podaj próg od 0 do 255");
        dialog.setContentText("Próg:");

        dialog.showAndWait().ifPresent(value -> {
            try {
                int threshold = Integer.parseInt(value);

                if (threshold < 0 || threshold > 255) {
                    showError("Próg musi być z zakresu 0-255.");
                    return;
                }

                currentImage = ImageOperations.threshold(currentImage, threshold);
                imageView.setImage(currentImage);

            } catch (NumberFormatException e) {
                showError("Podaj poprawną liczbę.");
            }
        });
    }

    private void contour() {
        currentImage = ImageOperations.contour(currentImage);
        imageView.setImage(currentImage);
    }

    private void enableButtons() {
        saveButton.setDisable(false);
        scaleButton.setDisable(false);
        rotateLeftButton.setDisable(false);
        rotateRightButton.setDisable(false);
        negativeButton.setDisable(false);
        thresholdButton.setDisable(false);
        contourButton.setDisable(false);
    }

    private boolean isJpgFile(File file) {
        String name = file.getName().toLowerCase();
        return name.endsWith(".jpg") || name.endsWith(".jpeg");
    }

    private void showInfo(String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informacja");
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }

    private void showError(String text) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }
}