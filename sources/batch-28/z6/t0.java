package z6;

import android.media.MediaPlayer;
import com.inmobi.media.L8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class t0 implements MediaPlayer.OnVideoSizeChangedListener {
    public final /* synthetic */ L8 a;

    public /* synthetic */ t0(L8 l10) {
        this.a = l10;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        L8.c(this.a, mediaPlayer, i, i2);
    }
}
