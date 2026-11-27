import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

public class Container {
    private final Map<String, Object> beans = new LinkedHashMap<>();

    public void scan(Class<?>... classes) {
        for (Class<?> clazz : classes) {
            Component component = clazz.getAnnotation(Component.class);

            if (component == null) {
                System.out.println("[Container] Skipped: " + clazz.getSimpleName()
                        + " (no @Component)");
                continue;
            }

            try {
                Constructor<?> constructor = clazz.getDeclaredConstructor();
                constructor.setAccessible(true);
                Object instance = constructor.newInstance();

                String beanName = component.value();
                if (beanName.isEmpty()) {
                    beanName = Character.toLowerCase(clazz.getSimpleName().charAt(0))
                            + clazz.getSimpleName().substring(1);
                }

                beans.put(beanName, instance);
                System.out.println("[Container] Registered: " + beanName
                        + " (" + clazz.getSimpleName() + ")");
            } catch (ReflectiveOperationException | SecurityException e) {
                System.out.println("[Container] Could not register "
                        + clazz.getSimpleName() + ": " + e.getMessage());
            }
        }
    }

    public void injectValues(Map<String, String> config) {
        for (Object bean : beans.values()) {
            Class<?> beanClass = bean.getClass();

            for (Field field : beanClass.getDeclaredFields()) {
                Value valueAnnotation = field.getAnnotation(Value.class);
                if (valueAnnotation == null) {
                    continue;
                }

                String key = valueAnnotation.value();
                String configuredValue = config.get(key);

                if (configuredValue == null) {
                    continue;
                }

                try {
                    field.setAccessible(true);

                    if (field.getType() == String.class) {
                        field.set(bean, configuredValue);
                    } else if (field.getType() == int.class
                            || field.getType() == Integer.class) {
                        field.set(bean, Integer.parseInt(configuredValue));
                    } else {
                        continue;
                    }

                    System.out.println("[Container] Injected: " + key + " -> "
                            + beanClass.getSimpleName() + "." + field.getName());
                } catch (IllegalAccessException | NumberFormatException e) {
                    System.out.println("[Container] Could not inject " + key
                            + " into " + beanClass.getSimpleName() + "."
                            + field.getName() + ": " + e.getMessage());
                }
            }
        }
    }

    public Object getBean(String name) {
        return beans.get(name);
    }

    public Map<String, Object> getBeans() {
        return beans;
    }
}
