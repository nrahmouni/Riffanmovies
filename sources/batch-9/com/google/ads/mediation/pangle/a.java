package com.google.ads.mediation.pangle;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import b3.b;
import b3.d;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.ads.mediation.fyber.FyberMediationAdapter;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: PangleInitializer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a implements PAGSdk.PAGInitCallback {
    public static a f;
    public boolean a = false;
    public boolean b = false;
    public final ArrayList<InterfaceC0003a> c = new ArrayList<>();
    public final d d = new d();
    public final b e = new b();

    /* JADX INFO: renamed from: com.google.ads.mediation.pangle.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PangleInitializer.java */
    public interface InterfaceC0003a {
        void onInitializeError(@NonNull AdError adError);

        void onInitializeSuccess();
    }

    public void fail(int i, @NonNull String str) {
        this.a = false;
        this.b = false;
        AdError adErrorC = b3.a.c(i, str);
        Iterator<InterfaceC0003a> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onInitializeError(adErrorC);
        }
        this.c.clear();
    }

    public void success() {
        this.a = false;
        this.b = true;
        Iterator<InterfaceC0003a> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onInitializeSuccess();
        }
        this.c.clear();
    }

    @NonNull
    public static a a() {
        if (f == null) {
            f = new a();
        }
        return f;
    }

    public void b(@NonNull Context context, @NonNull String str, @NonNull InterfaceC0003a interfaceC0003a) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorA = b3.a.a(FyberMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, "Failed to initialize Pangle SDK. Missing or invalid App ID.");
            Log.w(PangleMediationAdapter.TAG, adErrorA.toString());
            interfaceC0003a.onInitializeError(adErrorA);
        } else if (this.a) {
            this.c.add(interfaceC0003a);
        } else {
            if (this.b) {
                interfaceC0003a.onInitializeSuccess();
                return;
            }
            this.a = true;
            this.c.add(interfaceC0003a);
            this.d.c(context, this.e.a().appId(str).setAdxId("207").setGDPRConsent(PangleMediationAdapter.getGDPRConsent()).setUserData(String.format("[{\"name\":\"mediation\",\"value\":\"google\"},{\"name\":\"adapter_version\",\"value\":\"%s\"}]", "7.2.0.6.0")).build(), this);
        }
    }
}
