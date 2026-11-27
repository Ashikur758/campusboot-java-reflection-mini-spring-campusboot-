import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

public class Router {
    public static String dispatch(Container container, String path) {
        for (Map.Entry<String, Object> entry : container.getBeans().entrySet()) {
            Object bean = entry.getValue();

            for (Method method : bean.getClass().getDeclaredMethods()) {
                Route route = method.getAnnotation(Route.class);

                if (route != null) {
                    String registeredPath = route.path().isEmpty()
                            ? route.value() : route.path();

                    if (registeredPath.equals(path)) {
                        try {
                            method.setAccessible(true);
                            Object result = method.invoke(bean);

                            if (result instanceof String) {
                                return (String) result;
                            }
                            return String.valueOf(result);
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            return "500 Internal Server Error";
                        }
                    }
                }
            }
        }

        return "404 Not Found: " + path;
    }
}
