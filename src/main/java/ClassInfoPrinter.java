import java.lang.reflect.*;

public class ClassInfoPrinter {
    public static void print(Class<?> clazz) {
        System.out.println("Class name : " + clazz.getName());
        System.out.println("Superclass : " + clazz.getSuperclass());

        System.out.println("Interfaces :");
        for (Class<?> i : clazz.getInterfaces()) {
            System.out.println("  " + i.getName());
        }

        System.out.println("Fields :");
        for (Field f : clazz.getDeclaredFields()) {
            System.out.println("  " + f.getType().getSimpleName() + " " + f.getName());
        }

        System.out.println("Methods :");
        for (Method m : clazz.getDeclaredMethods()) {
            System.out.println("  " + m.getName());
        }
    }
}
