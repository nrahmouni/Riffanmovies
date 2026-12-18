package androidx.constraintlayout.motion.widget;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ ViewTransition a;
    public final /* synthetic */ View[] b;

    public /* synthetic */ a(ViewTransition viewTransition, View[] viewArr) {
        this.a = viewTransition;
        this.b = viewArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewTransition.a(this.a, this.b);
    }
}
