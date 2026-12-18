package io.bidmachine;

import com.explorestack.protobuf.Struct;
import io.bidmachine.models.ICustomParams;
import io.bidmachine.utils.ProtoUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: CustomParams.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class CustomParams implements ICustomParams<CustomParams> {
    private final Map<String, Object> customMap = new LinkedHashMap();

    /* JADX INFO: renamed from: addParams, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m41addParams(Map map) {
        return m41addParams((Map<String, String>) map);
    }

    /* JADX INFO: renamed from: addParams, reason: from bridge method before code generation */
    public CustomParams m41addParams(Map<String, String> map) {
        wh.p.g(map, "params");
        this.customMap.putAll(map);
        return this;
    }

    public final void fillStructBuilder(Struct.Builder builder) {
        wh.p.g(builder, "builder");
        ProtoUtils.fillStructWithPrimitiveValues(builder, this.customMap);
    }

    /* JADX INFO: renamed from: addParam, reason: from bridge method before code generation */
    public CustomParams m39addParam(String str, String str2) {
        wh.p.g(str, "key");
        wh.p.g(str2, "value");
        this.customMap.put(str, str2);
        return this;
    }

    /* JADX INFO: renamed from: addParam, reason: from bridge method before code generation */
    public CustomParams m38addParam(String str, int i2) {
        wh.p.g(str, "key");
        this.customMap.put(str, Integer.valueOf(i2));
        return this;
    }

    /* JADX INFO: renamed from: addParam, reason: from bridge method before code generation */
    public CustomParams m37addParam(String str, float f) {
        wh.p.g(str, "key");
        this.customMap.put(str, Float.valueOf(f));
        return this;
    }

    /* JADX INFO: renamed from: addParam, reason: from bridge method before code generation */
    public CustomParams m36addParam(String str, double d) {
        wh.p.g(str, "key");
        this.customMap.put(str, Double.valueOf(d));
        return this;
    }

    /* JADX INFO: renamed from: addParam, reason: from bridge method before code generation */
    public CustomParams m40addParam(String str, boolean z) {
        wh.p.g(str, "key");
        this.customMap.put(str, Boolean.valueOf(z));
        return this;
    }
}
