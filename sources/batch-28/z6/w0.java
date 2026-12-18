package z6;

import android.media.MediaPlayer;
import com.inmobi.media.L8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class w0 implements MediaPlayer.OnBufferingUpdateListener {
    public final /* synthetic */ L8 a;

    public /* synthetic */ w0(L8 l10) {
        this.a = l10;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        L8.a(this.a, mediaPlayer, i);
    }
}
