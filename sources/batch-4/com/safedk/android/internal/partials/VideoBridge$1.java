package com.safedk.android.internal.partials;

import com.fyber.inneractive.sdk.external.VideoContentListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class VideoBridge$1 implements Runnable {
    final /* synthetic */ VideoContentListener a;

    VideoBridge$1(VideoContentListener videoContentListener) {
        this.a = videoContentListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        VideoBridge.a(this.a);
    }
}
