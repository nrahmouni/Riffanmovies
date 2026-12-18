package com.unity3d.ads.core.extensions;

import gi.b;
import gi.i;
import kotlin.time.DurationUnit;
import wh.p;

/* JADX INFO: compiled from: TimeExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class TimeExtensionsKt {
    public static final double elapsedMillis(i iVar) {
        p.g(iVar, "<this>");
        return b.F(iVar.a(), DurationUnit.MILLISECONDS);
    }
}
