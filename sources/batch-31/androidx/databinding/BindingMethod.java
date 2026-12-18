package androidx.databinding;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@Target({ElementType.ANNOTATION_TYPE})
public @interface BindingMethod {
    String attribute();

    String method();

    Class type();
}
