package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.Constraints;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: BackgroundWorker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class BackgroundWorker {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "UnityAdsBackgroundWorker";
    private final WorkManager workManager;

    /* JADX INFO: compiled from: BackgroundWorker.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public BackgroundWorker(Context context) {
        p.g(context, "applicationContext");
        WorkManager workManager = WorkManager.getInstance(context);
        p.f(workManager, "getInstance(applicationContext)");
        this.workManager = workManager;
    }

    public final WorkManager getWorkManager() {
        return this.workManager;
    }

    public final /* synthetic */ <T extends UniversalRequestJob> void invoke(UniversalRequestWorkerData universalRequestWorkerData) {
        p.g(universalRequestWorkerData, "universalRequestWorkerData");
        Constraints constraintsBuild = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
        p.f(constraintsBuild, "Builder()\n            .s…TED)\n            .build()");
        p.m(4, "T");
        WorkRequest workRequestBuild = ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(ListenableWorker.class).setConstraints(constraintsBuild)).setInputData(universalRequestWorkerData.invoke())).addTag(TAG)).build();
        p.f(workRequestBuild, "OneTimeWorkRequestBuilde…TAG)\n            .build()");
        getWorkManager().enqueue((OneTimeWorkRequest) workRequestBuild);
    }
}
