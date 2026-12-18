package com.google.ads.mediation.applovin;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;

/* JADX INFO: compiled from: AppLovinInitializer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d {
    public static d b;
    public final h a = new h();

    /* JADX INFO: compiled from: AppLovinInitializer.java */
    public class a implements AppLovinSdk.SdkInitializationListener {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
            this.a.onInitializeSuccess();
        }
    }

    /* JADX INFO: compiled from: AppLovinInitializer.java */
    public interface b {
        void onInitializeSuccess();
    }

    public static d a() {
        if (b == null) {
            b = new d();
        }
        return b;
    }

    public void b(@NonNull Context context, @NonNull String str, @NonNull b bVar) {
        this.a.a(context).initialize(AppLovinSdkInitializationConfiguration.builder(str).setMediationProvider("admob").setPluginVersion("13.3.1.0").build(), new a(bVar));
    }

    public AppLovinSdk c(Context context) {
        return this.a.a(context);
    }
}
