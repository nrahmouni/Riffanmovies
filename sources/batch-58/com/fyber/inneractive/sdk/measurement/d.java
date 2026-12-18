package com.fyber.inneractive.sdk.measurement;

import android.content.Context;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.network.z;
import com.fyber.inneractive.sdk.util.IAlog;
import com.iab.omid.library.fyber.Omid;
import com.iab.omid.library.fyber.adsession.Partner;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ e b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Omid.activate(this.a);
            this.b.e = Partner.createPartner("Fyber", InneractiveAdManager.getVersion());
            e.a(this.b, this.a);
            IAlog.a("OMID SDK was activated - version %s", new Object[]{Omid.getVersion()});
        } catch (Throwable th) {
            IAlog.a("Failed starting omsdk with exception %s", new Object[]{th.getLocalizedMessage()});
            this.b.getClass();
            z.a(th.getClass().getSimpleName(), "OpenMeasurementMeasurer - " + th.getMessage(), null, null);
        }
    }

    public d(e eVar, Context context) {
        this.b = eVar;
        this.a = context;
    }
}
