package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class qr {
    public static final a c = new a(null);
    public static final int d = 2070;
    public static final int e = 2080;
    public static final int f = 2090;
    public static final int g = 2100;
    public static final int h = 2110;
    private final int a;
    private final String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public qr(int i, String str) {
        wh.p.g(str, "errorMessage");
        this.a = i;
        this.b = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qr(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        int errorCode = ironSourceError.getErrorCode();
        String errorMessage = ironSourceError.getErrorMessage();
        wh.p.f(errorMessage, "error.errorMessage");
        this(errorCode, errorMessage);
    }

    public static /* synthetic */ qr a(qr qrVar, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qrVar.a;
        }
        if ((i2 & 2) != 0) {
            str = qrVar.b;
        }
        return qrVar.a(i, str);
    }

    public final int a() {
        return this.a;
    }

    public final qr a(int i, String str) {
        wh.p.g(str, "errorMessage");
        return new qr(i, str);
    }

    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr)) {
            return false;
        }
        qr qrVar = (qr) obj;
        return this.a == qrVar.a && wh.p.b(this.b, qrVar.b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.a) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "SdkError(errorCode=" + this.a + ", errorMessage=" + this.b + ')';
    }
}
