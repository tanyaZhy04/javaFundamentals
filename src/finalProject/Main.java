package finalProject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        CinemaRoomManager room = CinemaRoomManager.createCinemaRoom();
        CinemaRoomManager.showTheMenu(room);
    }
}
