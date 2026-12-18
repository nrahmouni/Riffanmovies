package com.fyber.inneractive.sdk.flow.endcard;

import com.fyber.inneractive.sdk.config.IAConfigManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g {
    public final com.fyber.inneractive.sdk.config.o a;
    public final int b;

    public final void a(b bVar, boolean z) {
        int iB;
        if (bVar.j()) {
            iB = z ? this.a.b("d_e_pl_dl_pl", this.b, 0) : this.a.b("d_e_pl", this.b, 0);
        } else {
            iB = z ? this.a.b("d_e_npl_dl_npl", this.b, 0) : this.a.b("d_e_npl", this.b, 0);
        }
        bVar.f = iB;
    }

    public g() {
        com.fyber.inneractive.sdk.config.o oVar = IAConfigManager.O.u.b;
        this.a = oVar;
        this.b = oVar.a("vast_endcard_x_delay", 5, 0);
    }

    public final void a(b bVar, boolean z, boolean z2) {
        int iB;
        if (!z) {
            iB = this.a.b("d_e_def", this.b, 0);
        } else if (z2) {
            iB = this.a.b("d_e_pl_dl_dl", this.b, 0);
        } else {
            iB = this.a.b("d_e_npl_dl_dl", this.b, 0);
        }
        bVar.f = iB;
    }
}
