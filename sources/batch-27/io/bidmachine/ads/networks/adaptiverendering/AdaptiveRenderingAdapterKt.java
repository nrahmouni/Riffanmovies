package io.bidmachine.ads.networks.adaptiverendering;

import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import io.bidmachine.core.UtilsKt;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmParams;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmResult;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ProtoUtilsKt;
import java.util.HashMap;
import java.util.Map;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: AdaptiveRenderingAdapter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AdaptiveRenderingAdapterKt {
    private static final String KEY_ADAPTIVE_RENDERING_CONTEXT = "adaptive_rendering_context";
    private static final String KEY_ALGORITHM = "algorithm";
    private static final String KEY_ALGORITHMS = "algorithms";
    private static final String KEY_COMPONENT = "component";
    private static final String KEY_DURATION = "duration";
    private static final String KEY_NAME = "name";
    private static final String KEY_PHASE = "phase";
    private static final String KEY_RESULT = "result";
    private static final String KEY_THRESHOLD = "threshold";
    private static final String KEY_WEIGHT = "weight";

    public static final BMError toBMError(Error error, BMError bMError) {
        p.g(error, "<this>");
        p.g(bMError, "baseBMError");
        return new BMError(bMError, -1, error.getMessage());
    }

    public static final Map<String, Object> toEventParams(BrokenCreativeEvent brokenCreativeEvent) {
        p.g(brokenCreativeEvent, "<this>");
        try {
            ListValue listValueMapNotNullToProtoListValue = ProtoUtilsKt.mapNotNullToProtoListValue(brokenCreativeEvent.getAlgorithmResults(), new l<BrokenCreativeAlgorithmResult, Value>() { // from class: io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingAdapterKt$toEventParams$algorithmsListValue$1
                public final Value invoke(BrokenCreativeAlgorithmResult brokenCreativeAlgorithmResult) {
                    p.g(brokenCreativeAlgorithmResult, "brokenCreativeAlgorithmResult");
                    BrokenCreativeAlgorithmParams algorithmParams = brokenCreativeAlgorithmResult.getAlgorithmParams();
                    Struct.Builder builderNewBuilder = Struct.newBuilder();
                    p.f(builderNewBuilder, "newBuilder()");
                    Struct structBuild = ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(builderNewBuilder, "name", algorithmParams.getType().getKey()), "weight", Float.valueOf(algorithmParams.getWeight())), "threshold", Float.valueOf(algorithmParams.getThreshold())).build();
                    p.f(structBuild, "brokenCreativeAlgorithmR…build()\n                }");
                    Struct.Builder builderNewBuilder2 = Struct.newBuilder();
                    p.f(builderNewBuilder2, "newBuilder()");
                    return ProtoUtilsKt.toProtoValue(ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(builderNewBuilder2, "algorithm", structBuild), "result", Integer.valueOf(UtilsKt.convertToInt(brokenCreativeAlgorithmResult.isBroken()))), "duration", Long.valueOf(brokenCreativeAlgorithmResult.getDurationMs())));
                }
            });
            Struct.Builder builderNewBuilder = Struct.newBuilder();
            p.f(builderNewBuilder, "newBuilder()");
            Value protoValue = ProtoUtilsKt.toProtoValue(ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(ProtoUtilsKt.putField(builderNewBuilder, KEY_RESULT, Double.valueOf(brokenCreativeEvent.isBroken())), KEY_PHASE, Integer.valueOf(brokenCreativeEvent.getAdPhaseSequence())), KEY_COMPONENT, brokenCreativeEvent.getAdElementName()), KEY_DURATION, Long.valueOf(brokenCreativeEvent.getDurationMs())), KEY_ALGORITHMS, listValueMapNotNullToProtoListValue));
            HashMap map = new HashMap();
            map.put(KEY_ADAPTIVE_RENDERING_CONTEXT, protoValue);
            return map;
        } catch (Throwable unused) {
            return null;
        }
    }
}
