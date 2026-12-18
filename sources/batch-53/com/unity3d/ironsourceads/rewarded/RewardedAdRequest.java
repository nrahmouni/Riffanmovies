package com.unity3d.ironsourceads.rewarded;

import android.os.Bundle;
import com.ironsource.co;
import com.ironsource.cq;
import com.ironsource.fk;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.impression.LevelPlayImpressionData;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class RewardedAdRequest {
    private final String a;
    private final String b;
    private final Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cq f46d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f47e;

    public static final class Builder {
        private final String a;
        private final String b;
        private Bundle c;

        public Builder(String str, String str2) {
            p.g(str, LevelPlayImpressionData.IMPRESSION_DATA_KEY_INSTANCE_ID);
            p.g(str2, "adm");
            this.a = str;
            this.b = str2;
        }

        public final RewardedAdRequest build() {
            IronLog.API.info("instanceId: " + this.a);
            return new RewardedAdRequest(this.a, this.b, this.c, null);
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

    private RewardedAdRequest(String str, String str2, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = bundle;
        this.f46d = new co(str);
        String strB = fk.b();
        p.f(strB, "generateMultipleUniqueInstanceId()");
        this.f47e = strB;
    }

    public /* synthetic */ RewardedAdRequest(String str, String str2, Bundle bundle, i iVar) {
        this(str, str2, bundle);
    }

    public final String getAdId$mediationsdk_release() {
        return this.f47e;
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
        return this.f46d;
    }
}
