package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.oF;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: Add missing generic type declarations: [K0] */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AZ<K0> extends oF<K0> {
    public final /* synthetic */ Comparator A00;

    public AZ(final Comparator val$comparator) {
        this.A00 = val$comparator;
    }

    public final <K extends K0, V> Map<K, Collection<V>> A04() {
        return new TreeMap(this.A00);
    }
}
