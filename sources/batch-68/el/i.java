package el;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: UpnpServiceType.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@Target({})
@Retention(RetentionPolicy.RUNTIME)
public @interface i {
    String namespace() default "schemas-upnp-org";

    String value();

    int version() default 1;
}
