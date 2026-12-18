package com.unity3d.services.core.fid;

import android.content.Context;
import com.unity3d.services.core.reflection.GenericBridge;
import jh.k0;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: FIdStaticBridge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class FIdStaticBridge extends GenericBridge {
    public FIdStaticBridge() {
        super(k0.f(new Pair("getInstance", new Class[]{Context.class})), false);
    }

    public String getClassName() {
        return Constants.Companion.getClassName();
    }

    public final FIdBridge getInstance(Context context) {
        p.g(context, "context");
        Object objCallNonVoidMethod = callNonVoidMethod("getInstance", null, new Object[]{context});
        if (objCallNonVoidMethod != null) {
            return new FIdBridge(objCallNonVoidMethod);
        }
        return null;
    }
}
