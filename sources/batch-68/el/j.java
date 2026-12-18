package el;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: UpnpStateVariable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface j {
    long allowedValueMaximum() default 0;

    long allowedValueMinimum() default 0;

    Class allowedValueProvider() default void.class;

    Class allowedValueRangeProvider() default void.class;

    long allowedValueStep() default 1;

    String[] allowedValues() default {};

    Class allowedValuesEnum() default void.class;

    String datatype() default "";

    String defaultValue() default "";

    int eventMaximumRateMilliseconds() default 0;

    int eventMinimumDelta() default 0;

    String name() default "";

    boolean sendEvents() default true;
}
