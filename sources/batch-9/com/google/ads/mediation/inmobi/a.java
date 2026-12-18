package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.fyber.FyberMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.inmobi.sdk.SdkInitializationListener;
import java.util.ArrayList;
import java.util.Iterator;
import s2.g;
import s2.h;
import s2.o;

/* JADX INFO: compiled from: InMobiInitializer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a implements SdkInitializationListener {
    public static a d;

    @VisibleForTesting
    public final ArrayList<InterfaceC0002a> b = new ArrayList<>();

    @VisibleForTesting
    public int a = 0;
    public final o c = new o();

    /* JADX INFO: renamed from: com.google.ads.mediation.inmobi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InMobiInitializer.java */
    public interface InterfaceC0002a {
        void onInitializeError(@NonNull AdError adError);

        void onInitializeSuccess();
    }

    public static a a() {
        if (d == null) {
            d = new a();
        }
        return d;
    }

    public void b(@NonNull Context context, @NonNull @Size(max = 36, min = 32) String str, @NonNull InterfaceC0002a interfaceC0002a) {
        if (this.a == 2) {
            interfaceC0002a.onInitializeSuccess();
            return;
        }
        this.b.add(interfaceC0002a);
        if (this.a == 1) {
            return;
        }
        this.a = 1;
        this.c.c(context, str, g.a(), this);
    }

    public void onInitializationComplete(@Nullable Error error) {
        if (error == null) {
            Log.d(InMobiMediationAdapter.TAG, "InMobi SDK initialized.");
            this.a = 2;
            Iterator<InterfaceC0002a> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().onInitializeSuccess();
            }
        } else {
            this.a = 0;
            AdError adErrorA = h.a(FyberMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, error.getLocalizedMessage());
            Iterator<InterfaceC0002a> it2 = this.b.iterator();
            while (it2.hasNext()) {
                it2.next().onInitializeError(adErrorA);
            }
        }
        this.b.clear();
    }
}
