import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Route {
    // The spec names the element path(), but the starter code writes @Route("/hello"),
    // which Java only allows for an element called value(). Supporting both keeps the
    // spec and the (unmodifiable) starter code compiling.
    String value() default "";
    String path() default "";
}
