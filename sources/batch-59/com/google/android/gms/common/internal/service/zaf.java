package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
abstract class zaf extends zag<Status> {
    public final /* bridge */ /* synthetic */ Result createFailedResult(Status status) {
        return status;
    }

    public zaf(GoogleApiClient googleApiClient) {
        super(googleApiClient);
    }
}
