import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Router {
    public static String dispatch(Container c, String path) {
        for (Object bean : c.getBeans()) {
            for (Method m : bean.getClass().getDeclaredMethods()) {
                Route r = m.getAnnotation(Route.class);
                if (r != null && resolve(r).equals(path)) {
                    try {
                        m.setAccessible(true);
                        return (String) m.invoke(bean);
                    } catch (InvocationTargetException | IllegalAccessException e) {
                        return "500 Error: " + e.getCause();
                    }
                }
            }
        }
        return "404 Not Found: " + path;
    }

    private static String resolve(Route r) {
        return r.path().isEmpty() ? r.value() : r.path();
    }
}
