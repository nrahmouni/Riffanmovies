package z6;

import android.media.AudioManager;
import com.inmobi.media.F7;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class w implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ F7 a;

    public /* synthetic */ w(F7 f7) {
        this.a = f7;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        F7.a(this.a, i);
    }
}
