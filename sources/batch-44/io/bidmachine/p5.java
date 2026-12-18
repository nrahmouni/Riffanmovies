package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import io.bidmachine.analytics.BidMachineAnalytics;
import io.bidmachine.core.TimeManager;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.ContextualData;
import io.bidmachine.protobuf.sdk.Session;
import io.bidmachine.utils.time.DateUtils;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: SessionParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p5 {
    @Nullable
    private ContextualData.ImpressionData.Builder createImpressionDataBuilder(@NonNull Map<String, Object> map) {
        try {
            ContextualData.ImpressionData.Builder builderNewBuilder = ContextualData.ImpressionData.newBuilder();
            Integer numConvertToIntOrDefault = Utils.convertToIntOrDefault(map.get("imimd"), null);
            Objects.requireNonNull(builderNewBuilder);
            Utils.ifNotNull(numConvertToIntOrDefault, new j5(builderNewBuilder));
            Utils.ifNotNull(Utils.convertToIntOrDefault(map.get("imd"), null), new k5(builderNewBuilder));
            Utils.ifNotNull(Utils.convertToFloatOrDefault(map.get("imwp"), null), new l5(builderNewBuilder));
            Utils.ifNotNull(Utils.convertToFloatOrDefault(map.get("wp"), null), new m5(builderNewBuilder));
            Utils.ifNotNull(map.get("imagency"), new n5(builderNewBuilder));
            Utils.ifNotNull(map.get("agency"), new o5(builderNewBuilder));
            return builderNewBuilder;
        } catch (Throwable unused) {
            return null;
        }
    }

    private int getAdsTypeId(@Nullable AdsType adsType) {
        if (adsType == null) {
            return 0;
        }
        int i = a.$SwitchMap$io$bidmachine$AdsType[adsType.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public void build(@NonNull Context context, @NonNull RequestTokenPayload.Builder builder, @Nullable AdsFormat adsFormat) {
        Session.Builder builderCreateSessionBuilder = createSessionBuilder(context, adsFormat != null ? adsFormat.getAdsType() : null);
        if (builderCreateSessionBuilder != null) {
            builder.setSession(builderCreateSessionBuilder);
        }
    }

    /* JADX INFO: compiled from: SessionParams.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] $SwitchMap$io$bidmachine$AdsType;

        static {
            int[] iArr = new int[AdsType.values().length];
            $SwitchMap$io$bidmachine$AdsType = iArr;
            try {
                iArr[AdsType.Banner.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$bidmachine$AdsType[AdsType.Interstitial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$bidmachine$AdsType[AdsType.Rewarded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$bidmachine$AdsType[AdsType.Native.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Nullable
    private Session.Context.Builder createSessionContextBuilder(@NonNull Context context, @Nullable AdsType adsType) {
        try {
            Session.Context.Builder retention = Session.Context.newBuilder().setSessionduration(SessionManager.get().getSessionDuration()).setSc(SessionManager.get().getSessionCount()).setRetention(DateUtils.daysBetween(new Date(o2.obtainFirstLaunchTimeMs(context)), new Date(TimeManager.currentTimeMillis())));
            for (Map.Entry entry : BidMachineAnalytics.getImpData(getAdsTypeId(adsType)).entrySet()) {
                ContextualData.Builder builderCreateContextualDataBuilder = createContextualDataBuilder(adsType, (String) entry.getKey(), (Map) entry.getValue());
                Objects.requireNonNull(retention);
                Utils.ifNotNull(builderCreateContextualDataBuilder, new i5(retention));
            }
            return retention;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    private ContextualData.Builder createContextualDataBuilder(@Nullable AdsType adsType, @NonNull String str, @NonNull Map<String, Object> map) {
        try {
            ContextualData.Builder mediatorName = ContextualData.newBuilder().setMediatorName(str);
            Utils.ifNotNull(adsType, new g5(mediatorName));
            ContextualData.ImpressionData.Builder builderCreateImpressionDataBuilder = createImpressionDataBuilder(map);
            Objects.requireNonNull(mediatorName);
            Utils.ifNotNull(builderCreateImpressionDataBuilder, new h5(mediatorName));
            return mediatorName;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    private Session.Builder createSessionBuilder(@NonNull Context context, @Nullable AdsType adsType) {
        try {
            Session.Builder sessionId = Session.newBuilder().setSessionId(SessionManager.get().getSessionId());
            Session.Context.Builder builderCreateSessionContextBuilder = createSessionContextBuilder(context, adsType);
            Objects.requireNonNull(sessionId);
            Utils.ifNotNull(builderCreateSessionContextBuilder, new f5(sessionId));
            return sessionId;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createContextualDataBuilder$0(ContextualData.Builder builder, AdsType adsType) {
        builder.setPlacement(adsType.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createImpressionDataBuilder$1(ContextualData.ImpressionData.Builder builder, Object obj) {
        builder.setImagency(obj.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createImpressionDataBuilder$2(ContextualData.ImpressionData.Builder builder, Object obj) {
        builder.setAgency(obj.toString());
    }

    public void build(@NonNull Context context, @NonNull com.explorestack.protobuf.adcom.Context.User.Builder builder, @Nullable AdsType adsType) {
        Session.Builder builderCreateSessionBuilder = createSessionBuilder(context, adsType);
        if (builderCreateSessionBuilder != null) {
            builder.addExtProto(Any.pack(builderCreateSessionBuilder.build()));
        }
    }
}
