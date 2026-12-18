package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.20;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public interface lN extends 20 {
    void A3z(int i) throws IOException;

    boolean A40(int i, boolean z) throws IOException;

    long A8G();

    long A8a();

    long A8f();

    @MetaExoPlayerCustomization("Added API for MP4 extractor")
    Uri A9H();

    int AG8(byte[] bArr, int i, int i2) throws IOException;

    void AG9(byte[] bArr, int i, int i2) throws IOException;

    boolean AGA(byte[] bArr, int i, int i2, boolean z) throws IOException;

    boolean AGh(byte[] bArr, int i, int i2, boolean z) throws IOException;

    void AI1();

    int AJG(int i) throws IOException;

    void AJJ(int i) throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;

    void readFully(byte[] bArr, int i, int i2) throws IOException;
}
