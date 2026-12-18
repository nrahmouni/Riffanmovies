package com.facebook;

import com.facebook.internal.FeatureManager;
import h2.e;
import java.util.Arrays;
import java.util.Random;
import o1.j;
import o1.t;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: FacebookException.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class FacebookException extends RuntimeException {
    public static final a Companion = new a(null);
    public static final long serialVersionUID = 1;

    /* JADX INFO: compiled from: FacebookException.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    public FacebookException() {
    }

    public FacebookException(String str) {
        super(str);
        Random random = new Random();
        if (str == null || !t.F() || random.nextInt(100) <= 50) {
            return;
        }
        FeatureManager featureManager = FeatureManager.a;
        FeatureManager.a(FeatureManager.Feature.ErrorReport, new j(str));
    }

    public static final void b(String str, boolean z) {
        if (z) {
            try {
                e.g(str);
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        if (message == null) {
            return "";
        }
        return message;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FacebookException(String str, Object... objArr) {
        String str2;
        p.g(objArr, "args");
        if (str == null) {
            str2 = null;
        } else {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            p.f(str2, "java.lang.String.format(this, *args)");
        }
        this(str2);
    }

    public FacebookException(String str, Throwable th) {
        super(str, th);
    }

    public FacebookException(Throwable th) {
        super(th);
    }
}
