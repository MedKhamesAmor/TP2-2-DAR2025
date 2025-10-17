package clientPackage;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import sharedPackage.Operation;

public class Client {
    public static void main(String[] args) {
        Socket socket = null;
        Scanner scanner = new Scanner(System.in);

        try {
            socket = new Socket("localhost", 1234);
            System.out.println("Connected to server");

            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            while (true) {
                System.out.print("Enter operation (number operator number) or 'quit': ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("quit")) break;

                if (isValidInput(input)) {
                    String[] parts = input.split(" ");
                    double num1 = Double.parseDouble(parts[0]);
                    double num2 = Double.parseDouble(parts[2]);
                    String operator = parts[1];

                    Operation operation = new Operation(num1, num2, operator);
                    out.writeObject(operation);

                    Object response = in.readObject();
                    System.out.println("Result: " + response);
                } else {
                    System.out.println("Invalid format");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (socket != null) socket.close();
                scanner.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static boolean isValidInput(String input) {
        input = input.trim().replaceAll("\\s+", " ");
        String[] parts = input.split(" ");

        if (parts.length != 3) return false;

        try {
            Double.parseDouble(parts[0]);
            Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            return false;
        }

        String operator = parts[1];
        return operator.equals("+") || operator.equals("-") || operator.equals("*") || operator.equals("/");
    }
}