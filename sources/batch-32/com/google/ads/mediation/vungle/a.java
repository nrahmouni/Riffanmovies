package com.google.ads.mediation.vungle;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VunglePrivacySettings;
import com.vungle.ads.VungleWrapperFramework;
import f3.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: VungleInitializer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a implements InitializationListener {
    public static final a c = new a();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final ArrayList<InterfaceC0018a> b = new ArrayList<>();

    /* JADX INFO: renamed from: com.google.ads.mediation.vungle.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VungleInitializer.java */
    public interface InterfaceC0018a {
        void onInitializeError(AdError adError);

        void onInitializeSuccess();
    }

    @NonNull
    public static a a() {
        return c;
    }

    public void b(@NonNull String str, @NonNull Context context, @NonNull InterfaceC0018a interfaceC0018a) {
        if (c.b.isInitialized()) {
            interfaceC0018a.onInitializeSuccess();
        } else {
            if (this.a.getAndSet(true)) {
                this.b.add(interfaceC0018a);
                return;
            }
            c(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment());
            c.b.b(context, str, this);
            this.b.add(interfaceC0018a);
        }
    }

    public void c(int i) {
        if (i == 0) {
            VunglePrivacySettings.setCOPPAStatus(false);
        } else {
            if (i != 1) {
                return;
            }
            VunglePrivacySettings.setCOPPAStatus(true);
        }
    }

    public void onSuccess() {
        Iterator<InterfaceC0018a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onInitializeSuccess();
        }
        this.b.clear();
        this.a.set(false);
    }

    public a() {
        VungleAds.setIntegrationName(VungleWrapperFramework.admob, "7.5.0.0".replace('.', '_'));
    }

    public void onError(@NonNull VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Iterator<InterfaceC0018a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onInitializeError(adError);
        }
        this.b.clear();
        this.a.set(false);
    }
}
