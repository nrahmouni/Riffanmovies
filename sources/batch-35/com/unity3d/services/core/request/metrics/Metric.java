package com.unity3d.services.core.request.metrics;

import java.util.Map;
import jh.k0;
import kotlin.collections.a;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Metric.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Metric {
    public static final Companion Companion = new Companion(null);
    private static final String METRIC_NAME = "n";
    private static final String METRIC_TAGS = "t";
    private static final String METRIC_VALUE = "v";
    private final String name;
    private final Map<String, String> tags;
    private final Object value;

    /* JADX INFO: compiled from: Metric.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public Metric(String str) {
        this(str, null, null, 6, null);
    }

    public Metric(String str, Object obj) {
        this(str, obj, null, 4, null);
    }

    public Metric(String str, Object obj, Map<String, String> map) {
        p.g(map, "tags");
        this.name = str;
        this.value = obj;
        this.tags = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Metric copy$default(Metric metric, String str, Object obj, Map map, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = metric.name;
        }
        if ((i & 2) != 0) {
            obj = metric.value;
        }
        if ((i & 4) != 0) {
            map = metric.tags;
        }
        return metric.copy(str, obj, map);
    }

    public final String component1() {
        return this.name;
    }

    public final Object component2() {
        return this.value;
    }

    public final Map<String, String> component3() {
        return this.tags;
    }

    public final Metric copy(String str, Object obj, Map<String, String> map) {
        p.g(map, "tags");
        return new Metric(str, obj, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Metric)) {
            return false;
        }
        Metric metric = (Metric) obj;
        return p.b(this.name, metric.name) && p.b(this.value, metric.value) && p.b(this.tags, metric.tags);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.value;
        return ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.tags.hashCode();
    }

    public String toString() {
        return "Metric(name=" + this.name + ", value=" + this.value + ", tags=" + this.tags + ')';
    }

    public /* synthetic */ Metric(String str, Object obj, Map map, int i, i iVar) {
        this(str, (i & 2) != 0 ? null : obj, (i & 4) != 0 ? a.h() : map);
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, String> getTags() {
        return this.tags;
    }

    public final Object getValue() {
        return this.value;
    }

    public final Map<String, Object> toMap() {
        Map mapC = k0.c();
        String str = this.name;
        if (str != null) {
            mapC.put(METRIC_NAME, str);
        }
        Object obj = this.value;
        if (obj != null) {
            mapC.put(METRIC_VALUE, obj);
        }
        if (!this.tags.isEmpty()) {
            mapC.put(METRIC_TAGS, this.tags);
        }
        return k0.b(mapC);
    }
}
