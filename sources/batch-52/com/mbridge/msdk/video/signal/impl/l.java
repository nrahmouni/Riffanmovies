package com.mbridge.msdk.video.signal.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSCommonDiff.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class l extends d {
    public boolean s = true;

    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put("device", new com.mbridge.msdk.foundation.tools.r(com.mbridge.msdk.foundation.controller.c.m().d()).a());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public void b(JSONObject jSONObject) {
    }

    private com.mbridge.msdk.click.a q() {
        if (((a) this).l == null) {
            ((a) this).l = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), ((a) this).j);
        }
        return ((a) this).l;
    }

    public void a(CampaignEx campaignEx, Context context) {
        int i;
        try {
            String queryParameter = Uri.parse(campaignEx.getNoticeUrl()).getQueryParameter(com.mbridge.msdk.foundation.same.a.m);
            if (TextUtils.isEmpty(queryParameter)) {
                i = 0;
            } else {
                i = Integer.parseInt(queryParameter);
            }
        } catch (Throwable unused) {
        }
        ((a) this).m.a(i == 2);
        q().a(((a) this).m);
        q().a(campaignEx);
        com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
    }
}
