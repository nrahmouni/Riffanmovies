package com.ironsource;

import android.app.Activity;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface rd {

    public static final class a {
        private final c a;

        public a(c cVar) {
            wh.p.g(cVar, "strategyType");
            this.a = cVar;
        }

        public static /* synthetic */ a a(a aVar, c cVar, int i, Object obj) {
            if ((i & 1) != 0) {
                cVar = aVar.a;
            }
            return aVar.a(cVar);
        }

        public final a a(c cVar) {
            wh.p.g(cVar, "strategyType");
            return new a(cVar);
        }

        public final c a() {
            return this.a;
        }

        public final c b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Config(strategyType=" + this.a + ')';
        }
    }

    public static final class b {

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.SINGLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.PROGRESSIVE_ON_SHOW_SUCCESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.PROGRESSIVE_ON_LOAD_SUCCESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public final rd a(m1 m1Var, a aVar, nd ndVar, pd pdVar, qd qdVar) {
            wh.p.g(m1Var, "adTools");
            wh.p.g(aVar, "config");
            wh.p.g(ndVar, "fullscreenAdUnitFactory");
            wh.p.g(pdVar, "fullscreenAdUnitListener");
            wh.p.g(qdVar, "listener");
            int i = a.a[aVar.b().ordinal()];
            if (i == 1) {
                return new fe(m1Var, aVar, ndVar, pdVar, qdVar);
            }
            if (i == 2) {
                return new yd(m1Var, ndVar, pdVar, qdVar);
            }
            if (i == 3) {
                return new sd(m1Var, ndVar, pdVar, qdVar);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public enum c {
        SINGLE("Single"),
        PROGRESSIVE_ON_SHOW_SUCCESS("OnShowSuccess"),
        PROGRESSIVE_ON_LOAD_SUCCESS("OnLoadSuccess");

        private final String a;

        c(String str) {
            this.a = str;
        }

        public final String b() {
            return this.a;
        }
    }

    void a(Activity activity);

    void loadAd();
}
