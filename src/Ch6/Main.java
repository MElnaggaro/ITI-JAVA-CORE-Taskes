package Ch6;

import java.lang.reflect.*;

public class Main {
    public static void main(String[] args) {
        Class<AnnotatedClass> clazz = AnnotatedClass.class;

        // Class annotation
        if (clazz.isAnnotationPresent(Author.class)) {
            Author author = clazz.getAnnotation(Author.class);
            System.out.println("Class annotated by: " + author.name() + ", date: " + author.date());
        }

        // Field annotations
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Author.class)) {
                Author author = field.getAnnotation(Author.class);
                System.out.println(
                        "Field '" + field.getName() + "' annotated by: " + author.name() + ", date: " + author.date());
            }
        }

        // Constructor annotations
        for (Constructor<?> cons : clazz.getDeclaredConstructors()) {
            if (cons.isAnnotationPresent(Author.class)) {
                Author author = cons.getAnnotation(Author.class);
                System.out.println("Constructor annotated by: " + author.name() + ", date: " + author.date());
            }
        }

        // Method annotations
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Author.class)) {
                Author author = method.getAnnotation(Author.class);
                System.out.println("Method '" + method.getName() + "' annotated by: " + author.name() + ", date: "
                        + author.date());
            }
        }
    }
}
