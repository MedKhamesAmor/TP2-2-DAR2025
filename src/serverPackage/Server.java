package serverPackage;

import java.io.*;
import java.net.*;
import sharedPackage.Operation;

public class Server {
    public static void main(String[] args) {
        ServerSocket serverSocket = null;

        try {
            serverSocket = new ServerSocket(1234);
            System.out.println("Server started on port 1234");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected");

                ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream());
                ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream());

                try {
                    Operation operation = (Operation) in.readObject();
                    System.out.println("Received: " + operation);

                    double result = calculate(operation);
                    out.writeObject(result);
                    System.out.println("Sent result: " + result);

                } catch (ClassNotFoundException e) {
                    out.writeObject("Error: Invalid object type");
                } catch (Exception e) {
                    out.writeObject("Error: " + e.getMessage());
                }

                clientSocket.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private static double calculate(Operation op) {
        double num1 = op.getOperand1();
        double num2 = op.getOperand2();
        String operator = op.getOperator();

        switch (operator) {
            case "+": return num1 + num2;
            case "-": return num1 - num2;
            case "*": return num1 * num2;
            case "/":
                if (num2 == 0) throw new ArithmeticException("Division by zero");
                return num1 / num2;
            default: throw new IllegalArgumentException("Invalid operator");
        }
    }
}