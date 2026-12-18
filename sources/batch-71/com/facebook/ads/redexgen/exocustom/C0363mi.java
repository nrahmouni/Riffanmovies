package com.facebook.ads.redexgen.exocustom;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.facebook.ads.redexgen.X.Aw;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0363mi implements Aw {
    public MediaCodecInfo[] A00;
    public final int A01;

    public C0363mi(boolean z, boolean z2) {
        int i;
        if (z || z2) {
            i = 1;
        } else {
            i = 0;
        }
        this.A01 = i;
    }

    @EnsuresNonNull({"mediaCodecInfos"})
    private void A00() {
        if (this.A00 == null) {
            this.A00 = new MediaCodecList(this.A01).getCodecInfos();
        }
    }

    public final int A7H() {
        A00();
        return this.A00.length;
    }

    public final MediaCodecInfo A7I(int i) {
        A00();
        return this.A00[i];
    }

    public final boolean AAI(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    public final boolean AAJ(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final boolean AIK() {
        return true;
    }
}
