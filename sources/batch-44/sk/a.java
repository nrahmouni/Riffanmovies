package sk;

import java.io.IOException;
import javax.servlet.DispatcherType;
import org.eclipse.jetty.http.PathMap;
import tk.p;
import uk.e;

/* JADX INFO: compiled from: FilterMapping.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a implements e {
    public int a = 0;
    public String b;
    public transient org.eclipse.jetty.servlet.a c;
    public String[] d;
    public String[] e;

    /* JADX INFO: renamed from: sk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FilterMapping.java */
    public static /* synthetic */ class C0028a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DispatcherType.values().length];
            a = iArr;
            try {
                iArr[DispatcherType.REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DispatcherType.ASYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DispatcherType.FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[DispatcherType.INCLUDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[DispatcherType.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static int c(DispatcherType dispatcherType) {
        int i = C0028a.a[dispatcherType.ordinal()];
        if (i == 1) {
            return 1;
        }
        int i2 = 2;
        if (i == 2) {
            return 16;
        }
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                if (i == 5) {
                    return 8;
                }
                throw new IllegalArgumentException(dispatcherType.toString());
            }
        }
        return i2;
    }

    public boolean a(int i) {
        int i2 = this.a;
        if (i2 == 0) {
            return i == 1 || (i == 16 && this.c.r0());
        }
        return (i & i2) != 0;
    }

    public org.eclipse.jetty.servlet.a d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }

    public String[] f() {
        return this.d;
    }

    public String[] g() {
        return this.e;
    }

    public void h(org.eclipse.jetty.servlet.a aVar) {
        this.c = aVar;
        i(aVar.getName());
    }

    public void i(String str) {
        this.b = str;
    }

    public String toString() {
        return p.a(this.d) + "/" + p.a(this.e) + "==" + this.a + "=>" + this.b;
    }

    public boolean b(String str, int i) {
        if (a(i)) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.d;
                if (i2 >= strArr.length) {
                    break;
                }
                String str2 = strArr[i2];
                if (str2 != null && PathMap.match(str2, str, true)) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // uk.e
    public void z(Appendable appendable, String str) throws IOException {
        appendable.append(String.valueOf(this)).append("\n");
    }
}
