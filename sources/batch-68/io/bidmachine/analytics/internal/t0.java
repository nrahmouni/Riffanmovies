package io.bidmachine.analytics.internal;

import java.util.List;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class t0 implements Comparable<t0> {
    public static final a d = new a(null);
    private final int a;
    private final int b;
    private final int c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.a == t0Var.a && this.b == t0Var.b && this.c == t0Var.c;
    }

    public static final class a {
        private a() {
        }

        public final t0 a(String str) {
            Object obj;
            try {
                Result.a aVar = Result.Companion;
                if (fi.b0.k0(str)) {
                    return null;
                }
                List listK0 = fi.b0.K0(str, new String[]{"."}, false, 0, 6, null);
                if (listK0.isEmpty()) {
                    return null;
                }
                int size = listK0.size();
                int i = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                while (i < size && i <= 6) {
                    if (i == 0) {
                        i3 = Integer.parseInt((String) listK0.get(0));
                    } else if (i != 1) {
                        i5 = i != 2 ? (i5 * 100) + Integer.parseInt((String) listK0.get(i)) : Integer.parseInt((String) listK0.get(2));
                    } else {
                        i4 = Integer.parseInt((String) listK0.get(1));
                    }
                    i++;
                }
                obj = Result.constructor-impl(new t0(i3, i4, i5));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
            }
            return (t0) (Result.isFailure-impl(obj) ? null : obj);
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int compareTo(t0 t0Var) {
        int i = wh.p.i(this.a, t0Var.a);
        if (i != 0) {
            return i;
        }
        int i3 = wh.p.i(this.b, t0Var.b);
        return i3 != 0 ? i3 : wh.p.i(this.c, t0Var.c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        sb.append(this.b);
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }

    public t0(int i, int i3, int i4) {
        this.a = i;
        this.b = i3;
        this.c = i4;
    }
}
