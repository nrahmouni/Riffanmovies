package com.ironsource;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class vu {
    public static final vu a = new vu();
    private static final String b = ",";
    private static final String c = "[";
    private static final String d = "]";
    private static final int e = 118;

    private vu() {
    }

    private final int a(Context context, int i) {
        Resources resources;
        DisplayMetrics displayMetrics;
        return (int) (i * ((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0.0f : displayMetrics.density));
    }

    private final String a(Object obj) {
        if (!(obj instanceof String)) {
            return String.valueOf(obj);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('\'');
        sb.append(obj);
        sb.append('\'');
        return sb.toString();
    }

    private final String a(List<?> list) {
        Iterator<?> it = list.iterator();
        String str = c;
        while (it.hasNext()) {
            str = str + a.a(it.next()) + ',';
        }
        return fi.b0.C0(str, b) + ']';
    }

    public final ViewGroup.LayoutParams a(Context context) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        layoutParams.bottomMargin = a(context, e);
        return layoutParams;
    }

    public final AdInfo a(LevelPlayAdInfo levelPlayAdInfo) throws JSONException {
        wh.p.g(levelPlayAdInfo, "<this>");
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put(com.ironsource.mediationsdk.d.c, levelPlayAdInfo.getAuctionId());
        jSONObjectJsonObjectInit.put(com.ironsource.mediationsdk.d.w, levelPlayAdInfo.getAdFormat());
        jSONObjectJsonObjectInit.put("country", levelPlayAdInfo.getCountry());
        jSONObjectJsonObjectInit.put("ab", levelPlayAdInfo.getAb());
        jSONObjectJsonObjectInit.put("segmentName", levelPlayAdInfo.getSegmentName());
        jSONObjectJsonObjectInit.put("placement", levelPlayAdInfo.getPlacementName());
        jSONObjectJsonObjectInit.put("adNetwork", levelPlayAdInfo.getAdNetwork());
        jSONObjectJsonObjectInit.put("instanceName", levelPlayAdInfo.getInstanceName());
        jSONObjectJsonObjectInit.put("instanceId", levelPlayAdInfo.getInstanceId());
        jSONObjectJsonObjectInit.put("precision", levelPlayAdInfo.getPrecision());
        jSONObjectJsonObjectInit.put("encryptedCPM", levelPlayAdInfo.getEncryptedCPM());
        jSONObjectJsonObjectInit.put("revenue", levelPlayAdInfo.getRevenue());
        return new AdInfo(new ImpressionData(jSONObjectJsonObjectInit), null);
    }

    public final IronSourceError a(LevelPlayAdError levelPlayAdError) {
        wh.p.g(levelPlayAdError, "<this>");
        return new IronSourceError(levelPlayAdError.getErrorCode(), levelPlayAdError.getErrorMessage());
    }

    public final List<Object> a(Object... objArr) {
        wh.p.g(objArr, "items");
        return jh.s.k(Arrays.copyOf(objArr, objArr.length));
    }

    public final String b(List<? extends Object> list) {
        wh.p.g(list, "methodArgs");
        String str = new String();
        for (Object obj : list) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(obj instanceof List ? a.a((List<?>) obj) : a.a(obj));
            str = sb.toString() + ',';
        }
        return fi.b0.C0(str, b);
    }
}
