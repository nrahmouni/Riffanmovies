package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.unity3d.mediation.LevelPlay;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bq {
    private final u2 a;
    private final List<do> b;
    private final u1 c;
    private final IronSource.AD_UNIT d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final class b extends lr {
        public final /* synthetic */ NetworkSettings b;
        public final /* synthetic */ AdapterBaseInterface c;
        public final /* synthetic */ AdData d;

        public b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
            this.b = networkSettings;
            this.c = adapterBaseInterface;
            this.d = adData;
        }

        public void a() {
            bq bqVar = bq.this;
            NetworkSettings networkSettings = this.b;
            AdapterBaseInterface adapterBaseInterface = this.c;
            wh.p.f(adapterBaseInterface, "networkAdapter");
            bqVar.a(networkSettings, adapterBaseInterface, this.d);
        }

        public void a(Throwable th) {
            wh.p.g(th, "t");
            bq.this.a.e().h().g("initProvider - exception while calling networkAdapter.init with " + this.b.getProviderName() + " - " + th);
        }
    }

    public bq(u2 u2Var, LevelPlay.AdFormat adFormat, List<do> list, u1 u1Var) {
        wh.p.g(u2Var, "adUnitTools");
        wh.p.g(adFormat, "adFormat");
        wh.p.g(list, "providers");
        wh.p.g(u1Var, "adUnitData");
        this.a = u2Var;
        this.b = list;
        this.c = u1Var;
        this.d = a(adFormat);
    }

    private final IronSource.AD_UNIT a(LevelPlay.AdFormat adFormat) {
        int i = a.a[adFormat.ordinal()];
        if (i == 1) {
            return IronSource.AD_UNIT.REWARDED_VIDEO;
        }
        if (i == 2) {
            return IronSource.AD_UNIT.INTERSTITIAL;
        }
        if (i == 3) {
            return IronSource.AD_UNIT.BANNER;
        }
        if (i == 4) {
            return IronSource.AD_UNIT.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
        a("Start initializing provider %s on thread %s", networkSettings);
        adapterBaseInterface.init(adData, ContextProvider.getInstance().getApplicationContext(), null);
        a("Done initializing provider %s on thread %s", networkSettings);
    }

    private final void a(String str, NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        u2 u2Var = this.a;
        wh.v vVar = wh.v.a;
        String str2 = String.format(str, Arrays.copyOf(new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()}, 2));
        wh.p.f(str2, "format(format, *args)");
        ironLog.verbose(m1.a(u2Var, str2, null, 2, null));
    }

    private final boolean a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (adapterBaseInterface == null) {
            return false;
        }
        u2 u2Var = this.a;
        IronSource.AD_UNIT ad_unit = this.d;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        wh.p.f(providerInstanceName, "providerSettings.providerInstanceName");
        if (u2Var.a(adapterBaseInterface, ad_unit, providerInstanceName)) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.d);
    }

    public final void a() {
        IronLog.INTERNAL.verbose(m1.a(this.a, null, null, 3, null));
        UUID uuidRandomUUID = UUID.randomUUID();
        Iterator<do> it = this.b.iterator();
        while (it.hasNext()) {
            NetworkSettings networkSettingsF = it.next().f();
            AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettingsF, this.d, uuidRandomUUID);
            if (a(networkSettingsF, adapterBaseInterfaceB)) {
                bu.a(bu.a, new b(networkSettingsF, adapterBaseInterfaceB, this.c.a(networkSettingsF)), 0L, 2, null);
            }
        }
    }
}
