package h7;

import android.view.View;
import com.jakewharton.rxbinding2.internal.Notification;
import fg.k;
import fg.r;

/* JADX INFO: compiled from: ViewClickObservable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b extends k<Object> {
    public final View a;

    /* JADX INFO: compiled from: ViewClickObservable.java */
    public static final class a extends gg.a implements View.OnClickListener {
        public final View a;
        public final r<? super Object> b;

        public void onDispose() {
            this.a.setOnClickListener(null);
        }

        public a(View view, r<? super Object> rVar) {
            this.a = view;
            this.b = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!isDisposed()) {
                this.b.onNext(Notification.INSTANCE);
            }
        }
    }

    public b(View view) {
        this.a = view;
    }

    @Override // fg.k
    public void subscribeActual(r<? super Object> rVar) {
        if (!g7.b.a(rVar)) {
            return;
        }
        a aVar = new a(this.a, rVar);
        rVar.onSubscribe(aVar);
        this.a.setOnClickListener(aVar);
    }
}
