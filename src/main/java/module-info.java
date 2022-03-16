module cardgame {
    requires javafx.controls;
    requires javafx.fxml;

    opens no.ntnu.idatg2001.cardgame to javafx.fxml;
    //opens no.ntnu.idatg2001.cardgame.core;
    exports no.ntnu.idatg2001.cardgame;

}