package com.fyber.inneractive.sdk.util;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract /* synthetic */ class AbstractC0027u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f240a;

    static {
        int[] iArr = new int[EnumC0029w.values().length];
        f240a = iArr;
        try {
            iArr[EnumC0029w.Mraid.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f240a[EnumC0029w.Video.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
