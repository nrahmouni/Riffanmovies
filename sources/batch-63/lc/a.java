package lc;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.vungle.ads.internal.platform.AndroidPlatform;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements OnSuccessListener {
    public final /* synthetic */ AndroidPlatform a;

    public /* synthetic */ a(AndroidPlatform androidPlatform) {
        this.a = androidPlatform;
    }

    public final void onSuccess(Object obj) {
        AndroidPlatform.a(this.a, (AppSetIdInfo) obj);
    }
}
