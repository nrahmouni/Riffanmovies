package androidx.core.content.res;

import android.graphics.Typeface;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ResourcesCompat.FontCallback f54a;
    public final /* synthetic */ Typeface b;

    public /* synthetic */ b(ResourcesCompat.FontCallback fontCallback, Typeface typeface) {
        this.f54a = fontCallback;
        this.b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ResourcesCompat.FontCallback.b(this.f54a, this.b);
    }
}
