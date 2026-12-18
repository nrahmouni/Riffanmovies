package com.fyber.inneractive.sdk.mraid;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.I;
import com.fyber.inneractive.sdk.web.k0;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class r extends AbstractC0007e {
    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0008f
    public final void a() {
        String str = (String) this.b.get("uri");
        if (TextUtils.isEmpty(str)) {
            this.c.a(k.PLAY_VIDEO, "Video can't be played with null or empty URL");
            return;
        }
        k0 k0Var = ((com.fyber.inneractive.sdk.web.i) ((IAmraidWebViewController) this.c)).g;
        if (k0Var != null) {
            ((com.fyber.inneractive.sdk.web.B) k0Var).a(str);
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.AbstractC0007e
    public final String c() {
        return (String) this.b.get("uri");
    }

    public r(LinkedHashMap linkedHashMap, I i, g0 g0Var) {
        super(linkedHashMap, i, g0Var);
    }
}
