package z6;

import android.media.MediaPlayer;
import com.inmobi.media.V6;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j3 implements MediaPlayer.OnVideoSizeChangedListener {
    public final /* synthetic */ V6 a;

    public /* synthetic */ j3(V6 v6) {
        this.a = v6;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        V6.a(this.a, mediaPlayer, i, i2);
    }
}
