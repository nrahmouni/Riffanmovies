package com.unity3d.services.core.configuration;

import android.app.Application;
import android.content.Context;
import androidx.startup.Initializer;
import com.google.android.gms.net.CronetProviderInstaller;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import ih.s;
import io.bidmachine.ads.networks.gam_dynamic.GAMConfig;
import java.util.List;
import wh.p;

/* JADX INFO: compiled from: AdsSdkInitializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class AdsSdkInitializer implements Initializer<s> {
    public /* bridge */ /* synthetic */ Object create(Context context) {
        m22create(context);
        return s.a;
    }

    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public void m22create(Context context) {
        p.g(context, GAMConfig.KEY_CONTEXT);
        ClientProperties.setApplicationContext(context.getApplicationContext());
        if (context instanceof Application) {
            ClientProperties.setApplication((Application) context);
        } else if (context.getApplicationContext() instanceof Application) {
            Context applicationContext = context.getApplicationContext();
            p.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ClientProperties.setApplication((Application) applicationContext);
        }
        SdkProperties.setAppInitializationTimeSinceEpoch(System.currentTimeMillis());
        try {
            CronetProviderInstaller.installProvider(context);
        } catch (Throwable unused) {
        }
    }

    public List<Class<? extends Initializer<?>>> dependencies() {
        return jh.s.h();
    }
}
