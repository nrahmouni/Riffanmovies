package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.jB;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C00301f<T> extends BI<T> {
    public final /* synthetic */ jB A00;
    public final /* synthetic */ Iterator A01;

    public C00301f(final Iterator val$unfiltered, final jB val$retainIfTrue) {
        this.A01 = val$unfiltered;
        this.A00 = val$retainIfTrue;
    }

    @Override // com.facebook.video.heroplayer.exocustom.BI
    @CheckForNull
    public final T A02() {
        while (this.A01.hasNext()) {
            T t = (T) this.A01.next();
            if (this.A00.A44(t)) {
                return t;
            }
        }
        return A01();
    }
}
