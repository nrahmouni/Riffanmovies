package com.safedk.android.analytics.brandsafety.creatives;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class VastAdTagUri implements Serializable {
    private static final String b = "VastAdTagUri";
    private static final long serialVersionUID = 2423634386629424135L;
    protected final String a;

    public VastAdTagUri(String uri) {
        this.a = uri;
    }

    public boolean equals(Object obj) {
        if (obj instanceof PrefetchVastAdTagUri) {
            return obj.equals(this.a);
        }
        return (this.a == null || obj == null || !this.a.equals(obj.toString())) ? false : true;
    }

    public int hashCode() {
        int iIndexOf;
        if (this.a == null || (iIndexOf = this.a.indexOf("//")) < 0) {
            return 0;
        }
        int iIndexOf2 = this.a.indexOf("/", iIndexOf + 2);
        if (iIndexOf2 < 0) {
            iIndexOf2 = this.a.length();
        }
        return this.a.substring(iIndexOf + 2, iIndexOf2).hashCode();
    }

    public String toString() {
        return this.a;
    }
}
