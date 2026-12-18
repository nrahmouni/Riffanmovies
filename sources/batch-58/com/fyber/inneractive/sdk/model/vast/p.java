package com.fyber.inneractive.sdk.model.vast;

import com.fyber.inneractive.sdk.util.x0;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class p extends g {
    public static p c(Node node) {
        p pVar = new p();
        super.b(node);
        x0.a(x0.d(node, "AdTitle"));
        x0.a(x0.d(node, "Description"));
        return pVar;
    }
}
