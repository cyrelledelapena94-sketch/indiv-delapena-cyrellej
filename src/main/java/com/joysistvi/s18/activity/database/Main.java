//package com.joysistvi.s18.activity.database;
//
//import com.joysistvi.s18.activity.database.cliview.ArtistView;
//import com.joysistvi.s18.activity.database.config.DbConnection;
//import com.joysistvi.s18.activity.database.controller.ArtistController;
//import com.joysistvi.s18.activity.database.repository.ArtistRepoImpl;
//import com.joysistvi.s18.activity.database.service.ArtistService;
//import com.joysistvi.s18.activity.database.service.ArtistServiceImpl;
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        DbConnection dbConnection = new DbConnection();
//        ArtistRepoImpl artistRepo = new ArtistRepoImpl(dbConnection);
//        ArtistService artistService = new ArtistServiceImpl(artistRepo);
//        ArtistController artistController = new ArtistController(artistService);
//        ArtistView artistView = new ArtistView(artistController, scanner);
//
//        int choice;
//
//        do {
//            System.out.println("\n===========================");
//            System.out.println("   RECORDING STUDIO APP    ");
//            System.out.println("===========================");
//            System.out.println("[1] Login as Admin");
//            System.out.println("[2] Login as User");
//            System.out.println("[0] Exit");
//            System.out.print("Enter Your Choice: ");
//
//            choice = scanner.nextInt();
//            scanner.nextLine();
//
//            switch (choice) {
//                case 1 -> {
//                    System.out.println("\n-> You successfully here in Admin Dashboard!");
//                    // This where I input the ArtistView, SongView, etc.
//                }
//                case 2 -> {
//                    System.out.println("\n-> You successfully here in User Dashboard!");
//                    // This where input Playlist views For my user.
//                }
//                case 0 -> {
//                    System.out.println("\nHave nice day! Thank you for using RecordApp!");
//                }
//                default -> {
//                    System.out.println("\n⚠️ Try again, choose another number.");
//                }
//            }
//
//        } while (choice != 0); // It will loop if 0 will not be chosen
//
//        scanner.close();
//    }
//}
