package com.ironsource.adqualitysdk.sdk.i;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class hz {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private a f16;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private hy f17;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private hq f18;

    public static class a {

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private Object f21;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private int f27;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private Class f28;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private Class f29;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private List<String> f30;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private Class f31;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private int f26 = -1;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private int f23 = -1;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private int f25 = -1;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private int f22 = -1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private int f24 = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private int f20 = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        private boolean f19 = true;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f27 != aVar.f27 || this.f26 != aVar.f26 || this.f23 != aVar.f23 || this.f25 != aVar.f25 || this.f22 != aVar.f22 || this.f24 != aVar.f24 || this.f20 != aVar.f20 || this.f19 != aVar.f19) {
                    return false;
                }
                Class cls = this.f28;
                if (cls == null ? aVar.f28 != null : !cls.equals(aVar.f28)) {
                    return false;
                }
                Class cls2 = this.f29;
                if (cls2 == null ? aVar.f29 != null : !cls2.equals(aVar.f29)) {
                    return false;
                }
                Class cls3 = this.f31;
                if (cls3 == null ? aVar.f31 != null : !cls3.equals(aVar.f31)) {
                    return false;
                }
                List<String> list = this.f30;
                if (list == null ? aVar.f30 != null : !list.equals(aVar.f30)) {
                    return false;
                }
                Object obj2 = this.f21;
                Object obj3 = aVar.f21;
                if (obj2 != null) {
                    return obj2.equals(obj3);
                }
                if (obj3 == null) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Class cls = this.f28;
            int iHashCode = (cls != null ? cls.hashCode() : 0) * 31;
            Class cls2 = this.f29;
            int iHashCode2 = (iHashCode + (cls2 != null ? cls2.hashCode() : 0)) * 31;
            Class cls3 = this.f31;
            int iHashCode3 = (iHashCode2 + (cls3 != null ? cls3.hashCode() : 0)) * 31;
            List<String> list = this.f30;
            int iHashCode4 = (((((((((((((((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.f27) * 31) + this.f26) * 31) + this.f23) * 31) + this.f25) * 31) + this.f22) * 31) + this.f24) * 31) + this.f20) * 31) + (this.f19 ? 1 : 0)) * 31;
            Object obj = this.f21;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private hz f32 = new hz((byte) 0);

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final d m63(int i) {
            this.f32.f16.f25 = i;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final d m65(int i) {
            this.f32.f16.f26 = i;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final d m68(int i) {
            this.f32.f16.f22 = i;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final d m71(int i) {
            this.f32.f16.f23 = i;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final d m73(int i) {
            this.f32.f16.f20 = i;
            return this;
        }

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        public final d m62(int i) {
            this.f32.f16.f24 = i;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final d m64(boolean z) {
            this.f32.f16.f19 = z;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final d m66(Object obj) {
            this.f32.f16.f21 = obj;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final hz m70(hy hyVar, hq hqVar, List<String> list, int i) {
            this.f32.f17 = hyVar;
            this.f32.f18 = hqVar;
            this.f32.f16.f30 = list;
            this.f32.f16.f27 = i;
            this.f32.f16.f29 = hyVar.getClass();
            this.f32.f16.f31 = hqVar != null ? hqVar.getClass() : null;
            return this.f32;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final d m72(boolean z) {
            this.f32.f16.f23 = z ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final hz m75(hy hyVar, List<String> list, int i) {
            return m70(hyVar, null, list, i);
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final d m67(boolean z) {
            this.f32.f16.f24 = z ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final d m74(boolean z) {
            this.f32.f16.f22 = z ? -1 : Integer.MAX_VALUE;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final d m69(boolean z) {
            this.f32.f16.f20 = z ? -1 : Integer.MAX_VALUE;
            return this;
        }
    }

    public /* synthetic */ hz(byte b) {
        this();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean m26(int i, int i2) {
        return i >= i2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final int m31() {
        return this.f16.f27;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m35(int i) {
        return m26(i, this.f16.f20);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final List<String> m38() {
        return this.f16.f30;
    }

    private hz() {
        this.f16 = new a();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final hy m30() {
        return this.f17;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean m32(int i) {
        return m26(i, this.f16.f24);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m34() {
        return this.f16.f19;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m39(int i) {
        return m26(i, this.f16.f22);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final int m29(int i) {
        if (m26(i, this.f16.f23)) {
            return this.f16.f25;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final a m33(Class cls) {
        this.f16.f28 = cls;
        return this.f16;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final hq m36() {
        return this.f18;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m37(int i) {
        return m26(i, this.f16.f26);
    }
}
