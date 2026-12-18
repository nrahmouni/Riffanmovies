package e;

import android.app.Activity;
import com.yk.e.object.WorldNativeImgParams;
import com.yk.e.object.WorldNativeLyParams;
import com.yk.e.object.WorldNativeTagParams;
import com.yk.e.object.WorldNativeTvParams;

/* JADX INFO: compiled from: BaseWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class q extends j.f {
    public int A;
    public int B;
    public WorldNativeTvParams C;
    public WorldNativeTvParams D;
    public WorldNativeTvParams E;
    public WorldNativeImgParams F;
    public WorldNativeLyParams G;
    public WorldNativeLyParams H;
    public WorldNativeLyParams I;
    public WorldNativeTagParams J;

    public abstract void O(Activity activity, j.n.a aVar);

    public final void L(int i2) {
        this.A = i2;
    }

    public final void M(WorldNativeLyParams worldNativeLyParams) {
        this.I = worldNativeLyParams;
    }

    public final void N(WorldNativeTvParams worldNativeTvParams) {
        this.C = worldNativeTvParams;
    }

    public final void P(WorldNativeImgParams worldNativeImgParams) {
        this.F = worldNativeImgParams;
    }

    public final void Q(WorldNativeLyParams worldNativeLyParams) {
        this.H = worldNativeLyParams;
    }

    public final void R(WorldNativeTagParams worldNativeTagParams) {
        this.J = worldNativeTagParams;
    }

    public final void S(WorldNativeTvParams worldNativeTvParams) {
        this.E = worldNativeTvParams;
    }

    public final void T(int i2) {
        this.B = i2;
    }

    public final void U(WorldNativeLyParams worldNativeLyParams) {
        this.G = worldNativeLyParams;
    }

    public final void V(WorldNativeTvParams worldNativeTvParams) {
        this.D = worldNativeTvParams;
    }
}
