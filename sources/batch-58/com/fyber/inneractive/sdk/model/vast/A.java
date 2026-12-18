package com.fyber.inneractive.sdk.model.vast;

import com.fyber.inneractive.sdk.util.x0;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class A extends g {
    public String i;

    public static A c(Node node) {
        A a = new A();
        super.b(node);
        a.i = x0.a(x0.d(node, "VASTAdTagURI"));
        return a;
    }

    public A() {
        this.f = 1;
    }
}
