package y;

import com.android.cast.dlna.dmr.RenderState;

/* JADX INFO: compiled from: RenderControl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface a {
    long getCurrentPosition();

    long getDuration();

    RenderState getState();

    void stop();
}
