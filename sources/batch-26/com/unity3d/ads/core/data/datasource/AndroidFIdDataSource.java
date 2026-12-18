package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.unity3d.services.core.fid.FIdBridge;
import com.unity3d.services.core.fid.FIdStaticBridge;
import hi.h;
import kotlin.Result;
import kotlin.c;
import wh.p;

/* JADX INFO: compiled from: AndroidFIdDataSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AndroidFIdDataSource implements FIdDataSource {
    private FIdStaticBridge bridge;
    private final Context context;

    public String invoke() {
        Task appInstanceId;
        try {
            Result.a aVar = Result.Companion;
            FIdBridge fIdStaticBridge = this.bridge.getInstance(this.context);
            if (fIdStaticBridge != null && (appInstanceId = fIdStaticBridge.getAppInstanceId()) != null) {
                return (String) h.f(null, new AndroidFIdDataSource$invoke$1$1(appInstanceId, null), 1, null);
            }
            return null;
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Object obj = Result.constructor-impl(c.a(th));
            return (String) (Result.isFailure-impl(obj) ? null : obj);
        }
    }

    public AndroidFIdDataSource(Context context) {
        p.g(context, "context");
        this.context = context;
        this.bridge = new FIdStaticBridge();
    }
}
