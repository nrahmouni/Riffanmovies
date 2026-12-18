package io.bidmachine.rendering.model;

import io.bidmachine.rendering.measurer.MeasurerFactory;
import io.bidmachine.util.UtilsKt;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okio.internal._BufferKt;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AdElementParams {
    private final AdElementType a;
    private final Resource b;
    private final String c;
    private final String d;
    private final ElementLayoutParams e;
    private final AppearanceParams f;
    private final Map g;
    private final Map h;
    private final MeasurerFactory i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f8j;
    private final BrokenCreativeDetectorParams k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f9l;
    private final String m;

    public static final class Builder {
        private final AdElementType a;
        private final String b;
        private final ElementLayoutParams c;
        private final AppearanceParams d;
        private final Map e;
        private final Map f;
        private Resource g;
        private String h;
        private String i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f10j;
        private MeasurerFactory k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List f11l;
        private BrokenCreativeDetectorParams m;

        public Builder(AdElementType adElementType, String str, ElementLayoutParams elementLayoutParams, AppearanceParams appearanceParams) {
            p.g(adElementType, "adElementType");
            p.g(str, "name");
            p.g(elementLayoutParams, "elementLayoutParams");
            p.g(appearanceParams, "appearanceParams");
            this.a = adElementType;
            this.b = str;
            this.c = elementLayoutParams;
            this.d = appearanceParams;
            this.e = new HashMap();
            this.f = new EnumMap(AnimationEventType.class);
        }

        public final Builder addAnimationParams(AnimationEventType animationEventType, AnimationParams animationParams) {
            p.g(animationEventType, "eventType");
            p.g(animationParams, "animationParams");
            this.f.put(animationEventType, animationParams);
            return this;
        }

        public final AdElementParams build() {
            return new AdElementParams(this.a, this.b, this.g, this.h, this.i, this.f10j, this.c, this.d, this.e, this.f, this.k, this.f11l, this.m);
        }

        public final Builder setAnimationParams(Map<AnimationEventType, AnimationParams> map) {
            UtilsKt.setSafely(this.f, map);
            return this;
        }

        public final Builder setBrokenCreativeDetectorParams(BrokenCreativeDetectorParams brokenCreativeDetectorParams) {
            this.m = brokenCreativeDetectorParams;
            return this;
        }

        public final Builder setCustomParams(Map<String, String> map) {
            UtilsKt.setSafely(this.e, map);
            return this;
        }

        public final Builder setMeasurerFactory(MeasurerFactory measurerFactory) {
            this.k = measurerFactory;
            return this;
        }

        public final Builder setMeasurerParamsList(List<MeasurerParams> list) {
            this.f11l = list;
            return this;
        }

        public final Builder setPlaceholder(String str) {
            this.i = str;
            return this;
        }

        public final Builder setResource(Resource resource) {
            this.g = resource;
            return this;
        }

        public final Builder setSource(String str) {
            this.h = str;
            return this;
        }

        public final Builder setText(String str) {
            this.f10j = str;
            return this;
        }
    }

    public AdElementParams(AdElementType adElementType, String str, Resource resource, String str2, String str3, String str4, ElementLayoutParams elementLayoutParams, AppearanceParams appearanceParams, Map<String, String> map, Map<AnimationEventType, AnimationParams> map2, MeasurerFactory measurerFactory, List<MeasurerParams> list, BrokenCreativeDetectorParams brokenCreativeDetectorParams) {
        p.g(adElementType, "adElementType");
        p.g(str, "name");
        p.g(elementLayoutParams, "elementLayoutParams");
        p.g(appearanceParams, "appearanceParams");
        p.g(map, "customParams");
        p.g(map2, "animationParams");
        this.a = adElementType;
        this.b = resource;
        this.c = str2;
        this.d = str3;
        this.e = elementLayoutParams;
        this.f = appearanceParams;
        this.g = map;
        this.h = map2;
        this.i = measurerFactory;
        this.f8j = list;
        this.k = brokenCreativeDetectorParams;
        Locale locale = Locale.ENGLISH;
        p.f(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.f9l = lowerCase;
        this.m = str4 != null ? str4 : str2;
    }

    public static /* synthetic */ void getSource$annotations() {
    }

    public final AdElementType getAdElementType() {
        return this.a;
    }

    public final AnimationParams getAnimationParams(AnimationEventType animationEventType) {
        p.g(animationEventType, "eventType");
        return (AnimationParams) this.h.get(animationEventType);
    }

    public final AppearanceParams getAppearanceParams() {
        return this.f;
    }

    public final BrokenCreativeDetectorParams getBrokenCreativeDetectorParams() {
        return this.k;
    }

    public final String getCustomParam(String str) {
        p.g(str, "key");
        return (String) this.g.get(str);
    }

    public final Map<String, String> getCustomParams() {
        return this.g;
    }

    public final ElementLayoutParams getElementLayoutParams() {
        return this.e;
    }

    public final MeasurerFactory getMeasurerFactory() {
        return this.i;
    }

    public final List<MeasurerParams> getMeasurerParamsList() {
        return this.f8j;
    }

    public final String getName() {
        return this.f9l;
    }

    public final String getPlaceholder() {
        return this.d;
    }

    public final Resource getResource() {
        return this.b;
    }

    public final String getSource() {
        return this.c;
    }

    public final String getText() {
        return this.m;
    }

    public /* synthetic */ AdElementParams(AdElementType adElementType, String str, Resource resource, String str2, String str3, String str4, ElementLayoutParams elementLayoutParams, AppearanceParams appearanceParams, Map map, Map map2, MeasurerFactory measurerFactory, List list, BrokenCreativeDetectorParams brokenCreativeDetectorParams, int i, i iVar) {
        this(adElementType, str, (i & 4) != 0 ? null : resource, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, elementLayoutParams, appearanceParams, (i & 256) != 0 ? new HashMap() : map, (i & 512) != 0 ? new EnumMap(AnimationEventType.class) : map2, (i & 1024) != 0 ? null : measurerFactory, (i & 2048) != 0 ? null : list, (i & _BufferKt.SEGMENTING_THRESHOLD) != 0 ? null : brokenCreativeDetectorParams);
    }

    public final Map<AnimationEventType, AnimationParams> getAnimationParams() {
        return this.h;
    }
}
