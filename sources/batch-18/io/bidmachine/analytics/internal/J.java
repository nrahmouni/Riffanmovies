package io.bidmachine.analytics.internal;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class J {
    private static final a d = new a(null);
    private final int a;
    private final Map<String, L> b;
    private final Object c;

    public J() {
        this(0, 1, null);
    }

    private final L a() {
        int i = this.a;
        return new L(i / 2, i);
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public J(int i) {
        this.a = i;
        this.b = new LinkedHashMap();
        this.c = new Object();
    }

    public final InputStream a(String str) {
        Object obj;
        synchronized (this.c) {
            try {
                Result.a aVar = Result.Companion;
                L lRemove = this.b.remove(str);
                obj = Result.constructor-impl(new ByteArrayInputStream(lRemove != null ? M.a(lRemove) : null));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
            }
        }
        return (InputStream) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final String b(String str) {
        Object obj;
        Long lA;
        synchronized (this.c) {
            try {
                Result.a aVar = Result.Companion;
                L l = this.b.get(str);
                obj = Result.constructor-impl((l == null || (lA = l.a()) == null) ? null : lA.toString());
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
            }
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    public /* synthetic */ J(int i, int i2, wh.i iVar) {
        this((i2 & 1) != 0 ? 2097152 : i);
    }

    public final void a(String str, String str2) {
        synchronized (this.c) {
            try {
                Result.a aVar = Result.Companion;
                Map<String, L> map = this.b;
                L lA = map.get(str);
                if (lA == null) {
                    lA = a();
                    map.put(str, lA);
                }
                lA.a(str2);
                Result.constructor-impl(ih.s.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th));
            }
        }
    }
}
