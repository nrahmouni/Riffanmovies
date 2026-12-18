package com.applovin.impl;

import com.applovin.mediation.MaxError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class q4 {
    private final r4 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f139c;
    private final String d;
    private final MaxError e;
    private final long f;
    private final long g;
    private final boolean h;

    public interface a {
        void a(q4 q4Var);
    }

    private q4(r4 r4Var, com.applovin.impl.mediation.h hVar, String str, MaxError maxError, long j, long j2) {
        this(r4Var, str, maxError, j, j2, hVar != null ? hVar.i() : null, hVar != null ? hVar.b() : null, false);
    }

    public static q4 a(r4 r4Var, com.applovin.impl.mediation.h hVar, String str, long j, long j2) {
        if (r4Var == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (hVar != null) {
            return new q4(r4Var, hVar, str, null, j, j2);
        }
        throw new IllegalArgumentException("No adapterWrapper specified");
    }

    public long b() {
        return this.g;
    }

    public MaxError c() {
        return this.e;
    }

    public String d() {
        return this.f138b;
    }

    public String e() {
        return this.d;
    }

    public r4 f() {
        return this.a;
    }

    public boolean g() {
        return this.h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SignalCollectionResult{mSignalProviderSpec=");
        sb.append(this.a);
        sb.append(", mSdkVersion='");
        sb.append(this.f138b);
        sb.append('\'');
        sb.append(", mAdapterVersion='");
        sb.append(this.f139c);
        sb.append('\'');
        sb.append(", mSignalDataLength='");
        String str = this.d;
        sb.append(str != null ? str.length() : 0);
        sb.append('\'');
        sb.append(", mErrorMessage=");
        MaxError maxError = this.e;
        sb.append(maxError != null ? maxError.getMessage() : "");
        sb.append('}');
        return sb.toString();
    }

    private q4(r4 r4Var, String str, MaxError maxError, long j, long j2, String str2, String str3, boolean z) {
        this.a = r4Var;
        this.d = str;
        this.e = maxError;
        this.f = j;
        this.g = j2;
        this.f138b = str2;
        this.f139c = str3;
        this.h = z;
    }

    public static q4 a(r4 r4Var, MaxError maxError) {
        return a(r4Var, (com.applovin.impl.mediation.h) null, maxError, -1L, -1L);
    }

    public static q4 a(r4 r4Var, com.applovin.impl.mediation.h hVar, MaxError maxError, long j, long j2) {
        if (r4Var != null) {
            return new q4(r4Var, hVar, null, maxError, j, j2);
        }
        throw new IllegalArgumentException("No spec specified");
    }

    public static q4 a(q4 q4Var) {
        return new q4(q4Var.f(), q4Var.e(), q4Var.c(), q4Var.f, q4Var.g, q4Var.d(), q4Var.a(), true);
    }

    public String a() {
        return this.f139c;
    }
}
