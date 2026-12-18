package androidx.fragment.app;

import android.content.res.Configuration;
import androidx.core.util.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class b implements Consumer {
    public final /* synthetic */ FragmentActivity a;

    public /* synthetic */ b(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final void accept(Object obj) {
        FragmentActivity.e(this.a, (Configuration) obj);
    }
}
