package androidx.fragment.app;

import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.util.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class i implements Consumer {
    public final /* synthetic */ FragmentManager a;

    public /* synthetic */ i(FragmentManager fragmentManager) {
        this.a = fragmentManager;
    }

    public final void accept(Object obj) {
        FragmentManager.b(this.a, (PictureInPictureModeChangedInfo) obj);
    }
}
