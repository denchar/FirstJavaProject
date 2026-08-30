package org.example.chain_of_responsibilities;

public class NegativeNumberHandler extends Handler {
    @Override
    public void handleRequest(int request) {
        if (request < 0) {
            System.out.println("Обработано: отрицательное число " + request);
        } else {
            if (nextHandler != null) {
                nextHandler.handleRequest(request);
            }
        }
    }
}
