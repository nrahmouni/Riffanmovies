package androidx.transition;

import android.os.IBinder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class WindowIdApi14 implements WindowIdImpl {
    private final IBinder mToken;

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi14) && ((WindowIdApi14) obj).mToken.equals(this.mToken);
    }

    public int hashCode() {
        return this.mToken.hashCode();
    }

    public WindowIdApi14(IBinder iBinder) {
        this.mToken = iBinder;
    }
}
