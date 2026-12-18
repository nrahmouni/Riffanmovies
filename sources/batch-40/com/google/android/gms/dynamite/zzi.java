package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzi implements DynamiteModule.VersionPolicy {
    /* JADX WARN: Code duplicated, block: B:8:0x001e */
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        selectionResult.localVersion = iVersions.zza(context, str);
        int i = 1;
        int iZzb = iVersions.zzb(context, str, true);
        selectionResult.remoteVersion = iZzb;
        int i2 = selectionResult.localVersion;
        if (i2 != 0) {
            if (i2 >= iZzb) {
                i = -1;
            }
        } else if (iZzb == 0) {
            i = 0;
        } else {
            i2 = 0;
            if (i2 >= iZzb) {
                i = -1;
            }
        }
        selectionResult.selection = i;
        return selectionResult;
    }
}
