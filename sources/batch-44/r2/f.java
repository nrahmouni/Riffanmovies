package r2;

import com.fyber.inneractive.sdk.external.InneractiveAdManager;

/* JADX INFO: compiled from: FyberSdkWrapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f {
    public static final f a = new f();
    public static g b = new a();

    /* JADX INFO: compiled from: FyberSdkWrapper.kt */
    public static final class a implements g {
        @Override // r2.g
        public boolean isInitialized() {
            return InneractiveAdManager.wasInitialized();
        }
    }

    public static final g a() {
        return b;
    }
}
