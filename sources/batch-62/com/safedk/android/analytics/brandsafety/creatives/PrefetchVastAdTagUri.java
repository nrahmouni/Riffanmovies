package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import com.safedk.android.utils.Logger;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PrefetchVastAdTagUri extends VastAdTagUri {
    private static final String b = "PrefetchVastAdTagUri";
    private static final String c = "\\[[\\s\\S].*?\\]";
    private final String[] d;

    public PrefetchVastAdTagUri(String uri) {
        super(uri);
        this.d = a(uri);
        Logger.d(b, "Prefetch URI, unique parts: " + Arrays.toString(this.d));
    }

    private String[] a(String str) {
        return str != null ? str.split(c) : new String[0];
    }

    private boolean b(String str) {
        int iIndexOf;
        for (String str2 : this.d) {
            if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(str2)) < 0) {
                return false;
            }
            str = str.substring(str2.length() + iIndexOf);
        }
        return true;
    }

    public boolean equals(Object obj) {
        return b(obj.toString());
    }
}
