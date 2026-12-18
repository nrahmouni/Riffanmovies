package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.lv;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class B7<K, V> extends lv<K, V>.Itr<Map.Entry<K, V>> {
    public final /* synthetic */ lv A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B7(final lv this$0) {
        super(this$0, null);
        this.A00 = this$0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final Map.Entry<K, V> A03(int entry) {
        return new B5(this.A00, entry);
    }
}
