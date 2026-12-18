package com.applovin.impl.mediation;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.applovin.impl.a3;
import com.applovin.impl.q2;
import com.applovin.impl.r4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MaxAdapterParametersImpl implements MaxAdapterResponseParameters, MaxAdapterSignalCollectionParameters, MaxAdapterInitializationParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45a;
    private Map b;
    private Bundle c;
    private Bundle d;
    private Boolean e;
    private Boolean f;
    private String g;
    private boolean h;
    private String i;
    private String j;
    private long k;
    private MaxAdFormat l;

    private MaxAdapterParametersImpl() {
    }

    public static MaxAdapterParametersImpl a(q2 q2Var) {
        MaxAdapterParametersImpl maxAdapterParametersImplA = a((a3) q2Var);
        maxAdapterParametersImplA.i = q2Var.P();
        maxAdapterParametersImplA.j = q2Var.E();
        maxAdapterParametersImplA.k = q2Var.D();
        return maxAdapterParametersImplA;
    }

    @Nullable
    public Boolean isAgeRestrictedUser() {
        return null;
    }

    public MaxAdFormat getAdFormat() {
        return this.l;
    }

    public String getAdUnitId() {
        return this.f45a;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public long getBidExpirationMillis() {
        return this.k;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getBidResponse() {
        return this.j;
    }

    @Nullable
    public String getConsentString() {
        return this.g;
    }

    public Bundle getCustomParameters() {
        return this.d;
    }

    public Map<String, Object> getLocalExtraParameters() {
        return this.b;
    }

    public Bundle getServerParameters() {
        return this.c;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getThirdPartyAdPlacementId() {
        return this.i;
    }

    @Nullable
    public Boolean hasUserConsent() {
        return this.e;
    }

    @Nullable
    public Boolean isDoNotSell() {
        return this.f;
    }

    public boolean isTesting() {
        return this.h;
    }

    public static MaxAdapterParametersImpl a(r4 r4Var, String str, MaxAdFormat maxAdFormat) {
        MaxAdapterParametersImpl maxAdapterParametersImplA = a(r4Var);
        maxAdapterParametersImplA.f45a = str;
        maxAdapterParametersImplA.l = maxAdFormat;
        return maxAdapterParametersImplA;
    }

    public static MaxAdapterParametersImpl a(a3 a3Var) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = new MaxAdapterParametersImpl();
        maxAdapterParametersImpl.f45a = a3Var.getAdUnitId();
        maxAdapterParametersImpl.e = a3Var.n();
        maxAdapterParametersImpl.f = a3Var.o();
        maxAdapterParametersImpl.g = a3Var.d();
        maxAdapterParametersImpl.b = a3Var.i();
        maxAdapterParametersImpl.c = a3Var.l();
        maxAdapterParametersImpl.d = a3Var.f();
        maxAdapterParametersImpl.h = a3Var.p();
        return maxAdapterParametersImpl;
    }
}
