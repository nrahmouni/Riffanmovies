package com.mbridge.msdk.dycreator.baseview.videoview;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class MBVideoView$1 implements Runnable {
    public final /* synthetic */ MBVideoView a;

    @Override // java.lang.Runnable
    public void run() {
        if (MBVideoView.a(this.a) != null) {
            MBVideoView.a(this.a).onBufferingFail("Buffering timeout");
        }
    }
}
