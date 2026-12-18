package com.safedk.android.a;

import com.safedk.android.analytics.brandsafety.k;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a {
    private static final String b = "AwsS3UploadImage";
    k.a a;
    private int c;
    private String d;
    private String e;

    public a(String str, String str2, int i, k.a aVar) {
        this.c = i;
        this.d = str;
        this.e = str2;
        this.a = aVar;
        Logger.d(b, "AwsS3UploadImage object created, Image path=" + str + ", hash=" + str2 + ", params =" + aVar.toString());
    }

    public C0007a a() {
        C0007a c0007a;
        if (this.d == null) {
            Logger.d(b, "Image file to upload is null");
            return null;
        }
        try {
            String str = this.a.f() + "/";
            Logger.d(b, "About to upload image to " + str + ", prefix=" + this.a.d() + ",Image path: " + this.d);
            c cVar = new c("POST", str, "UTF-8", this.c, new HashMap());
            File file = new File(this.d);
            if (!file.exists()) {
                Logger.d(b, "Image file to upload not found " + this.d);
                c0007a = null;
            } else {
                cVar.a("key", this.a.d() + "/" + this.e + ".jpg");
                cVar.a("AWSAccessKeyId", this.a.a());
                cVar.a("acl", this.a.g());
                cVar.a("Content-Type", "image/jpeg");
                cVar.a("policy", this.a.b());
                cVar.a("signature", this.a.c());
                cVar.a("x-amz-server-side-encryption", this.a.j());
                cVar.a("X-Amz-Credential", this.a.k());
                cVar.a("X-Amz-Algorithm", this.a.h());
                cVar.a("X-Amz-Date", this.a.i());
                cVar.a("file", file);
                cVar.a();
                String str2 = this.a.f() + "/" + this.a.d() + "/" + this.e + ".jpg";
                Logger.d(b, "Image uploaded successfully");
                c0007a = new C0007a(str2, cVar.b(), this.e);
            }
            return c0007a;
        } catch (IOException e) {
            Logger.d(b, "IOException when uploading image file " + this.d + " : " + e.getMessage(), e);
            return null;
        } catch (Throwable th) {
            Logger.e(b, "Failed to upload image file " + this.d + " : " + th.getMessage(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.safedk.android.a.a$a, reason: collision with other inner class name */
    public class C0007a {
        private String b;
        private int c;
        private String d;

        C0007a(String str, int i, String str2) {
            this.b = str;
            this.c = i;
            this.d = str2;
        }

        public String a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }

        public String c() {
            return this.d;
        }
    }
}
