package androidx.fragment.app;

import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.util.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class h implements Consumer {
    public final /* synthetic */ FragmentManager a;

    public /* synthetic */ h(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    public final void accept(Object obj) {
        FragmentManager.c(this.a, (MultiWindowModeChangedInfo) obj);
    }
}
