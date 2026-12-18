package com.fyber.inneractive.sdk.model.vast;

import com.fyber.inneractive.sdk.util.x0;
import java.util.ArrayList;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class u {
    public String a;
    public ArrayList b;

    public static u a(Node node) {
        f fVar;
        u uVar = new u();
        uVar.a = x0.b(node, "version");
        ArrayList<Node> arrayListC = x0.c(node, "Ad");
        if (!arrayListC.isEmpty()) {
            uVar.b = new ArrayList();
            for (Node node2 : arrayListC) {
                if (node2 == null) {
                    fVar = null;
                } else {
                    f fVar2 = new f();
                    fVar2.a = x0.b(node2, "id");
                    Node nodeD = x0.d(node2, "Wrapper");
                    if (nodeD != null) {
                        fVar2.b = A.c(nodeD);
                    }
                    Node nodeD2 = x0.d(node2, "InLine");
                    if (nodeD2 != null) {
                        fVar2.c = p.c(nodeD2);
                    }
                    fVar = fVar2;
                }
                uVar.b.add(fVar);
            }
        }
        return uVar;
    }

    public final String toString() {
        return new StringBuilder("Vast: version - " + this.a + "\nAds: ").toString();
    }
}
