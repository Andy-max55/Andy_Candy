module com.driller.anderson.candycrushvrsdriller {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires java.desktop;


    opens com.driller.anderson.candycrushvrsdriller to javafx.fxml;
    exports com.driller.anderson.candycrushvrsdriller;
    exports com.driller.anderson.candycrushvrsdriller.view;
    opens com.driller.anderson.candycrushvrsdriller.view to javafx.fxml;
    exports com.driller.anderson.candycrushvrsdriller.controller;
    opens com.driller.anderson.candycrushvrsdriller.controller to javafx.fxml;

}
