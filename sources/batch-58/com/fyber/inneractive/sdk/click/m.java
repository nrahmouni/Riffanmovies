package com.fyber.inneractive.sdk.click;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.network.E;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class m implements E {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ r c;

    public m(r rVar, String str, String str2) {
        this.c = rVar;
        this.a = str;
        this.b = str2;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        c cVar = (c) obj;
        if (this.c.e) {
            return;
        }
        if (exc != null) {
            r.a(this.c, null, this.a, this.b, exc);
            return;
        }
        if (cVar != null) {
            String str = this.a;
            if (cVar.a.size() > 1) {
                ArrayList arrayList = cVar.a;
                str = (String) arrayList.get(arrayList.size() - 1);
            }
            b bVarA = this.c.a(str);
            if ((bVarA == null || bVarA.a == q.FAILED) && !TextUtils.isEmpty(cVar.b)) {
                r rVar = this.c;
                rVar.getClass();
                for (String str2 : cVar.a) {
                    if (!TextUtils.equals(str2, str)) {
                        rVar.f.add(new j(str2, true, q.INTERNAL_REDIRECT, null));
                    }
                }
                r.a(this.c, cVar.b, str, this.b, null);
                return;
            }
            r rVar2 = this.c;
            rVar2.getClass();
            for (String str3 : cVar.a) {
                if (!TextUtils.equals(str3, str)) {
                    rVar2.f.add(new j(str3, false, q.INTERNAL_REDIRECT, null));
                }
            }
            if (this.c.f.size() == 0) {
                this.c.f.add(new j(str, false, q.INTERNAL_REDIRECT, null));
            }
            this.c.a(r.a(str, "followRedirects", "Invalid response"));
        }
    }
}
