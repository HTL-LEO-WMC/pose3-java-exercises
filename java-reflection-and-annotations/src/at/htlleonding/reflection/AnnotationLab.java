package at.htlleonding.reflection;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/** Steps 6 and 7: retention, target, inherited, repeatable, and a meta-annotation. */
public class AnnotationLab {

    public static void main(String[] args) {
        step6Retention();
        step7InheritedRepeatable();
    }

    static void step6Retention() {
        System.out.println("== Step 6: retention decides whether reflection sees the mark ==");
        System.out.println("@NoRetention on Base visible? " + Base.class.isAnnotationPresent(NoRetention.class));
        System.out.println("@Marker on Base visible?      " + Base.class.isAnnotationPresent(Marker.class));
        Marker marker = Base.class.getAnnotation(Marker.class);
        System.out.println("marker value: " + marker.value() + ", revision: " + marker.revision());
        System.out.println("@Marker on Derived?           " + Derived.class.isAnnotationPresent(Marker.class));
    }

    static void step7InheritedRepeatable() {
        System.out.println("== Step 7: inherited, repeatable, meta-annotations ==");
        System.out.println("@Entity on Base?    " + Base.class.isAnnotationPresent(Entity.class));
        System.out.println("@Entity on Derived? " + Derived.class.isAnnotationPresent(Entity.class) + " (inherited)");
        System.out.println("Derived.getAnnotations():         " + Arrays.toString(Derived.class.getAnnotations()));
        System.out.println("Derived.getDeclaredAnnotations(): " + Arrays.toString(Derived.class.getDeclaredAnnotations()));
        Role[] roles = Account.class.getAnnotationsByType(Role.class);
        System.out.println("roles on Account: " + Arrays.toString(roles));
        System.out.println("the container the compiler made: " + Account.class.getAnnotation(Roles.class));
        for (Annotation a : CustomerRepository.class.getAnnotations()) {
            boolean stereotype = a.annotationType().isAnnotationPresent(Stereotype.class);
            System.out.println("CustomerRepository carries " + a.annotationType().getSimpleName()
                    + ", is a stereotype? " + stereotype);
        }
    }
}

/** No @Retention: the default is CLASS, so reflection never sees it. */
@interface NoRetention {
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Marker {
    String value();

    int revision() default 1;
}

@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Entity {
}

@Repeatable(Roles.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Role {
    String value();
}

/** The container the compiler fills when @Role appears more than once. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Roles {
    Role[] value();
}

/** A meta-annotation: marks other annotations as "component annotations". */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.ANNOTATION_TYPE)
@interface Stereotype {
}

@Stereotype
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Repository {
    String value();
}

@NoRetention
@Marker("sample")
@Entity
class Base {
}

class Derived extends Base {
}

@Role("admin")
@Role("teacher")
class Account {
}

@Repository("customers")
class CustomerRepository {
}
