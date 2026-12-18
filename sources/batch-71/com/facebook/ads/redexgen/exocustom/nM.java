package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.6W;
import com.facebook.ads.redexgen.X.70;
import com.facebook.ads.redexgen.X.7D;
import com.facebook.ads.redexgen.X.7G;
import com.facebook.ads.redexgen.X.7m;
import com.facebook.ads.redexgen.X.9Y;
import com.facebook.ads.redexgen.X.Cr;
import com.facebook.ads.redexgen.X.or;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public interface nM extends 70 {
    void A5p();

    void A6D(7G r1, or[] orVarArr, Cr cr, long j, boolean z, boolean z2, long j2, long j3) throws 9Y;

    7D A75();

    6W A8L();

    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "D18870411: Adding start stall debug reason")
    hX A91();

    int A92();

    Cr A95();

    int A9F();

    boolean A9h();

    void AA1(int i, 7m r2);

    boolean AAE();

    boolean AAG();

    boolean AAV();

    void ABv() throws IOException;

    void AHn(long j, long j2) throws 9Y;

    void AHq(or[] orVarArr, Cr cr, long j, long j2) throws 9Y;

    void AI2(long j) throws 9Y;

    void AId();

    String getName();

    void start() throws 9Y;

    void stop();
}
