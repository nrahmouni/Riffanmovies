package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class i5 extends w4 {
    private final b g;

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, String str2, int i) {
            if (TextUtils.isEmpty(str2)) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.b(((w4) this).b, "No developer URI found - response from the Play Store is empty");
                }
                i5.this.g.a(a0.b.a);
                return;
            }
            Matcher matcher = Pattern.compile("(?<=\"appstore:developer_url\" content=\").*?(?=\">)").matcher(str2);
            if (!matcher.find()) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.b(((w4) this).b, "No developer URI found - unable to find the developer_url meta tag from the Play Store listing");
                }
                i5.this.g.a(a0.b.b);
                return;
            }
            String strGroup = matcher.group();
            if (!URLUtil.isValidUrl(strGroup)) {
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) this).c.b(((w4) this).b, "Developer URI (" + strGroup + ") is not valid");
                }
                i5.this.g.a(a0.b.b);
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Found developer URI: " + strGroup);
            }
            i5.this.g.a(strGroup);
        }

        @Override // com.applovin.impl.m0.e
        public void a(String str, int i, String str2, String str3) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.b(((w4) this).b, "Unable to fetch app details due to: " + str2 + ", and received error code: " + i);
            }
            i5.this.g.a(a0.b.a);
        }
    }

    public interface b {
        void a(a0.b bVar);

        void a(String str);
    }

    public i5(com.applovin.impl.sdk.k kVar, b bVar) {
        super("TaskFetchDeveloperUri", kVar);
        this.g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strValueOf = String.valueOf(((w4) this).a.B().D().get("package_name"));
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.a(((w4) this).b, "Looking up developer URI for package name: " + strValueOf);
        }
        ((w4) this).a.q0().a(new a(com.applovin.impl.sdk.network.a.a(((w4) this).a).c("GET").b("https://play.google.com/store/apps/details?id=" + strValueOf).a("").a(false).a(), ((w4) this).a));
    }
}
