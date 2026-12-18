package ie;

import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.exoplayer.offline.DownloadHelper;
import io.bidmachine.media3.exoplayer.text.TextOutput;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements TextOutput {
    public final void onCues(CueGroup cueGroup) {
        DownloadHelper.b(cueGroup);
    }
}
