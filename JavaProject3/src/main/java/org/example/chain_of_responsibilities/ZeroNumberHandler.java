package org.example.chain_of_responsibilities;

public class ZeroNumberHandler extends Handler {
    @Override
    public void handleRequest(int request) {
        if (request == 0) {
            System.out.println("Обработано: ноль");
        } else {
            if (nextHandler != null) {
                nextHandler.handleRequest(request);
            }
        }
    }
}
