package io.bidmachine.rendering.internal;

import android.content.Context;
import io.bidmachine.ads.networks.gam_dynamic.GAMConfig;
import io.bidmachine.rendering.model.Background;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class a0 {
    public static final z a(Background background, Context context, io.bidmachine.rendering.internal.repository.a aVar) {
        wh.p.g(background, "<this>");
        wh.p.g(context, GAMConfig.KEY_CONTEXT);
        wh.p.g(aVar, "repository");
        return new z(context, aVar, background);
    }
}
