package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k8 {
    private final boolean a;
    private final m8 b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m8.values().length];
            try {
                iArr[m8.Delivery.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m8.Pacing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m8.ShowCount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public k8(boolean z, m8 m8Var) {
        this.a = z;
        this.b = m8Var;
    }

    public /* synthetic */ k8(boolean z, m8 m8Var, int i, wh.i iVar) {
        this(z, (i & 2) != 0 ? null : m8Var);
    }

    public static /* synthetic */ k8 a(k8 k8Var, boolean z, m8 m8Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = k8Var.a;
        }
        if ((i & 2) != 0) {
            m8Var = k8Var.b;
        }
        return k8Var.a(z, m8Var);
    }

    public final k8 a(boolean z, m8 m8Var) {
        return new k8(z, m8Var);
    }

    public final boolean a() {
        return this.a;
    }

    public final m8 b() {
        return this.b;
    }

    public final m8 c() {
        return this.b;
    }

    public final boolean d() {
        return this.a;
    }

    public final String e() {
        m8 m8Var = this.b;
        int i = m8Var == null ? -1 : a.a[m8Var.ordinal()];
        if (i == 1) {
            return "Placement delivery is false";
        }
        if (i == 2) {
            return "In pacing mode";
        }
        if (i != 3) {
            return null;
        }
        return "Max ad cap reached";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k8)) {
            return false;
        }
        k8 k8Var = (k8) obj;
        return this.a == k8Var.a && this.b == k8Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        m8 m8Var = this.b;
        return i + (m8Var == null ? 0 : m8Var.hashCode());
    }

    public String toString() {
        return "CappingStatus(isCapped=" + this.a + " reason=" + this.b + ')';
    }
}
