package bk;

import androidx.databinding.ObservableList;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: AdapterReferenceCollector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    public static final ReferenceQueue<Object> a = new ReferenceQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f22b;

    /* JADX INFO: compiled from: AdapterReferenceCollector.java */
    public static class b<T, A extends bk.b<T>> extends WeakReference<A> {
        public final ObservableList<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ObservableList.OnListChangedCallback f23b;

        public b(A a, ObservableList<T> observableList, ObservableList.OnListChangedCallback onListChangedCallback) {
            super(a, a.a);
            this.a = observableList;
            this.f23b = onListChangedCallback;
        }

        public void a() {
            this.a.removeOnListChangedCallback(this.f23b);
        }
    }

    /* JADX INFO: compiled from: AdapterReferenceCollector.java */
    public static class c extends Thread {
        public c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Reference<? extends Object> referenceRemove = a.a.remove();
                    if (referenceRemove instanceof b) {
                        ((b) referenceRemove).a();
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    public static <T, A extends bk.b<T>> WeakReference<A> a(A a3, ObservableList<T> observableList, ObservableList.OnListChangedCallback onListChangedCallback) {
        c cVar = f22b;
        if (cVar == null || !cVar.isAlive()) {
            c cVar2 = new c();
            f22b = cVar2;
            cVar2.start();
        }
        return new b(a3, observableList, onListChangedCallback);
    }
}
