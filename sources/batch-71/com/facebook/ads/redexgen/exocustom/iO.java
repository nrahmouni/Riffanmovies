package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import com.facebook.ads.redexgen.X.Vt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class iO extends Vt {
    public final /* synthetic */ iN A00;
    public final /* synthetic */ Map A01;
    public final /* synthetic */ Map A02;

    public iO(iN iNVar, Map map, Map map2) {
        this.A00 = iNVar;
        this.A02 = map;
        this.A01 = map2;
    }

    public final void A07() {
        if (!TextUtils.isEmpty(this.A00.A01.A7G())) {
            HashMap map = new HashMap();
            Map<String, String> extraData = this.A02;
            map.putAll(extraData);
            Map<String, String> extraData2 = this.A01;
            map.putAll(extraData2);
            this.A00.A0A.A0A().ABT(this.A00.A01.A7G(), map);
        }
    }
}
