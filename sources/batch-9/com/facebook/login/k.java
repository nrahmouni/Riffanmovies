package com.facebook.login;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: LoginConfiguration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k {
    public static final a d = new a(null);
    public final Set<String> a;
    public final String b;
    public final String c;

    /* JADX INFO: compiled from: LoginConfiguration.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ k(Collection collection, String str, int i, wh.i iVar) {
        if ((i & 2) != 0) {
            str = UUID.randomUUID().toString();
            wh.p.f(str, "randomUUID().toString()");
        }
        this(collection, str);
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final Set<String> c() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(Collection<String> collection, String str) {
        this(collection, str, s.c());
        wh.p.g(str, "nonce");
    }

    public k(Collection<String> collection, String str, String str2) {
        wh.p.g(str, "nonce");
        wh.p.g(str2, "codeVerifier");
        if (r.a(str) && s.d(str2)) {
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add("openid");
            Set<String> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            wh.p.f(setUnmodifiableSet, "unmodifiableSet(permissions)");
            this.a = setUnmodifiableSet;
            this.b = str;
            this.c = str2;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
