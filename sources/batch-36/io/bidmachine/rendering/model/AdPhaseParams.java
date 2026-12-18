package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class AdPhaseParams {
    private final int a;
    private final Background b;
    private final Integer c;
    private final List d;
    private final List e;
    private final List f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f78g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f79h;
    private final Map i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f80j;

    public static final class Builder {
        private final int a;
        private Background i;
        private final List b = new ArrayList();
        private final List c = new ArrayList();
        private final List d = new ArrayList();
        private final Map e = new HashMap();
        private final Map f = new HashMap();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map f81g = new EnumMap(AnimationEventType.class);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final List f82h = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f83j = -16777216;

        public Builder(int i) {
            this.a = i;
        }

        public final Builder addAdsElementParams(AdElementParams adElementParams) {
            p.g(adElementParams, "adElementParams");
            this.b.add(adElementParams);
            return this;
        }

        public final Builder addAnimationParams(AnimationParams animationParams) {
            p.g(animationParams, "params");
            this.f81g.put(animationParams.getEvent(), animationParams);
            return this;
        }

        public final Builder addControlsElementParams(AdElementParams adElementParams) {
            p.g(adElementParams, "adElementParams");
            this.c.add(adElementParams);
            return this;
        }

        public final Builder addEventParams(EventParams eventParams) {
            p.g(eventParams, "eventParams");
            List eventTaskParamsList = eventParams.getEventTaskParamsList();
            if (!eventTaskParamsList.isEmpty()) {
                String source = eventParams.getSource();
                Map enumMap = (Map) this.e.get(source);
                if (enumMap == null) {
                    enumMap = new EnumMap(EventType.class);
                    this.e.put(source, enumMap);
                }
                EventType eventType = eventParams.getEventType();
                List arrayList = (List) enumMap.get(eventType);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    enumMap.put(eventType, arrayList);
                }
                arrayList.addAll(eventTaskParamsList);
            }
            return this;
        }

        public final Builder addMethodParams(MethodParams methodParams) {
            p.g(methodParams, "methodParams");
            this.d.add(methodParams);
            return this;
        }

        public final Builder addStateGroup(String str) {
            p.g(str, "stateGroup");
            this.f82h.add(str);
            return this;
        }

        public final AdPhaseParams build() {
            return new AdPhaseParams(this.a, this.i, Integer.valueOf(this.f83j), this.b, this.c, this.d, this.e, this.f, this.f81g, this.f82h);
        }

        public final Builder setAdsElementParamsList(List<AdElementParams> list) {
            UtilsKt.setSafely(this.b, list);
            return this;
        }

        public final Builder setAnimationParams(Map<AnimationEventType, AnimationParams> map) {
            UtilsKt.setSafely(this.f81g, map);
            return this;
        }

        public final Builder setBackground(Background background) {
            this.i = background;
            return this;
        }

        public final Builder setBackgroundColor(int i) {
            this.f83j = i;
            return this;
        }

        public final Builder setControlsElementParamsList(List<AdElementParams> list) {
            UtilsKt.setSafely(this.c, list);
            return this;
        }

        public final Builder setCustomParams(Map<String, String> map) {
            UtilsKt.setSafely(this.f, map);
            return this;
        }

        public final Builder setEventParamsList(Map<String, ? extends Map<EventType, List<EventTaskParams>>> map) {
            UtilsKt.setSafely(this.e, map);
            return this;
        }

        public final Builder setMethodParamsList(List<MethodParams> list) {
            UtilsKt.setSafely(this.d, list);
            return this;
        }

        public final Builder setStateGroups(List<String> list) {
            UtilsKt.setSafely(this.f82h, list);
            return this;
        }
    }

    public AdPhaseParams(int i, Background background, Integer num, List<AdElementParams> list, List<AdElementParams> list2, List<MethodParams> list3, Map<String, ? extends Map<EventType, ? extends List<EventTaskParams>>> map, Map<String, String> map2, Map<AnimationEventType, AnimationParams> map3, List<String> list4) {
        p.g(list, "adsList");
        p.g(list2, "controlsList");
        p.g(list3, "methodParamsList");
        p.g(map, "sourceEventTypeMap");
        p.g(map2, "customParams");
        p.g(map3, "animationParams");
        p.g(list4, "stateGroups");
        this.a = i;
        this.b = background;
        this.c = num;
        this.d = list;
        this.e = list2;
        this.f = list3;
        this.f78g = map;
        this.f79h = map2;
        this.i = map3;
        this.f80j = list4;
    }

    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    public final List<AdElementParams> getAdsList() {
        return this.d;
    }

    public final Map<AnimationEventType, AnimationParams> getAnimationParams() {
        return this.i;
    }

    public final Background getBackground() {
        return this.b;
    }

    public final Integer getBackgroundColor() {
        return this.c;
    }

    public final List<AdElementParams> getControlsList() {
        return this.e;
    }

    public final String getCustomParam(String str) {
        p.g(str, "key");
        return (String) this.f79h.get(str);
    }

    public final Map<String, String> getCustomParams() {
        return this.f79h;
    }

    public final Map<EventType, List<EventTaskParams>> getEventTypeMap(String str) {
        p.g(str, "sourceName");
        return (Map) this.f78g.get(str);
    }

    public final List<MethodParams> getMethodParamsList() {
        return this.f;
    }

    public final int getSequence() {
        return this.a;
    }

    public final Map<String, Map<EventType, List<EventTaskParams>>> getSourceEventTypeMap() {
        return this.f78g;
    }

    public final List<String> getStateGroups() {
        return this.f80j;
    }

    public /* synthetic */ AdPhaseParams(int i, Background background, Integer num, List list, List list2, List list3, Map map, Map map2, Map map3, List list4, int i2, i iVar) {
        this(i, (i2 & 2) != 0 ? null : background, (i2 & 4) != 0 ? -16777216 : num, list, list2, list3, map, map2, map3, list4);
    }
}
