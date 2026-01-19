package ServerSide;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class SpotifyShuffleGUI extends Application {
    // Modern color palette
    private static final String BG_PRIMARY = "#0F1419";
    private static final String BG_SECONDARY = "#1A1F2E";
    private static final String BG_TERTIARY = "#252D3D";
    private static final String ACCENT_PRIMARY = "#6366F1";
    private static final String ACCENT_SECONDARY = "#8B5CF6";
    private static final String TEXT_PRIMARY = "#FFFFFF";
    private static final String TEXT_SECONDARY = "#94A3B8";

    private TextArea resultArea;
    private ProgressIndicator progressIndicator;
    private Label statusLabel;
    private TextField searchField;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Music Discovery");
        primaryStage.setWidth(1200);
        primaryStage.setHeight(800);
        primaryStage.setOnCloseRequest(e -> System.exit(0));

        // Root container
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + BG_PRIMARY + ";");

        // Header
        VBox header = createHeader();
        root.setTop(header);

        // Main content
        VBox mainContainer = new VBox();
        mainContainer.setStyle("-fx-background-color: " + BG_PRIMARY + ";");
        mainContainer.setPadding(new Insets(30));
        mainContainer.setSpacing(20);

        // Input section
        VBox inputSection = createInputSection();
        mainContainer.getChildren().add(inputSection);

        // Results section
        VBox resultsSection = createResultsSection();
        mainContainer.getChildren().add(resultsSection);
        VBox.setVgrow(resultsSection, Priority.ALWAYS);

        ScrollPane scrollPane = new ScrollPane(mainContainer);
        scrollPane.setStyle("-fx-background-color: " + BG_PRIMARY + "; -fx-control-inner-background: " + BG_PRIMARY + ";");
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        root.setCenter(scrollPane);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createHeader() {
        VBox header = new VBox();
        header.setStyle("-fx-background-color: " + BG_SECONDARY + ";");
        header.setPadding(new Insets(25, 30, 25, 30));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setSpacing(8);

        Label titleLabel = new Label("Music Discovery");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.web(TEXT_PRIMARY));

        Label subtitleLabel = new Label("Find similar songs and artists based on musical characteristics");
        subtitleLabel.setFont(Font.font("Segoe UI", 13));
        subtitleLabel.setTextFill(Color.web(TEXT_SECONDARY));

        header.getChildren().addAll(titleLabel, subtitleLabel);
        return header;
    }

    private VBox createInputSection() {
        VBox container = new VBox();
        container.setStyle("-fx-background-color: " + BG_SECONDARY + "; -fx-border-radius: 12;");
        container.setPadding(new Insets(25));
        container.setSpacing(15);

        // Label
        Label searchLabel = new Label("Search for a song or artist");
        searchLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        searchLabel.setTextFill(Color.web(TEXT_PRIMARY));

        // Input box
        HBox inputBox = new HBox();
        inputBox.setSpacing(12);
        inputBox.setAlignment(Pos.CENTER_LEFT);

        searchField = new TextField();
        searchField.setPromptText("Type a song name, artist, or genre...");
        searchField.setStyle(
            "-fx-control-inner-background: " + BG_TERTIARY + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-prompt-text-fill: " + TEXT_SECONDARY + ";" +
            "-fx-padding: 12 16 12 16;" +
            "-fx-font-size: 13;" +
            "-fx-font-family: 'Segoe UI';" +
            "-fx-border-color: " + BG_TERTIARY + ";" +
            "-fx-border-width: 0;" +
            "-fx-border-radius: 8;" +
            "-fx-focus-color: transparent;" +
            "-fx-faint-focus-color: transparent;"
        );
        searchField.setPrefHeight(45);
        HBox.setHgrow(searchField, Priority.ALWAYS);

        // Search button
        Button searchButton = new Button("Search");
        searchButton.setStyle(
            "-fx-background-color: " + ACCENT_PRIMARY + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-font-size: 13;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Segoe UI';" +
            "-fx-padding: 12 32 12 32;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(99, 102, 241, 0.3), 8, 0, 0, 2);"
        );
        searchButton.setPrefHeight(45);
        searchButton.setOnMouseEntered(e -> searchButton.setStyle(
            "-fx-background-color: " + ACCENT_SECONDARY + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-font-size: 13;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Segoe UI';" +
            "-fx-padding: 12 32 12 32;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(139, 92, 246, 0.4), 10, 0, 0, 3);"
        ));
        searchButton.setOnMouseExited(e -> searchButton.setStyle(
            "-fx-background-color: " + ACCENT_PRIMARY + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-font-size: 13;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Segoe UI';" +
            "-fx-padding: 12 32 12 32;" +
            "-fx-border-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(99, 102, 241, 0.3), 8, 0, 0, 2);"
        ));

        // Status indicator
        progressIndicator = new ProgressIndicator();
        progressIndicator.setPrefSize(35, 35);
        progressIndicator.setStyle("-fx-accent: " + ACCENT_PRIMARY + ";");
        progressIndicator.setVisible(false);

        inputBox.getChildren().addAll(searchField, searchButton, progressIndicator);

        // Status label
        statusLabel = new Label();
        statusLabel.setTextFill(Color.web(TEXT_SECONDARY));
        statusLabel.setFont(Font.font("Segoe UI", 12));
        statusLabel.setPadding(new Insets(5, 0, 0, 0));

        container.getChildren().addAll(searchLabel, inputBox, statusLabel);

        // Button actions
        searchButton.setOnAction(e -> handleSearch());
        searchField.setOnKeyPressed(e -> {
            if (e.getCode() == javafx.scene.input.KeyCode.ENTER) {
                handleSearch();
            }
        });

        return container;
    }

    private void handleSearch() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            showError("Please enter a song name or artist");
            return;
        }
        performSearch(query);
    }

    private VBox createResultsSection() {
        VBox container = new VBox();
        container.setStyle(
            "-fx-background-color: " + BG_SECONDARY + ";" +
            "-fx-border-radius: 12;" +
            "-fx-padding: 25;"
        );
        container.setSpacing(15);

        // Title
        Label titleLabel = new Label("Similar Songs");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web(TEXT_PRIMARY));

        // Results display
        resultArea = new TextArea();
        resultArea.setStyle(
            "-fx-control-inner-background: " + BG_TERTIARY + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-font-family: 'Segoe UI';" +
            "-fx-font-size: 12;" +
            "-fx-padding: 15;" +
            "-fx-border-color: " + BG_TERTIARY + ";" +
            "-fx-border-width: 0;" +
            "-fx-border-radius: 8;" +
            "-fx-focus-color: transparent;" +
            "-fx-faint-focus-color: transparent;"
        );
        resultArea.setWrapText(true);
        resultArea.setEditable(false);
        resultArea.setFocusTraversable(false);
        resultArea.setFont(Font.font("Segoe UI", 12));
        resultArea.setPrefRowCount(12);
        resultArea.setText("Enter a song or artist name to discover similar music...");

        VBox.setVgrow(resultArea, Priority.ALWAYS);

        container.getChildren().addAll(titleLabel, resultArea);
        return container;
    }

    private void performSearch(String query) {
        progressIndicator.setVisible(true);
        statusLabel.setText("✦ Searching and analyzing...");
        resultArea.setText("");

        final String finalQuery = query;
        new Thread(() -> {
            try {
                // Clear previous results
                SpotifyAPI.allSongs.clear();
                
                // Fetch songs based on query
                SpotifyAPI.fetchAllSongs(finalQuery);

                // Get all songs
                List<Song> songs = new java.util.ArrayList<>(SpotifyAPI.allSongs);

                if (songs.isEmpty()) {
                    javafx.application.Platform.runLater(() -> {
                        resultArea.setText("✕ No songs found for: \"" + finalQuery + "\"\n\nTry searching with a different term.");
                        progressIndicator.setVisible(false);
                        statusLabel.setText("Search completed - no results");
                    });
                    return;
                }

                // Process songs for TF-IDF - limit to 100 for faster processing
                int maxSongs = Math.min(100, songs.size());
                List<Song> limitedSongs = new java.util.ArrayList<>(songs.subList(0, maxSongs));
                
                List<String> songNames = new java.util.ArrayList<>();
                for (Song song : limitedSongs) {
                    songNames.add(song.getName());
                }

                // Calculate TF-IDF scores
                java.util.Map<String, Double> tfIdfScores = TFIDFProcessor.calculateTFIDF(songNames);

                // Generate playlist from limited songs
                List<Song> playlist = PlaylistGenerator.generatePlaylist(limitedSongs, tfIdfScores);

                // Remove duplicates and filter search query keywords
                playlist = DuplicateRemover.removeDuplicates(playlist, finalQuery);
                
                final List<Song> finalPlaylist = playlist;

                // Display results
                javafx.application.Platform.runLater(() -> {
                    StringBuilder results = new StringBuilder();
                    results.append(String.format("✓ Found %d similar songs for \"%s\"\n", finalPlaylist.size(), finalQuery));
                    results.append("─".repeat(80)).append("\n\n");

                    for (int i = 0; i < Math.min(50, finalPlaylist.size()); i++) {
                        Song song = finalPlaylist.get(i);
                        String artists = song.getArtists().stream()
                            .map(Song.Artist::getName)
                            .collect(java.util.stream.Collectors.joining(", "));
                        results.append(String.format("  %2d. %s\n      by %s\n\n", i + 1, song.getName(), artists));
                    }

                    if (finalPlaylist.size() > 50) {
                        results.append(String.format("... and %d more songs\n", finalPlaylist.size() - 50));
                    }

                    resultArea.setText(results.toString());
                    resultArea.setScrollTop(0);
                    progressIndicator.setVisible(false);
                    statusLabel.setText(String.format("✓ Search completed - %d results found", finalPlaylist.size()));
                    searchField.clear();
                });

            } catch (IOException e) {
                javafx.application.Platform.runLater(() -> {
                    showError("Error: " + e.getMessage());
                    progressIndicator.setVisible(false);
                    statusLabel.setText("✕ Search failed");
                });
            }
        }).start();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Search Error");
        alert.setContentText(message);
        alert.getDialogPane().setStyle(
            "-fx-background-color: " + BG_PRIMARY + ";" +
            "-fx-control-inner-background: " + BG_SECONDARY + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";"
        );
        alert.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
