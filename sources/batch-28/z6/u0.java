package z6;

import android.media.MediaPlayer;
import com.inmobi.media.L8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class u0 implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ L8 a;

    public /* synthetic */ u0(L8 l10) {
        this.a = l10;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        L8.a(this.a, mediaPlayer);
    }
}
