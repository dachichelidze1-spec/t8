import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.Optional;
public class app extends Application{




    private int clickCount = 0;

@Override
    public void start(Stage primaryStage) {
        Button button = new Button("Click Me");

        button.setOnAction(e -> {
            clickCount++;

            if (clickCount == 5) {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Disable Button");

                alert.setContentText("Click OK to disable, Cancel to continue.");

                Optional<ButtonType> result = alert.showAndWait();

                if (result.isPresent() && result.get() == ButtonType.OK) {
                    button.setDisable(true);
                }

                clickCount = 0;
            }
        });

        StackPane root = new StackPane(button);
        Scene scene = new Scene(root, 400, 300);

        primaryStage.setTitle("click app");
        primaryStage.setScene(scene);


        primaryStage.setOnCloseRequest(event -> {
            event.consume();
        });

        primaryStage.show();
    }




















}
