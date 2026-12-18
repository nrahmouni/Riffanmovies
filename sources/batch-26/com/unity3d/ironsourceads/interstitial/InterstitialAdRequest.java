package com.unity3d.ironsourceads.interstitial;

import android.os.Bundle;
import com.ironsource.co;
import com.ironsource.cq;
import com.ironsource.fk;
import com.ironsource.mediationsdk.logger.IronLog;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class InterstitialAdRequest {
    private final String a;
    private final String b;
    private final Bundle c;
    private final cq d;
    private final String e;

    public static final class Builder {
        private final String a;
        private final String b;
        private Bundle c;

        public Builder(String str, String str2) {
            p.g(str, "instanceId");
            p.g(str2, "adm");
            this.a = str;
            this.b = str2;
        }

        public final InterstitialAdRequest build() {
            IronLog.API.info("instanceId: " + this.a);
            return new InterstitialAdRequest(this.a, this.b, this.c, null);
        }

        public final String getAdm() {
            return this.b;
        }

        public final String getInstanceId() {
            return this.a;
        }

        public final Builder withExtraParams(Bundle bundle) {
            p.g(bundle, "extraParams");
            this.c = bundle;
            return this;
        }
    }

    private InterstitialAdRequest(String str, String str2, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = bundle;
        this.d = new co(str);
        String strB = fk.b();
        p.f(strB, "generateMultipleUniqueInstanceId()");
        this.e = strB;
    }

    public /* synthetic */ InterstitialAdRequest(String str, String str2, Bundle bundle, i iVar) {
        this(str, str2, bundle);
    }

    public final String getAdId$mediationsdk_release() {
        return this.e;
    }

    public final String getAdm() {
        return this.b;
    }

    public final Bundle getExtraParams() {
        return this.c;
    }

    public final String getInstanceId() {
        return this.a;
    }

    public final cq getProviderName$mediationsdk_release() {
        return this.d;
    }
}
