package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.4a;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0003od extends Exception implements 1S {
    public final int A00;
    public final long A01;
    public static final String A03 = 4a.A0h(0);
    public static final String A04 = 4a.A0h(1);
    public static final String A07 = 4a.A0h(2);
    public static final String A05 = 4a.A0h(3);
    public static final String A06 = 4a.A0h(4);
    public static final 1R<C0003od> A02 = new 1R() { // from class: com.facebook.ads.redexgen.X.oe
        public final 1S A6X(Bundle bundle) {
            return new C0003od(bundle);
        }
    };

    public C0003od(Bundle bundle) {
        this(bundle.getString(A07), A09(bundle), bundle.getInt(A03, 1000), bundle.getLong(A04, SystemClock.elapsedRealtime()));
    }

    public C0003od(String str, Throwable th, int i, long j) {
        super(str, th);
        this.A00 = i;
        this.A01 = j;
    }

    public static RemoteException A08(String str) {
        return new RemoteException(str);
    }

    public static Throwable A09(Bundle bundle) {
        String string = bundle.getString(A05);
        String causeClassName = A06;
        String string2 = bundle.getString(causeClassName);
        Throwable thA0A = null;
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, C0003od.class.getClassLoader());
            if (Throwable.class.isAssignableFrom(cls)) {
                thA0A = A0A(cls, string2);
            }
            if (thA0A == null) {
                return A08(string2);
            }
            return thA0A;
        } catch (Throwable unused) {
            if (thA0A != null) {
                return thA0A;
            }
        }
    }

    public static Throwable A0A(Class<?> clazz, String str) throws Exception {
        return (Throwable) clazz.getConstructor(String.class).newInstance(str);
    }
}
