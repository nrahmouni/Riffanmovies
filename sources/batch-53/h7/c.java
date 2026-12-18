package h7;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import fg.k;
import fg.r;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ViewLongClickObservable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c extends k<Object> {
    public final View a;
    public final Callable<Boolean> b;

    /* JADX INFO: compiled from: ViewLongClickObservable.java */
    public static final class a extends gg.a implements View.OnLongClickListener {
        public final View a;
        public final r<? super Object> b;
        public final Callable<Boolean> c;

        public void onDispose() {
            this.a.setOnLongClickListener(null);
        }

        public a(View view, Callable<Boolean> callable, r<? super Object> rVar) {
            this.a = view;
            this.b = rVar;
            this.c = callable;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (!isDisposed()) {
                try {
                    if (this.c.call().booleanValue()) {
                        this.b.onNext(Notification.INSTANCE);
                        return true;
                    }
                    return false;
                } catch (Exception e2) {
                    this.b.onError(e2);
                    dispose();
                    return false;
                }
            }
            return false;
        }
    }

    public c(View view, Callable<Boolean> callable) {
        this.a = view;
        this.b = callable;
    }

    @Override // fg.k
    public void subscribeActual(r<? super Object> rVar) {
        if (!g7.b.a(rVar)) {
            return;
        }
        a aVar = new a(this.a, this.b, rVar);
        rVar.onSubscribe(aVar);
        this.a.setOnLongClickListener(aVar);
    }
}
