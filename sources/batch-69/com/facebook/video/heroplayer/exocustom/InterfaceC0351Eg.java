package com.facebook.video.heroplayer.exocustom;

import com.facebook.video.heroplayer.exocustom.InterfaceC0354Ej;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public interface InterfaceC0351Eg<T extends InterfaceC0354Ej> {
    void ADx(T t, long j, long j2, boolean z);

    void ADz(T t, long j, long j2);

    C0352Eh AE0(T t, long j, long j2, IOException iOException, int i);

    @MetaExoPlayerCustomization(type = {"MERGED"}, value = "For Media3 Migration Backward Compatibility")
    void AE3(T t, long j, long j2, int i);
}
