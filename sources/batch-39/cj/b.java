package cj;

import android.app.Activity;
import com.yk.e.callBack.MainFloatViewCallback;
import com.yk.e.object.AdInfo;
import j.f;

/* JADX INFO: compiled from: BaseFloatView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class b extends f {
    public Activity A;
    public MainFloatViewCallback B;
    public boolean C = false;
    public float D = 1.0f;
    public float E = 0.5f;
    public int F = 80;

    public final void L(AdInfo adInfo) {
        MainFloatViewCallback mainFloatViewCallback;
        if (this.C || (mainFloatViewCallback = this.B) == null) {
            return;
        }
        mainFloatViewCallback.onAdShow(adInfo);
    }

    public final void M() {
        MainFloatViewCallback mainFloatViewCallback;
        if (this.C || (mainFloatViewCallback = this.B) == null) {
            return;
        }
        mainFloatViewCallback.onAdClose();
    }
}
