package com.netflix;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MovieWatchlist {
    public static void main(String[]args){ //starting point of application
        Scanner scanner = new Scanner(System.in);
        // Start with an empty watchlist (no sample data)
        ArrayList<String> watchlist = new ArrayList<>();
        HashMap<String, Double> ratings = new HashMap<>();
        boolean running = true;
        System.out.println(" Welcome to your Movie Watchlist!");
        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add a movie.");
            System.out.println("2. Display all the movies.");
            System.out.println("3. Give a movie a rating.");
            System.out.println("4. Exit.");
            System.out.print("> ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear ENTER
            switch (choice) {
                case 1:
                    System.out.print("Enter movie title: ");
                    String movie = scanner.nextLine();
                    watchlist.add(movie);
                    System.out.println(movie + " added to your watchlist!");
                    break;
                case 2:
                    if (watchlist.isEmpty()) {
                        System.out.println("No movies yet — add some first!");
                    } else {
                        for (String m : watchlist) {
                            String rating = ratings.containsKey(m)
                                    ? "⭐ " + ratings.get(m) //shorter way to write if/else statement. ? ->if
                                    : "Not rated yet"; // : -> else
                            System.out.println("- " + m + " (" + rating + ")");
                        }
                        System.out.println("Total movies: " + watchlist.size());
                    }
                    break;
//                another example for case 2
//                for (String movie : watchlist) {
//                    String rating;
//                    if (ratings.containsKey(movie)) {
//                        rating = "⭐" + ratings.get(movie);
//                    } else {
//                        rating = "Not rated yet";
//                    }
//                    System.out.println("-" + movie + " (" + rating + ")");
//                }
                case 3:
                    System.out.print("Enter movie to rate: ");
                    String rateMovie = scanner.nextLine();
                    if (watchlist.contains(rateMovie)) {
                        System.out.print("Enter rating (0-10): ");
                        double rate = scanner.nextDouble();
                        scanner.nextLine();
                        ratings.put(rateMovie, rate);
                        System.out.println(rateMovie + " rated " + rate + "⭐!");
                    } else {
                        System.out.println("Movie not found in your watchlist.");
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println(" Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        ArrayList<Cat> allCats = new ArrayList<>();
        Cat c1 = new Cat();
        c1.name = "Luna";
        allCats.add(c1);

        Cat c2 = new Cat();
        c2.name = "Monkey";
        allCats.add(c2);

        Cat c3 = new Cat();
        c3.name = "Froot Loop";
        allCats.add(c3);

        Cat c4 = new Cat();
        c4.name = "DV";
        allCats.add(c4);
        System.out.println(allCats.get(0).name);
       // cats.size();

        for (Cat cat : allCats){
            System.out.println(cat.name);
        }
        try {
            FileWriter writer = new FileWriter("cats.txt"); // This will create or overwrite the file
            for (Cat cat : allCats) {
                writer.write(cat.name + "\n");
            }
            writer.close();
            System.out.println("Cat names have been written to cats.txt");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }
}
