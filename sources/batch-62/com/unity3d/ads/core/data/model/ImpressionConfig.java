package com.unity3d.ads.core.data.model;

import io.bidmachine.media3.datasource.DataSchemeDataSource;
import wh.p;

/* JADX INFO: compiled from: AdContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ImpressionConfig {
    private final String data;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ImpressionConfig m7boximpl(String str) {
        return new ImpressionConfig(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m8constructorimpl(String str) {
        p.g(str, DataSchemeDataSource.SCHEME_DATA);
        return str;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m9equalsimpl(String str, Object obj) {
        return (obj instanceof ImpressionConfig) && p.b(str, ((ImpressionConfig) obj).m13unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m10equalsimpl0(String str, String str2) {
        return p.b(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m11hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m12toStringimpl(String str) {
        return "ImpressionConfig(data=" + str + ')';
    }

    public boolean equals(Object obj) {
        return m9equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m11hashCodeimpl(this.data);
    }

    public String toString() {
        return m12toStringimpl(this.data);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m13unboximpl() {
        return this.data;
    }

    public final String getData() {
        return this.data;
    }

    private /* synthetic */ ImpressionConfig(String str) {
        this.data = str;
    }
}
