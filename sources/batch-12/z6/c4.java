package z6;

import android.view.ViewTreeObserver;
import com.inmobi.ads.WatermarkData;
import com.inmobi.media.Ya;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c4 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ Ya a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ WatermarkData c;

    public /* synthetic */ c4(Ya ya, byte[] bArr, WatermarkData watermarkData) {
        this.a = ya;
        this.b = bArr;
        this.c = watermarkData;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Ya.a(this.a, this.b, this.c);
    }
}
