package io.bidmachine.rendering.model;

import io.bidmachine.rendering.internal.i;
import io.bidmachine.util.UtilsKt;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AdParams {
    private final CacheType a;
    private final Queue b;
    private final VisibilityParams c;
    private final AdPhaseParams d;
    private final Orientation e;
    private final Background f;
    private final Map g;

    public static final class Builder {
        private final Queue a = new LinkedList();
        private final Map b = new HashMap();
        private CacheType c;
        private AdPhaseParams d;
        private VisibilityParams e;
        private Orientation f;
        private Background g;

        public final Builder addAdPhaseParams(AdPhaseParams adPhaseParams) {
            p.g(adPhaseParams, "adPhaseParams");
            this.a.add(adPhaseParams);
            return this;
        }

        public final AdParams build() {
            Background background = this.g;
            CacheType cacheTypeB = this.c;
            if (cacheTypeB == null) {
                cacheTypeB = i.a.b();
            }
            CacheType cacheType = cacheTypeB;
            Queue queue = this.a;
            VisibilityParams visibilityParamsBuild = this.e;
            if (visibilityParamsBuild == null) {
                visibilityParamsBuild = new VisibilityParams.Builder().build();
            }
            return new AdParams(cacheType, queue, visibilityParamsBuild, this.d, this.f, background, this.b);
        }

        public final Builder setAdPhaseParamsQueue(Queue<AdPhaseParams> queue) {
            UtilsKt.setSafely(this.a, queue);
            return this;
        }

        public final Builder setBackground(Background background) {
            this.g = background;
            return this;
        }

        public final Builder setCacheType(CacheType cacheType) {
            p.g(cacheType, "cacheType");
            this.c = cacheType;
            return this;
        }

        public final Builder setCustomParams(Map<String, String> map) {
            UtilsKt.setSafely(this.b, map);
            return this;
        }

        public final Builder setOrientation(Orientation orientation) {
            this.f = orientation;
            return this;
        }

        public final Builder setPlaceholderParams(AdPhaseParams adPhaseParams) {
            this.d = adPhaseParams;
            return this;
        }

        public final Builder setVisibilityParams(VisibilityParams visibilityParams) {
            this.e = visibilityParams;
            return this;
        }
    }

    public AdParams(CacheType cacheType, Queue<AdPhaseParams> queue, VisibilityParams visibilityParams, AdPhaseParams adPhaseParams, Orientation orientation, Background background, Map<String, String> map) {
        p.g(cacheType, "cacheType");
        p.g(queue, "adPhaseParamsQueue");
        p.g(visibilityParams, "visibilityParams");
        p.g(map, "customParams");
        this.a = cacheType;
        this.b = queue;
        this.c = visibilityParams;
        this.d = adPhaseParams;
        this.e = orientation;
        this.f = background;
        this.g = map;
    }

    public final Queue<AdPhaseParams> getAdPhaseParamsQueue() {
        return this.b;
    }

    public final Background getBackground() {
        return this.f;
    }

    public final CacheType getCacheType() {
        return this.a;
    }

    public final String getCustomParam(String str) {
        p.g(str, "key");
        return (String) this.g.get(str);
    }

    public final Map<String, String> getCustomParams() {
        return this.g;
    }

    public final Orientation getOrientation() {
        return this.e;
    }

    public final AdPhaseParams getPlaceholderParams() {
        return this.d;
    }

    public final VisibilityParams getVisibilityParams() {
        return this.c;
    }

    public /* synthetic */ AdParams(CacheType cacheType, Queue queue, VisibilityParams visibilityParams, AdPhaseParams adPhaseParams, Orientation orientation, Background background, Map map, int i, wh.i iVar) {
        this(cacheType, queue, visibilityParams, (i & 8) != 0 ? null : adPhaseParams, (i & 16) != 0 ? null : orientation, (i & 32) != 0 ? null : background, map);
    }
}
