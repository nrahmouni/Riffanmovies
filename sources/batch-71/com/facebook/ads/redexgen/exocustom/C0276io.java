package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.MJ;
import com.facebook.ads.redexgen.X.MK;
import com.facebook.ads.redexgen.X.ML;
import java.util.Collection;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0276io implements MK {
    public final /* synthetic */ dL A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public C0276io(JSONObject jSONObject, dL dLVar, String str) {
        this.A02 = jSONObject;
        this.A00 = dLVar;
        this.A01 = str;
    }

    public final String A7G() {
        return this.A01;
    }

    public final Collection<String> A7h() {
        return ML.A03(this.A00, this.A02);
    }

    public final MJ A8C() {
        return ML.A00(this.A02);
    }
}
