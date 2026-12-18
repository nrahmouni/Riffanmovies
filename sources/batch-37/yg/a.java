package yg;

import fg.r;
import io.reactivex.internal.util.NotificationLite;
import lg.q;

/* JADX INFO: compiled from: AppendOnlyLinkedArrayList.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a<T> {
    public final int a;
    public final Object[] b;
    public Object[] c;
    public int d;

    /* JADX INFO: renamed from: yg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppendOnlyLinkedArrayList.java */
    public interface InterfaceC0047a<T> extends q<T> {
        boolean test(T t3);
    }

    public <U> boolean a(r<? super U> rVar) {
        Object[] objArr = this.b;
        int i = this.a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr2 = objArr[i2];
                if (objArr2 == null) {
                    break;
                }
                if (NotificationLite.acceptFull(objArr2, rVar)) {
                    return true;
                }
            }
            objArr = objArr[i];
        }
    }

    public <U> boolean b(mm.b<? super U> bVar) {
        Object[] objArr = this.b;
        int i = this.a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr2 = objArr[i2];
                if (objArr2 == null) {
                    break;
                }
                if (NotificationLite.acceptFull(objArr2, bVar)) {
                    return true;
                }
            }
            objArr = objArr[i];
        }
    }

    public void c(T t3) {
        int i = this.a;
        int i2 = this.d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.c[i] = objArr;
            this.c = objArr;
            i2 = 0;
        }
        this.c[i2] = t3;
        this.d = i2 + 1;
    }

    public void d(InterfaceC0047a<? super T> interfaceC0047a) {
        int i = this.a;
        for (Object[] objArr = this.b; objArr != null; objArr = (Object[]) objArr[i]) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null) {
                    break;
                } else {
                    if (interfaceC0047a.test(obj)) {
                        return;
                    }
                }
            }
        }
    }

    public void e(T t3) {
        this.b[0] = t3;
    }

    public a(int i) {
        this.a = i;
        Object[] objArr = new Object[i + 1];
        this.b = objArr;
        this.c = objArr;
    }
}
