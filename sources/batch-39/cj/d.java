package cj;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.ImageHandler;

/* JADX INFO: compiled from: MainFloatView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d implements ImageHandler.IImageHandlerCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ c b;

    public d(c cVar, Activity activity) {
        this.b = cVar;
        this.a = activity;
    }

    public final void onFailed(String str) {
        this.b.m("load img failed, msg = " + str);
    }

    public final void onSuccess(Drawable drawable) {
        CoreUtils.addCacheImgAdsID(this.a, ((j.d) this.b).i);
        this.b.G();
    }
}
