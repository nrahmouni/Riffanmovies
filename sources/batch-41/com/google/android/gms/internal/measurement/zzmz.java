package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzmz extends IllegalArgumentException {
    public zzmz(int i, int i2) {
        super("Unpaired surrogate at index " + i + " of " + i2);
    }
}
