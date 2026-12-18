package n;

import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Violation b;

    public /* synthetic */ b(String str, Violation violation) {
        this.a = str;
        this.b = violation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentStrictMode.b(this.a, this.b);
    }
}
