package org.example.chain_of_responsibilities;

public class PositiveNumberHandler extends Handler {
    @Override
    public void handleRequest(int request) {
        if (nextHandler != null) {
            nextHandler.handleRequest(request);
        } else {
            System.out.println("Обработано: положительное число " + request);
        }
    }
}
