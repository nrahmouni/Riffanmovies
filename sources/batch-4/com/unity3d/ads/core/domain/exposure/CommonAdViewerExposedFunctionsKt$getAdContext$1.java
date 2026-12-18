package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import ei.g;
import ei.n;
import ih.i;
import java.util.Iterator;
import java.util.Map;
import jh.k0;
import kotlin.Pair;
import mh.c;
import nh.a;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: CommonAdViewerExposedFunctions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CommonAdViewerExposedFunctionsKt$getAdContext$1 implements ExposedFunction {
    public final /* synthetic */ String $adData;
    public final /* synthetic */ String $adDataRefreshToken;
    public final /* synthetic */ AdObject $adObject;
    public final /* synthetic */ AndroidGetAdPlayerContext $getAndroidAdPlayerContext;
    public final /* synthetic */ String $impressionConfig;
    public final /* synthetic */ IsOMActivated $isOMActivated;

    public CommonAdViewerExposedFunctionsKt$getAdContext$1(String str, String str2, String str3, AndroidGetAdPlayerContext androidGetAdPlayerContext, AdObject adObject, IsOMActivated isOMActivated) {
        this.$adData = str;
        this.$impressionConfig = str2;
        this.$adDataRefreshToken = str3;
        this.$getAndroidAdPlayerContext = androidGetAdPlayerContext;
        this.$adObject = adObject;
        this.$isOMActivated = isOMActivated;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object invoke(Object[] objArr, c<Object> cVar) throws JSONException {
        CommonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1 commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1;
        String str;
        AdObject adObject;
        IsOMActivated isOMActivated;
        Map map;
        Map map2;
        Map map3;
        if (cVar instanceof CommonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1) {
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1 = (CommonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1) cVar;
            int i = commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1(this, cVar);
            }
        } else {
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1 = new CommonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1(this, cVar);
        }
        Object objInvoke = commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.result;
        Object objF = a.f();
        int i2 = commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.label;
        if (i2 == 0) {
            kotlin.c.b(objInvoke);
            String str2 = this.$adData;
            String str3 = this.$impressionConfig;
            String str4 = this.$adDataRefreshToken;
            AndroidGetAdPlayerContext androidGetAdPlayerContext = this.$getAndroidAdPlayerContext;
            AdObject adObject2 = this.$adObject;
            IsOMActivated isOMActivated2 = this.$isOMActivated;
            Map mapC = k0.c();
            mapC.put("adData", str2);
            mapC.put("impressionConfig", str3);
            mapC.put("adDataRefreshToken", str4);
            str = "nativeContext";
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$0 = adObject2;
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$1 = isOMActivated2;
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$2 = mapC;
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$3 = mapC;
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$4 = "nativeContext";
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$5 = mapC;
            commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.label = 1;
            objInvoke = androidGetAdPlayerContext.invoke(commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1);
            if (objInvoke == objF) {
                return objF;
            }
            adObject = adObject2;
            isOMActivated = isOMActivated2;
            map = mapC;
            map2 = map;
            map3 = map2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$5;
            str = (String) commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$4;
            map2 = (Map) commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$3;
            map3 = (Map) commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$2;
            isOMActivated = (IsOMActivated) commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$1;
            adObject = (AdObject) commonAdViewerExposedFunctionsKt$getAdContext$1$invoke$1.L$0;
            kotlin.c.b(objInvoke);
        }
        map.put(str, objInvoke);
        map2.put("trackingToken", ProtobufExtensionsKt.toBase64$default(adObject.getTrackingToken(), false, 1, null));
        JSONObject data = adObject.getLoadOptions().getData();
        if (data != null && data.length() != 0) {
            Iterator<String> itKeys = data.keys();
            p.f(itKeys, "loadOptions.keys()");
            g<String> gVarE = n.e(itKeys);
            JSONObject jSONObject = new JSONObject();
            for (String str5 : gVarE) {
                if (!p.b(str5, "adMarkup") && !p.b(str5, LegacyShowUseCase.KEY_OBJECT_ID)) {
                    jSONObject = jSONObject.put(str5, data.get(str5));
                    p.f(jSONObject, "acc.put(key, loadOptions[key])");
                }
            }
            map2.put("loadOptions", jSONObject);
        }
        if (isOMActivated.invoke()) {
            map2.put("openMeasurement", kotlin.collections.a.k(new Pair[]{i.a("sessionFilePath", "unity-ads-cache://unity.ads.asset/ad-viewer/omid-session-client-v1.js"), i.a("serviceFilePath", "unity-ads-cache://unity.ads.asset/ad-viewer/omsdk-v1.js")}));
        }
        map2.put("isHeaderBidding", oh.a.a(adObject.isHeaderBidding()));
        return k0.b(map3);
    }
}
