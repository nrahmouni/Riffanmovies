package el;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: UpnpServiceId.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@Target({})
@Retention(RetentionPolicy.RUNTIME)
public @interface h {
    String namespace() default "upnp-org";

    String value();
}
