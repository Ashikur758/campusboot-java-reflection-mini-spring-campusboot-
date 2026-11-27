import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Route {
    // path() follows the assignment specification; value() supports the
    // supplied starter code's shorthand syntax: @Route("/hello").
    String path() default "";
    String value() default "";
}
