package k5;

import com.google.common.base.Optional;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {
        public final String a;
        public final C0018b b;
        public C0018b c;
        public boolean d;
        public boolean e;

        /* JADX INFO: compiled from: MoreObjects.java */
        public static final class a extends C0018b {
            public a() {
            }
        }

        /* JADX INFO: renamed from: k5.g$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreObjects.java */
        public static class C0018b {
            public String a;
            public Object b;
            public C0018b c;
        }

        public b(String str) {
            C0018b c0018b = new C0018b();
            this.b = c0018b;
            this.c = c0018b;
            this.d = false;
            this.e = false;
            this.a = (String) l.m(str);
        }

        public static boolean i(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof Optional) {
                return !((Optional) obj).isPresent();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public final C0018b c() {
            C0018b c0018b = new C0018b();
            this.c.c = c0018b;
            this.c = c0018b;
            return c0018b;
        }

        public final a f() {
            a aVar = new a();
            this.c.c = aVar;
            this.c = aVar;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0030 */
        /* JADX WARN: Code duplicated, block: B:14:0x0037 */
        /* JADX WARN: Code duplicated, block: B:16:0x0041 */
        /* JADX WARN: Code duplicated, block: B:19:0x005e */
        public String toString() {
            String str;
            boolean z = this.d;
            boolean z2 = this.e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.a);
            sb.append('{');
            String str2 = "";
            for (C0018b c0018b = this.b.c; c0018b != null; c0018b = c0018b.c) {
                Object obj = c0018b.b;
                if (c0018b instanceof a) {
                    sb.append(str2);
                    str = c0018b.a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null && obj.getClass().isArray()) {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                } else if (obj == null) {
                    if (!z) {
                        sb.append(str2);
                        str = c0018b.a;
                        if (str != null) {
                            sb.append(str);
                            sb.append('=');
                        }
                        if (obj == null) {
                            sb.append(obj);
                        } else {
                            sb.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z2 || !i(obj)) {
                    sb.append(str2);
                    str = c0018b.a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null) {
                        sb.append(obj);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        public b a(String str, int i) {
            return g(str, String.valueOf(i));
        }

        public b b(String str, Object obj) {
            return e(str, obj);
        }

        public final b d(Object obj) {
            c().b = obj;
            return this;
        }

        public final b e(String str, Object obj) {
            C0018b c0018bC = c();
            c0018bC.b = obj;
            c0018bC.a = (String) l.m(str);
            return this;
        }

        public final b g(String str, Object obj) {
            a aVarF = f();
            aVarF.b = obj;
            aVarF.a = (String) l.m(str);
            return this;
        }

        public b h(Object obj) {
            return d(obj);
        }
    }

    public static <T> T a(T t, T t2) {
        if (t != null) {
            return t;
        }
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
