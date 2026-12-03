
package com.example.currencyconverter.view;

import com.example.currencyconverter.controller.PetController;
import com.example.currencyconverter.model.Pet;
import javafx.animation.AnimationTimer;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class PetView {

    private final Canvas canvas = new Canvas(800, 500);
    private final Pet pet = new Pet(400, 250);
    private final PetController controller = new PetController(pet);

    private double targetX;
    private double targetY;
    private boolean moving = false;
    private long previousTime = 0;

    public void start(Stage stage) {
        Label title = new Label("Walk Your Virtual Pet 🐾");
        title.setFont(Font.font(24));

        Label instructions = new Label(
                "Move your mouse over the field to walk your pet!"
        );

        VBox root = new VBox(10, title, instructions, canvas);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 20; -fx-background-color: #f0f8ff;");

        canvas.setOnMouseMoved(event -> {
            targetX = event.getX();
            targetY = event.getY();
            moving = true;
        });

        canvas.setOnMouseExited(event -> moving = false);

        GraphicsContext gc = canvas.getGraphicsContext2D();

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double deltaTime = 0;

                if (previousTime != 0) {
                    deltaTime = (now - previousTime) / 1_000_000_000.0;
                }

                previousTime = now;

                if (moving) {
                    controller.update(targetX, targetY, deltaTime);

                    double dx = targetX - pet.getX();
                    double dy = targetY - pet.getY();

                    if (Math.sqrt(dx * dx + dy * dy) < 2) {
                        moving = false;
                    }
                }

                // Draw the pet
                double x = pet.getX();
                double y = pet.getY();

                gc.setFill(Color.SADDLEBROWN);
                gc.fillOval(x - 25, y - 15, 50, 35); // Body
                gc.fillOval(x + 5, y - 35, 35, 35);  // Head

                gc.setFill(Color.DARKGOLDENROD);
                gc.fillOval(x + 5, y - 45, 13, 20);  // Ear
                gc.fillOval(x + 23, y - 43, 13, 18); // Ear

                gc.setFill(Color.WHITE);
                gc.fillOval(x + 15, y - 25, 7, 7);
                gc.fillOval(x + 28, y - 25, 7, 7);

                gc.setFill(Color.BLACK);
                gc.fillOval(x + 18, y - 23, 3, 3);
                gc.fillOval(x + 31, y - 23, 3, 3);
                gc.fillOval(x + 34, y - 14, 7, 6);
            }
        };

        timer.start();

        stage.setTitle("Virtual Pet");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
