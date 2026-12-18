package com.fyber.inneractive.sdk.player.controller;

import android.view.View;
import com.fyber.inneractive.sdk.config.X;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.H;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class w extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f148a;

    public final void a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        z zVar = this.f148a;
        zVar.getClass();
        sb.append(IAlog.a(zVar));
        sb.append("web view callback: onSuspiciousNoUserWebActionDetected");
        IAlog.a(sb.toString(), new Object[0]);
        F f = this.f148a.g;
        if (f != null) {
            f.a(str, str2);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.B
    public final void b() {
        z zVar = this.f148a;
        if (zVar.g != null) {
            com.fyber.inneractive.sdk.player.ui.t tVar = zVar.d;
            this.f148a.g.a(tVar != null ? tVar.getEndCardView() : null);
        }
    }

    public w(z zVar) {
        this.f148a = zVar;
    }

    @Override // com.fyber.inneractive.sdk.web.B
    public final void c() {
        z zVar = this.f148a;
        if (zVar.g != null) {
            com.fyber.inneractive.sdk.player.ui.t tVar = zVar.d;
            this.f148a.g.a(tVar != null ? tVar.getEndCardView() : null);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.B
    public final void d() {
        z zVar = this.f148a;
        zVar.getClass();
        IAlog.a("%sweb view callback: onClickedAndOpen", new Object[]{IAlog.a(zVar)});
        this.f148a.a(X.COMPANION.a());
        z zVar2 = this.f148a;
        if (zVar2.g != null) {
            com.fyber.inneractive.sdk.player.f fVar = zVar2.f151a;
            if (fVar != null) {
                com.fyber.inneractive.sdk.flow.endcard.b bVarA = ((com.fyber.inneractive.sdk.player.n) fVar).t.b.a();
                if (bVarA instanceof com.fyber.inneractive.sdk.flow.endcard.c) {
                    fVar.a((com.fyber.inneractive.sdk.flow.endcard.c) bVarA, VideoClickOrigin.COMPANION, new com.fyber.inneractive.sdk.model.vast.x[]{com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK});
                }
            }
            IAlog.d("AD_CLICKED", new Object[0]);
            this.f148a.g.e();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.B
    public final void onClose() {
        F f = this.f148a.g;
        if (f != null) {
            f.i();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.B
    public final void b(boolean z) {
        z zVar = this.f148a;
        zVar.getClass();
        IAlog.a("%sonCustomCloseButtonAvailableEnabled : %s", new Object[]{IAlog.a(zVar), Boolean.valueOf(z)});
        F f = this.f148a.g;
        if (f == null || !z) {
            return;
        }
        f.f();
    }

    public final com.fyber.inneractive.sdk.util.C a(String str, g0 g0Var) {
        z zVar = this.f148a;
        zVar.getClass();
        IAlog.a("%sweb view callback: onClicked", new Object[]{IAlog.a(zVar)});
        this.f148a.a(X.COMPANION.a());
        z zVar2 = this.f148a;
        if (zVar2.g != null) {
            com.fyber.inneractive.sdk.player.f fVar = zVar2.f151a;
            if (fVar != null) {
                com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) fVar;
                com.fyber.inneractive.sdk.flow.endcard.j jVar = nVar.t;
                com.fyber.inneractive.sdk.flow.endcard.b bVarA = jVar.b.a();
                Object obj = bVarA;
                if (bVarA != null) {
                    boolean zI = bVarA.i();
                    obj = bVarA;
                    if (zI) {
                        com.fyber.inneractive.sdk.flow.endcard.c cVar = (com.fyber.inneractive.sdk.flow.endcard.c) jVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Other);
                        obj = cVar;
                        if (cVar == null) {
                            com.fyber.inneractive.sdk.flow.endcard.c cVar2 = (com.fyber.inneractive.sdk.flow.endcard.c) jVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Html);
                            obj = cVar2;
                            if (cVar2 == null) {
                                com.fyber.inneractive.sdk.flow.endcard.c cVar3 = (com.fyber.inneractive.sdk.flow.endcard.c) jVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Iframe);
                                obj = cVar3;
                                if (cVar3 == null) {
                                    obj = (com.fyber.inneractive.sdk.flow.endcard.c) jVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Static);
                                }
                            }
                        }
                    }
                }
                com.fyber.inneractive.sdk.flow.endcard.b bVarA2 = nVar.t.b.a();
                com.fyber.inneractive.sdk.model.vast.x xVar = com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK;
                com.fyber.inneractive.sdk.response.i iVar = obj instanceof com.fyber.inneractive.sdk.response.i ? (com.fyber.inneractive.sdk.response.i) obj : null;
                List listA = iVar != null ? iVar.a(xVar) : null;
                if (listA != null && !listA.isEmpty()) {
                    fVar.a((com.fyber.inneractive.sdk.response.i) obj, VideoClickOrigin.COMPANION, new com.fyber.inneractive.sdk.model.vast.x[]{xVar});
                } else {
                    this.f148a.getClass();
                    if ((bVarA2 instanceof com.fyber.inneractive.sdk.flow.endcard.o) && ((com.fyber.inneractive.sdk.flow.endcard.o) bVarA2).h.b > 0) {
                        nVar.a(nVar.p, VideoClickOrigin.COMPANION, new com.fyber.inneractive.sdk.model.vast.x[]{xVar});
                    }
                }
            }
            IAlog.d("AD_CLICKED", new Object[0]);
            com.fyber.inneractive.sdk.player.ui.t tVar = this.f148a.d;
            if (tVar != null) {
                tVar.e();
            }
            return this.f148a.g.a(str, g0Var, false);
        }
        return new com.fyber.inneractive.sdk.util.C(com.fyber.inneractive.sdk.util.F.FAILED, new Exception("mListener is null, internal SDK fatal error"));
    }

    public final void a() {
        F f = this.f148a.g;
        if (f != null) {
            f.h();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.B
    public final boolean a(String str) {
        View endCardView = this.f148a.d.getEndCardView();
        F f = this.f148a.g;
        if (f == null) {
            return false;
        }
        f.a(endCardView, str);
        return true;
    }

    @Override // com.fyber.inneractive.sdk.web.B
    public final void a(IAmraidWebViewController.MraidVideoFailedToDisplayError mraidVideoFailedToDisplayError) {
        F f = this.f148a.g;
        if (f != null) {
            f.onPlayerError();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.B
    public final void a(boolean z, Orientation orientation) {
        z zVar = this.f148a;
        zVar.getClass();
        IAlog.a("%sonOrientationProperties: allowOrientationChange: %s, forceOrientationType: %s", new Object[]{IAlog.a(zVar), Boolean.valueOf(z), orientation.toString()});
        F f = this.f148a.g;
        if (f != null) {
            f.a(z, orientation);
        }
    }
}
