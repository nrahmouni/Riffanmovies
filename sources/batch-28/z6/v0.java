package z6;

import android.media.MediaPlayer;
import com.inmobi.media.L8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class v0 implements MediaPlayer.OnInfoListener {
    public final /* synthetic */ L8 a;

    public /* synthetic */ v0(L8 l10) {
        this.a = l10;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        return L8.b(this.a, mediaPlayer, i, i2);
    }
}
