package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Kr;
import com.facebook.ads.redexgen.X.Ks;
import com.facebook.ads.redexgen.X.LA;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class jQ implements Ks<File> {
    public final Kr<File> A3p(File file, LA la) {
        if (file.exists()) {
            return new Kr<>(true, file);
        }
        return new Kr<>(false, null);
    }

    public final void A55(File file, LA la) {
    }
}
