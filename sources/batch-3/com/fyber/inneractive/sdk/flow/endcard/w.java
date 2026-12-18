package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.flow.V;
import com.fyber.inneractive.sdk.network.F;
import com.fyber.inneractive.sdk.network.L;
import com.fyber.inneractive.sdk.network.U;
import com.fyber.inneractive.sdk.network.e0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w extends c {
    public final com.fyber.inneractive.sdk.model.vast.k h;
    public final ArrayList i;

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final void a(F f) {
        com.fyber.inneractive.sdk.model.vast.k kVar = this.h;
        int i = u.a[kVar.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            IAlog.f("%s Invalid static type: %s", new Object[]{IAlog.a(this), kVar});
            return;
        }
        String str = this.g.f;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IAlog.c("%s load Static End-Card image %s", new Object[]{this.a, str});
        m();
        e0 e0Var = new e0(new v(this, (x) f()), str, ((com.fyber.inneractive.sdk.flow.x) this.c.b).c);
        this.i.add(e0Var);
        ((L) f).b(e0Var);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b
    public final l c() {
        return new x(this);
    }

    public w(V v, com.fyber.inneractive.sdk.model.vast.c cVar, int i) {
        super(v, cVar, i);
        this.i = new ArrayList();
        this.h = cVar.b;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.b, com.fyber.inneractive.sdk.flow.endcard.l
    public final void destroy() {
        super.destroy();
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((U) it.next()).a = true;
        }
        this.i.clear();
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.c, com.fyber.inneractive.sdk.flow.endcard.b
    public final boolean k() {
        if (super.k() && ((x) f()).c != null) {
            return true;
        }
        return false;
    }
}
