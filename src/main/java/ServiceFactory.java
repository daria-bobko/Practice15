public class ServiceFactory {
    public static PaymentService create(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            Object instance = clazz.getDeclaredConstructor().newInstance();
            return (PaymentService) instance;
        } catch (Exception e) {
            throw new RuntimeException("Cannot create service: " + className, e);
            }
        }
    }
