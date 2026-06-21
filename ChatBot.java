import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello! I'm AlphaBot — your AI Chatbot.");
        System.out.println("Type 'bye' anytime to end the chat.\n");

        while (true) {
            System.out.print("You: ");
            String userInput = sc.nextLine().toLowerCase();

            if (userInput.contains("hi") || userInput.contains("hello")) {
                System.out.println("AlphaBot: Hey Sai! Nice to meet you ");
            } 
            else if (userInput.contains("how are you")) {
                System.out.println("AlphaBot: I'm doing great, thanks for asking! How about you?");
            } 
            else if (userInput.contains("your name")) {
                System.out.println("AlphaBot: I'm AlphaBot, created using Java for CodeAlpha internship.");
            } 
            else if (userInput.contains("creator") || userInput.contains("who made you")) {
                System.out.println("AlphaBot: I was developed by Sai as part of the CodeAlpha internship project!");
            } 
            else if (userInput.contains("help")) {
                System.out.println("AlphaBot: I can chat with you, answer simple questions, and make your day better!");
            } 
            else if (userInput.contains("bye")) {
                System.out.println("AlphaBot: Goodbye Sai! Have a wonderful day");
                break;
            } 
            else {
                System.out.println("AlphaBot: Hmm... I didn’t quite get that. Could you rephrase?");
            }
        }

        sc.close();
    }
}
