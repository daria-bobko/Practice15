import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StepRunner {
    public static void run(Object target) {
        Method[] methods = target.getClass().getDeclaredMethods();

        List<Method> steps = new ArrayList<>();

        for (Method m : methods) {
            if (m.isAnnotationPresent(Step.class)) {
                if (m.getParameterCount() != 0 || m.getReturnType() != void.class) {
                    throw new RuntimeException(
                            "Invalid step method : " + m.getName()
                    );
                }
                steps.add(m);}
        }
        steps.sort(Comparator.comparingInt(
                m -> m.getAnnotation(Step.class).order()
        ));

        for (Method m : steps) {
            try {
                if (!m.canAccess(target)) {
                    m.setAccessible(true);}
                m.invoke(target);
            } catch (Exception e) {
                throw new StepExecutingException(
                        "Error for step : " + m.getName(), e
                );
            }
        }
    }
}
