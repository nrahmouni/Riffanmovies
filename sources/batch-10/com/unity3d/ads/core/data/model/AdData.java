package com.unity3d.ads.core.data.model;

import wh.p;

/* JADX INFO: compiled from: AdContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AdData {
    private final String data;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ AdData m336boximpl(String str) {
        return new AdData(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m337constructorimpl(String str) {
        p.g(str, "data");
        return str;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m338equalsimpl(String str, Object obj) {
        return (obj instanceof AdData) && p.b(str, ((AdData) obj).m342unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m339equalsimpl0(String str, String str2) {
        return p.b(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m340hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m341toStringimpl(String str) {
        return "AdData(data=" + str + ')';
    }

    public boolean equals(Object obj) {
        return m338equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m340hashCodeimpl(this.data);
    }

    public String toString() {
        return m341toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m342unboximpl() {
        return this.data;
    }

    public final String getData() {
        return this.data;
    }

    private /* synthetic */ AdData(String str) {
        this.data = str;
    }
}
