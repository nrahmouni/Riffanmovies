package com.vungle.ads.internal.network;

import androidx.annotation.VisibleForTesting;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.m;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.CommonRequestBody;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.network.converters.EmptyResponseConverter;
import com.vungle.ads.internal.network.converters.JsonConverter;
import ih.s;
import java.util.List;
import java.util.Map;
import jh.b0;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.RequestBody;
import ri.h;
import wh.i;
import wh.p;
import wi.c;
import wi.l;

/* JADX INFO: compiled from: VungleApiImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class VungleApiImpl implements VungleApi {
    private static final String VUNGLE_VERSION = "7.1.0";
    private final EmptyResponseConverter emptyResponseConverter;
    private final okhttp3.Call.Factory okHttpClient;
    public static final Companion Companion = new Companion(null);
    private static final wi.a json = l.b(null, new vh.l<c, s>() { // from class: com.vungle.ads.internal.network.VungleApiImpl$Companion$json$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((c) obj);
            return s.a;
        }

        public final void invoke(c cVar) {
            p.g(cVar, "$this$Json");
            cVar.f(true);
            cVar.d(true);
            cVar.e(false);
            cVar.c(true);
        }
    }, 1, null);

    /* JADX INFO: compiled from: VungleApiImpl.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: VungleApiImpl.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            iArr[HttpMethod.GET.ordinal()] = 1;
            iArr[HttpMethod.POST.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VungleApiImpl(okhttp3.Call.Factory factory) {
        p.g(factory, "okHttpClient");
        this.okHttpClient = factory;
        this.emptyResponseConverter = new EmptyResponseConverter();
    }

    private final Request.Builder defaultBuilder(String str, String str2, String str3, Map<String, String> map) {
        Request.Builder builderAddHeader = new Request.Builder().url(str2).addHeader("User-Agent", str).addHeader("Vungle-Version", VUNGLE_VERSION).addHeader("Content-Type", "application/json");
        if (map != null) {
            builderAddHeader.headers(Headers.Companion.of(map));
        }
        if (str3 != null) {
            builderAddHeader.addHeader("X-Vungle-Placement-Ref-Id", str3);
        }
        VungleHeader vungleHeader = VungleHeader.INSTANCE;
        String appVersion = vungleHeader.getAppVersion();
        if (appVersion != null) {
            builderAddHeader.addHeader("X-VUNGLE-APP-VERSION", appVersion);
        }
        String appId = vungleHeader.getAppId();
        if (appId != null) {
            builderAddHeader.addHeader("X-Vungle-App-Id", appId);
        }
        return builderAddHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Request.Builder defaultBuilder$default(VungleApiImpl vungleApiImpl, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        return vungleApiImpl.defaultBuilder(str, str2, str3, map);
    }

    private final Request.Builder defaultProtoBufBuilder(String str, HttpUrl httpUrl) {
        Request.Builder builderAddHeader = new Request.Builder().url(httpUrl).addHeader("User-Agent", str).addHeader("Vungle-Version", VUNGLE_VERSION).addHeader("Content-Type", "application/x-protobuf");
        VungleHeader vungleHeader = VungleHeader.INSTANCE;
        String appId = vungleHeader.getAppId();
        if (appId != null) {
            builderAddHeader.addHeader("X-Vungle-App-Id", appId);
        }
        String appVersion = vungleHeader.getAppVersion();
        if (appVersion != null) {
            builderAddHeader.addHeader("X-VUNGLE-APP-VERSION", appVersion);
        }
        return builderAddHeader;
    }

    public Call<AdPayload> ads(String str, String str2, CommonRequestBody commonRequestBody) {
        List placements;
        p.g(str, "ua");
        p.g(str2, "path");
        p.g(commonRequestBody, "body");
        try {
            wi.a aVar = json;
            ri.b bVarB = h.b(aVar.a(), wh.s.k(CommonRequestBody.class));
            p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String strC = aVar.c(bVarB, commonRequestBody);
            CommonRequestBody.RequestParam request = commonRequestBody.getRequest();
            return new OkHttpCall(this.okHttpClient.newCall(defaultBuilder$default(this, str, str2, (request == null || (placements = request.getPlacements()) == null) ? null : (String) b0.X(placements), null, 8, null).post(RequestBody.Companion.create(strC, null)).build()), new JsonConverter(wh.s.k(AdPayload.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    public Call<ConfigPayload> config(String str, String str2, CommonRequestBody commonRequestBody) {
        p.g(str, "ua");
        p.g(str2, "path");
        p.g(commonRequestBody, "body");
        try {
            wi.a aVar = json;
            ri.b bVarB = h.b(aVar.a(), wh.s.k(CommonRequestBody.class));
            p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            return new OkHttpCall(this.okHttpClient.newCall(defaultBuilder$default(this, str, str2, null, null, 12, null).post(RequestBody.Companion.create(aVar.c(bVarB, commonRequestBody), null)).build()), new JsonConverter(wh.s.k(ConfigPayload.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    @VisibleForTesting
    public final okhttp3.Call.Factory getOkHttpClient$vungle_ads_release() {
        return this.okHttpClient;
    }

    public Call<Void> pingTPAT(String str, String str2, HttpMethod httpMethod, Map<String, String> map, RequestBody requestBody) {
        Request requestBuild;
        p.g(str, "ua");
        p.g(str2, m.w);
        p.g(httpMethod, "requestType");
        Request.Builder builderDefaultBuilder$default = defaultBuilder$default(this, str, str2, null, map, 4, null);
        int i = WhenMappings.$EnumSwitchMapping$0[httpMethod.ordinal()];
        if (i == 1) {
            requestBuild = builderDefaultBuilder$default.get().build();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (requestBody == null) {
                requestBody = RequestBody.Companion.create$default(RequestBody.Companion, new byte[0], null, 0, 0, 6, null);
            }
            requestBuild = builderDefaultBuilder$default.post(requestBody).build();
        }
        return new OkHttpCall(this.okHttpClient.newCall(requestBuild), this.emptyResponseConverter);
    }

    public Call<Void> ri(String str, String str2, CommonRequestBody commonRequestBody) {
        p.g(str, "ua");
        p.g(str2, "path");
        p.g(commonRequestBody, "body");
        try {
            wi.a aVar = json;
            ri.b bVarB = h.b(aVar.a(), wh.s.k(CommonRequestBody.class));
            p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            return new OkHttpCall(this.okHttpClient.newCall(defaultBuilder$default(this, str, str2, null, null, 12, null).post(RequestBody.Companion.create(aVar.c(bVarB, commonRequestBody), null)).build()), this.emptyResponseConverter);
        } catch (Exception unused) {
            return null;
        }
    }

    public Call<Void> sendAdMarkup(String str, RequestBody requestBody) {
        p.g(str, "path");
        p.g(requestBody, "requestBody");
        return new OkHttpCall(this.okHttpClient.newCall(defaultBuilder$default(this, "debug", HttpUrl.Companion.get(str).newBuilder().build().toString(), null, null, 12, null).post(requestBody).build()), this.emptyResponseConverter);
    }

    public Call<Void> sendErrors(String str, String str2, RequestBody requestBody) {
        p.g(str, "ua");
        p.g(str2, "path");
        p.g(requestBody, "requestBody");
        return new OkHttpCall(this.okHttpClient.newCall(defaultProtoBufBuilder(str, HttpUrl.Companion.get(str2).newBuilder().build()).post(requestBody).build()), this.emptyResponseConverter);
    }

    public Call<Void> sendMetrics(String str, String str2, RequestBody requestBody) {
        p.g(str, "ua");
        p.g(str2, "path");
        p.g(requestBody, "requestBody");
        return new OkHttpCall(this.okHttpClient.newCall(defaultProtoBufBuilder(str, HttpUrl.Companion.get(str2).newBuilder().build()).post(requestBody).build()), this.emptyResponseConverter);
    }
}
