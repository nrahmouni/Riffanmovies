package io.bidmachine.tracking;

import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import io.bidmachine.utils.ProtoUtils;
import java.util.Map;
import wh.p;

/* JADX INFO: compiled from: EventData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class EventData {
    private Struct.Builder customParamsBuilder;
    private String networkName;
    private Double price;

    public final EventData setCustomParam(String str, String str2) {
        p.g(str, "key");
        p.g(str2, "value");
        obtainCustomParamsBuilder().putFields(str, Value.newBuilder().setStringValue(str2).build());
        return this;
    }

    private final Struct.Builder obtainCustomParamsBuilder() {
        Struct.Builder builder = this.customParamsBuilder;
        if (builder != null) {
            return builder;
        }
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        this.customParamsBuilder = builderNewBuilder;
        p.f(builderNewBuilder, "newBuilder().also {\n    …amsBuilder = it\n        }");
        return builderNewBuilder;
    }

    public final Struct getCustomParams() {
        Struct.Builder builder = this.customParamsBuilder;
        if (builder != null) {
            return builder.build();
        }
        return null;
    }

    public final String getNetworkName() {
        return this.networkName;
    }

    public final Double getPrice() {
        return this.price;
    }

    public final EventData setNetworkName(String str) {
        this.networkName = str;
        return this;
    }

    public final EventData setPrice(Double d) {
        this.price = d;
        return this;
    }

    public final EventData addCustomParams(Map<String, ? extends Object> map) {
        Struct.Builder builderObtainCustomParamsBuilder = obtainCustomParamsBuilder();
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Value valueOrNull = ProtoUtils.toValueOrNull(entry.getValue());
                if (valueOrNull != null) {
                    builderObtainCustomParamsBuilder.putFields(entry.getKey(), valueOrNull);
                }
            }
        }
        return this;
    }

    public final EventData setCustomParams(Map<String, ? extends Object> map) {
        this.customParamsBuilder = ProtoUtils.toStructBuilderOrNull(map);
        return this;
    }

    public final EventData setCustomParam(String str, double d) {
        p.g(str, "key");
        obtainCustomParamsBuilder().putFields(str, Value.newBuilder().setNumberValue(d).build());
        return this;
    }

    public final EventData setCustomParam(String str, boolean z) {
        p.g(str, "key");
        obtainCustomParamsBuilder().putFields(str, Value.newBuilder().setBoolValue(z).build());
        return this;
    }
}
