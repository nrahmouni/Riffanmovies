package com.google.ads.mediation.facebook;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;

/* JADX INFO: compiled from: FacebookInitializer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a implements AudienceNetworkAds.InitListener {
    public static a d;
    public boolean a = false;
    public boolean b = false;
    public final ArrayList<InterfaceC0004a> c = new ArrayList<>();

    /* JADX INFO: renamed from: com.google.ads.mediation.facebook.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FacebookInitializer.java */
    public interface InterfaceC0004a {
        void onInitializeError(AdError adError);

        void onInitializeSuccess();
    }

    public void onInitialized(AudienceNetworkAds.InitResult initResult) {
        this.a = false;
        this.b = initResult.isSuccess();
        for (InterfaceC0004a interfaceC0004a : this.c) {
            if (initResult.isSuccess()) {
                interfaceC0004a.onInitializeSuccess();
            } else {
                interfaceC0004a.onInitializeError(new AdError(104, initResult.getMessage(), "com.google.ads.mediation.facebook"));
            }
        }
        this.c.clear();
    }

    public static a a() {
        if (d == null) {
            d = new a();
        }
        return d;
    }

    public void b(Context context, ArrayList<String> arrayList, InterfaceC0004a interfaceC0004a) {
        if (this.a) {
            this.c.add(interfaceC0004a);
        } else {
            if (this.b) {
                interfaceC0004a.onInitializeSuccess();
                return;
            }
            this.a = true;
            a().c.add(interfaceC0004a);
            AudienceNetworkAds.buildInitSettings(context).withMediationService("GOOGLE:6.20.0.0").withPlacementIds(arrayList).withInitListener(this).initialize();
        }
    }
}
