package io.bidmachine.rendering.internal.animation;

import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.util.Tag;
import java.util.Map;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d {
    public static final d a = new d();

    private d() {
    }

    public static final a a(AdElementParams adElementParams, boolean z) {
        p.g(adElementParams, "params");
        return a.a(new Tag("AdElementAnimator (" + adElementParams.getName() + ')'), adElementParams.getAnimationParams(), new j(adElementParams, z));
    }

    public static final a a(AdPhaseParams adPhaseParams) {
        p.g(adPhaseParams, "params");
        return a.a(new Tag("AdPhaseAnimator"), adPhaseParams.getAnimationParams(), new k(adPhaseParams));
    }

    private final a a(Tag tag, Map map, f fVar) {
        return new a(tag, new h(map), fVar);
    }
}
