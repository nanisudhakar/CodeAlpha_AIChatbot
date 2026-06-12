import java.util.Scanner;

public class AIChatBot {

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

System.out.println("AI ChatBot Started!");
System.out.println("Type 'bye' to exit.");

while (true) {

System.out.print("You: ");
String input = sc.nextLine().toLowerCase();

if (input.equals("bye")) {
System.out.println("Bot: Goodbye!");
break;
}

else if (input.contains("hello")
|| input.contains("hi")) {
System.out.println("Bot: Hello! How can I help you?");
}

else if (input.contains("name")) {
System.out.println("Bot: I am a Java AI ChatBot.");
}

else if (input.contains("java")) {
System.out.println("Bot: Java is an object-oriented programming language.");
}

else if (input.contains("ai")) {
System.out.println("Bot: AI stands for Artificial Intelligence.");
}

else if (input.contains("college")) {
System.out.println("Bot: Which college are you studying in?");
}

else {
System.out.println("Bot: Sorry, I don't understand.");
}
}
}
}