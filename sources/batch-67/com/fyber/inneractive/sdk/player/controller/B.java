package com.fyber.inneractive.sdk.player.controller;

import android.view.Surface;
import com.fyber.inneractive.sdk.player.exoplayer2.decoder.DecoderCounters;
import com.fyber.inneractive.sdk.player.exoplayer2.video.VideoRendererEventListener;
import com.fyber.inneractive.sdk.util.IAlog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class B implements VideoRendererEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f129a;
    public boolean b = false;

    public final String a() {
        C0007f c0007f = (C0007f) this.f129a.get();
        return c0007f == null ? B.class.getName() : IAlog.a(c0007f);
    }

    public final void onDroppedFrames(int i, long j) {
    }

    public final void onRenderedFirstFrame(Surface surface) {
    }

    public final void onVideoDecoderInitialized(String str, long j, long j2) {
    }

    public final void onVideoDisabled(DecoderCounters decoderCounters) {
    }

    public final void onVideoEnabled(DecoderCounters decoderCounters) {
    }

    public final void onVideoInputFormatChanged(com.fyber.inneractive.sdk.player.exoplayer2.o oVar) {
    }

    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        C0007f c0007f = (C0007f) this.f129a.get();
        if (c0007f != null) {
            c0007f.t = i;
            c0007f.u = i2;
        }
    }

    public B(C0007f c0007f) {
        this.f129a = new WeakReference(c0007f);
    }

    public final void a(int i, boolean z) {
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar;
        IAlog.a("%sonPlayerStateChanged called with pwr = %s state = %d", new Object[]{a(), Boolean.valueOf(z), Integer.valueOf(i)});
        C0007f c0007f = (C0007f) this.f129a.get();
        if (c0007f == null || (gVar = c0007f.s) == null || c0007f.z) {
            return;
        }
        if (i != 3) {
            if (i == 2) {
                if (c0007f.e == com.fyber.inneractive.sdk.player.enums.b.Playing) {
                    c0007f.a(com.fyber.inneractive.sdk.player.enums.b.Buffering);
                    return;
                }
                return;
            } else {
                if (i == 4) {
                    c0007f.a(com.fyber.inneractive.sdk.player.enums.b.Completed);
                    return;
                }
                return;
            }
        }
        if (!z) {
            if (c0007f.e == com.fyber.inneractive.sdk.player.enums.b.Preparing) {
                com.fyber.inneractive.sdk.player.exoplayer2.trackselection.h hVar = gVar.o;
                if (hVar != null && hVar.a > 0) {
                    com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b bVar = hVar.b[0];
                    com.fyber.inneractive.sdk.player.exoplayer2.o oVar = bVar == null ? null : bVar.d[bVar.a()];
                    if (oVar != null) {
                        int i2 = oVar.j;
                        int i3 = oVar.k;
                        c0007f.t = i2;
                        c0007f.u = i3;
                    }
                }
                this.b = true;
                c0007f.a(com.fyber.inneractive.sdk.player.enums.b.Prepared);
                return;
            }
            return;
        }
        c0007f.a(com.fyber.inneractive.sdk.player.enums.b.Playing);
    }
}
