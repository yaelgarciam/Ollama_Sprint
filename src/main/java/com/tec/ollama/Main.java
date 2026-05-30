package com.tec.ollama;

public class Main {

    public static void main(String[] args) {

        try {

            OllamaClient client = new OllamaClient();

            String respuesta = client.chat(
                    "Explain what a Java class is in one paragraph.");

            System.out.println("Response:");
            System.out.println(respuesta);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}