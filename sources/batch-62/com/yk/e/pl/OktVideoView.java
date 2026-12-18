package com.yk.e.pl;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import xyz.doikki.videoplayer.player.BaseVideoView;
import xyz.doikki.videoplayer.player.VideoView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class OktVideoView extends VideoView {
    public OktVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OktVideoView(@NonNull Context context) {
        super(context);
    }

    public void play4PreLoad() {
        xyz.doikki.videoplayer.player.a aVar = ((BaseVideoView) this).mMediaPlayer;
        if (aVar != null) {
            aVar.start();
        }
    }
}
