package com.safedk.android.analytics.brandsafety;

import android.os.Bundle;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class k {
    private static final String A = "policy";
    private static final String B = "s3_key_prefix";
    private static final String C = "image_id";
    private static final String D = "Content-Type";
    private static final String E = ".jpg";
    private static k F = null;
    private static final Object G = new Object();
    public static final String a = "original_url";
    public static final String b = "resolved_url";
    public static final String c = "fingerprint";
    public static final String d = "sdk_uuid";
    public static final String e = "impression_id";
    public static final String f = "package";
    private static final String g = "ImageUploadManager";
    private static final String h = "type";
    private static final String i = "hash";
    private static final String j = "sdk";
    private static final String k = "keys";
    private static final String l = "images_to_upload";
    private static final String m = "images_to_discard";
    private static final String n = "s3_access_tokens";
    private static final String o = "resolve_urls";
    private static final String p = "url";
    private static final String q = "base_url";
    private static final String r = "attributes";
    private static final String s = "bucket";
    private static final String t = "x-amz-date";
    private static final String u = "signature";
    private static final String v = "AWSAccessKeyId";
    private static final String w = "acl";
    private static final String x = "x-amz-server-side-encryption";
    private static final String y = "x-amz-algorithm";
    private static final String z = "x-amz-credential";

    private k() {
        b();
    }

    private void b() {
        AppLovinBridge.registerListener("v1/events", new com.safedk.android.analytics.b() { // from class: com.safedk.android.analytics.brandsafety.k.1
            public void a(String str, Bundle bundle) {
                Logger.d(k.g, "Response received");
                k.this.a(bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        try {
            Logger.d(g, "Response from server: " + bundle.toString());
            String string = null;
            String string2 = null;
            String string3 = null;
            String string4 = null;
            String string5 = null;
            String string6 = null;
            String string7 = null;
            String string8 = null;
            String string9 = null;
            String string10 = null;
            String string11 = null;
            if (bundle.containsKey(n)) {
                Bundle bundle2 = bundle.getBundle(n);
                Logger.d(g, "s3AccessTokens=" + bundle2.toString());
                string = bundle2.getString(q);
                Bundle bundle3 = bundle2.getBundle(r);
                string2 = bundle3.getString(s);
                string3 = bundle3.getString(t);
                string4 = bundle3.getString(u);
                string5 = bundle3.getString(v);
                string6 = bundle3.getString(w);
                string7 = bundle3.getString(x);
                string8 = bundle3.getString(y);
                string9 = bundle3.getString(z);
                string10 = bundle3.getString(A);
                string11 = bundle3.getString(D);
                Logger.d(g, "s3 credentials collected");
            }
            ArrayList arrayList = new ArrayList();
            if (bundle.containsKey(l)) {
                ArrayList<String> stringArrayList = bundle.getStringArrayList(l);
                Logger.d(g, "imagesToUploadArrayList=" + stringArrayList.toString());
                for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
                    Bundle bundle4 = (Bundle) stringArrayList.get(i2);
                    String string12 = bundle4.getString(c);
                    String string13 = bundle4.getString("image_id");
                    String string14 = bundle4.getString(B);
                    Logger.d(g, "imagesToUploadBundle item : fingerprint=" + string12 + ", imageId=" + string13 + ", s3KeyPrefix=" + string14);
                    a aVar = new a(string5, string10, string4, string14, string2, string, string5, string6, string8, string3, string7, string9, string11);
                    c cVarH = com.safedk.android.analytics.brandsafety.b.h(string13);
                    if (cVarH != null) {
                        Logger.d(g, "Image for upload added : " + string14);
                        arrayList.add(new b(cVarH.p, string13, aVar, string12));
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    b bVar = (b) arrayList.get(i3);
                    if (bVar.a != null) {
                        com.safedk.android.analytics.brandsafety.a aVarA = SafeDK.getInstance().a(bVar.a);
                        if (aVarA != null) {
                            Logger.d(g, "Executing image upload request for ad type " + bVar.a.name());
                            aVarA.a(bVar.c, bVar.b, bVar.d);
                        } else {
                            Logger.d(g, "Upload: finder not found for ad type " + bVar.a.name());
                        }
                    } else {
                        Logger.d(g, "Upload: finder not found for ad type null");
                    }
                }
            }
            if (bundle.containsKey(o)) {
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList(o);
                Logger.d(g, "clickUrlsToResolveArrayList=" + stringArrayList2.toString());
                for (int i4 = 0; i4 < stringArrayList2.size(); i4++) {
                    Bundle bundle5 = (Bundle) stringArrayList2.get(i4);
                    String string15 = bundle5.getString(c);
                    String string16 = bundle5.getString(d);
                    String string17 = bundle5.getString(e);
                    String string18 = bundle5.getString("url");
                    Logger.d(g, "clickUrlsToResolveBundle item : fingerprint=" + string15 + ", url=" + string18);
                    if (string15 != null && string18 != null) {
                        i.a().a(string18, string15, string16, string17);
                    } else {
                        Logger.d(g, "fingerprint and url are null, skipping");
                    }
                }
            }
            if (bundle.containsKey(m)) {
                ArrayList<String> stringArrayList3 = bundle.getStringArrayList(m);
                Logger.d(g, "Images to discard : " + stringArrayList3.toString());
                for (String str : stringArrayList3) {
                    c cVarH2 = com.safedk.android.analytics.brandsafety.b.h(str);
                    if (cVarH2 != null) {
                        com.safedk.android.analytics.brandsafety.a aVarA2 = SafeDK.getInstance().a(cVarH2.p);
                        if (aVarA2 != null) {
                            Logger.d(g, "Executing image discard request for hash " + str);
                            aVarA2.d(str);
                        } else {
                            Logger.d(g, "Discard : finder not found for image id " + str);
                        }
                    }
                }
            }
            if (bundle.isEmpty() || !bundle.containsKey(l)) {
                c();
            }
        } catch (Throwable th) {
            Logger.e(g, "Failed to handle response from server", th);
            new CrashReporter().caughtException(th);
        }
    }

    private void c() {
        Iterator<com.safedk.android.analytics.brandsafety.b> it = SafeDK.getInstance().x().values().iterator();
        while (it.hasNext()) {
            it.next().b((l) null);
        }
    }

    public static synchronized k a() {
        if (F == null) {
            F = new k();
        }
        return F;
    }

    public class a {
        String a;
        String b;
        String c;
        String d;
        String e;
        String f;
        String g;
        String h;
        String i;
        String j;
        String k;
        String l;
        String m;

        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
            this.h = str8;
            this.i = str9;
            this.j = str10;
            this.k = str11;
            this.l = str12;
            this.m = str13;
            Logger.d(k.g, "AwsUploadParams ctor, awsAccessKey=" + str + ", keyPrefix=" + str4 + ", bucket=" + str5);
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.f;
        }

        public String g() {
            return this.h;
        }

        public String h() {
            return this.i;
        }

        public String i() {
            return this.j;
        }

        public String j() {
            return this.k;
        }

        public String k() {
            return this.l;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("BaseUrl=" + this.f + ", keyPrefix = " + this.d);
            return sb.toString();
        }
    }

    class b implements Comparable {
        BrandSafetyUtils.AdType a;
        String b;
        a c;
        String d;

        b(BrandSafetyUtils.AdType adType, String str, a aVar, String str2) {
            this.a = adType;
            this.b = str;
            this.c = aVar;
            this.d = str2;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object compareTo) {
            return this.a.ordinal() - ((b) compareTo).a.ordinal();
        }
    }
}
