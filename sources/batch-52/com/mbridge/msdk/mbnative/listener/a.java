package com.mbridge.msdk.mbnative.listener;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: AdListenerProxy.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a implements NativeListener.NativeAdListener {
    private NativeListener.NativeAdListener a;
    private boolean b = false;
    private String c;
    private Context d;
    private boolean e;

    public a() {
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void b() {
        this.b = true;
    }

    public void onAdLoadError(String str) {
        this.b = false;
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.d == null) {
                this.d = c.m().d();
            }
            if (TextUtils.isEmpty(this.c)) {
                return;
            }
            com.mbridge.msdk.mbnative.report.a.a(this.d, str, this.c, this.e, null);
        }
    }

    public void onAdLoaded(List<Campaign> list, int i) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        try {
            this.b = false;
            synchronized (list) {
                copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            }
            if (this.a != null) {
                if (copyOnWriteArrayList.size() > 0) {
                    this.a.onAdLoaded(copyOnWriteArrayList, i);
                } else {
                    this.a.onAdLoaded(list, i);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(String str) {
        this.c = str;
    }

    public void onAdClick(Campaign campaign) {
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick(campaign);
        }
    }

    public void onAdFramesLoaded(List<Frame> list) {
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFramesLoaded(list);
        }
    }

    public void onLoggingImpression(int i) {
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onLoggingImpression(i);
        }
    }

    public a(NativeListener.NativeAdListener nativeAdListener) {
        this.a = nativeAdListener;
    }

    public boolean a() {
        return this.b;
    }

    public void a(CampaignEx campaignEx, String str) {
        this.b = false;
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.d == null) {
                this.d = c.m().d();
            }
            if (TextUtils.isEmpty(this.c)) {
                return;
            }
            com.mbridge.msdk.mbnative.report.a.a(this.d, str, this.c, this.e, campaignEx);
        }
    }
}
