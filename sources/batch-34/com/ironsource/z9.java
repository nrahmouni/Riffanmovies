package com.ironsource;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class z9 implements qf {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v9.values().length];
            try {
                iArr[v9.IADS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v9.UADS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v9.SHARED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[v9.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public ba a(Context context, v9 v9Var) {
        y9 y9Var;
        wh.p.g(context, "context");
        wh.p.g(v9Var, "source");
        int i = a.a[v9Var.ordinal()];
        if (i == 1) {
            y9Var = new y9(context, "supersonic_shared_preferen");
        } else if (i == 2) {
            y9Var = new y9(context, "unityads-installinfo");
        } else {
            if (i != 3) {
                if (i == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            y9Var = new y9(context, "unity3d_shrd_pref");
        }
        return y9Var;
    }
}
