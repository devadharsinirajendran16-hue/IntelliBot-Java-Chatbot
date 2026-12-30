
package com.aichatbot.ai_chatbot;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String getResponse(String message) {

        if (message == null || message.trim().isEmpty()) {
            return "Please type a message!";
        }

        String input = message.toLowerCase()
                .replaceAll("[^a-z0-9 ]", " ")
                .trim();

        // Greetings
        if (containsAny(input, "hello", "hi", "hey", "good morning",
                "good afternoon", "good evening")) {
            return "Hello! Welcome to IntelliBot. How can I help you today?";
        }

        // Daily conversation
        if (containsAny(input, "how are you", "how are u")) {
            return "I'm doing great! Thanks for asking. How can I help you?";
        }

        if (containsAny(input, "your name", "who are you")) {
            return "I'm IntelliBot, your friendly AI chatbot!";
        }

        if (containsAny(input, "thank", "thanks")) {
            return "You're welcome! Happy to help.";
        }

        if (containsAny(input, "bye", "goodbye", "see you")) {
            return "Goodbye! Have a wonderful day!";
        }

        if (containsAny(input, "joke", "make me laugh")) {
            return "Why do programmers prefer dark mode? Because light attracts bugs!";
        }

        // Java FAQs
        if (containsAny(input, "java", "jvm", "jdk", "jre", "oop",
                "object oriented")) {
            return "Java is a high-level, object-oriented programming language. " +
                    "It is used to build web, desktop, and mobile applications. " +
                    "JVM runs Java bytecode, JDK provides development tools, " +
                    "and JRE provides the environment to run Java programs.";
        }

        if (containsAny(input, "inheritance", "polymorphism",
                "encapsulation", "abstraction")) {
            return "These are the four main principles of Object-Oriented Programming (OOP): " +
                    "Inheritance, Polymorphism, Encapsulation, and Abstraction.";
        }

        // Python FAQs
        if (containsAny(input, "python")) {
            return "Python is a beginner-friendly, high-level programming language. " +
                    "It is used in AI, machine learning, data science, automation, and web development.";
        }

        // Web development
        if (containsAny(input, "html")) {
            return "HTML stands for HyperText Markup Language. It provides the structure of a webpage.";
        }

        if (containsAny(input, "css")) {
            return "CSS stands for Cascading Style Sheets. It controls the design, colours, and layout of webpages.";
        }

        if (containsAny(input, "javascript")) {
            return "JavaScript makes webpages interactive. It is commonly used for frontend and backend development.";
        }

        // Artificial Intelligence
        if (containsAny(input, "artificial intelligence", " ai ")) {
            return "Artificial Intelligence (AI) enables machines to perform tasks that normally require human intelligence.";
        }

        if (containsAny(input, "machine learning", " ml ")) {
            return "Machine Learning is a branch of AI that allows computers to learn patterns from data.";
        }

        if (containsAny(input, "nlp", "natural language processing")) {
            return "NLP stands for Natural Language Processing. It helps computers understand and process human language.";
        }

        // Programming help
        if (containsAny(input, "program", "coding", "code")) {
            return "I can help with Java, Python, HTML, CSS, JavaScript, and programming basics. What topic are you learning?";
        }

        // Unknown questions
        return "I'm still learning! I can help with Java, Python, web development, AI, and everyday conversations. Please try asking in another way.";
    }

    private boolean containsAny(String input, String... keywords) {
        for (String keyword : keywords) {
            if (input.contains(keyword.trim())) {
                return true;
            }
        }
        return false;
    }
}
