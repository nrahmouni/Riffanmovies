package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.pV;
import com.google.common.collect.ParametricNullness;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0250Ag<K, V> extends pV<Map.Entry<K, V>, K> {
    public C0250Ag(Iterator backingIterator) {
        super(backingIterator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ParametricNullness
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final K A01(Map.Entry<K, V> entry) {
        return entry.getKey();
    }
}
