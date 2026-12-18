package com.inmobi.media;

import com.google.android.material.internal.StaticLayoutBuilderCompat;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class G extends Lambda implements vh.a {
    public final /* synthetic */ I a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(I i) {
        super(0);
        this.a = i;
    }

    public final Object invoke() {
        ScheduledFuture scheduledFuture = this.a.j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        Pd pd = this.a.k;
        if (pd != null) {
            pd.a();
        }
        I i = this.a;
        i.k = null;
        i.j = null;
        i.a(new n4(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, null, null));
        return ih.s.a;
    }
}
