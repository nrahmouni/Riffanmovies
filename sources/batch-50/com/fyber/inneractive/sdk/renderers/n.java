package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.network.B;
import com.fyber.inneractive.sdk.player.controller.A;
import com.fyber.inneractive.sdk.player.controller.z;
import com.fyber.inneractive.sdk.util.C;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.g0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class n implements A {
    public final /* synthetic */ o a;

    public final void a(String str, String str2) {
        o oVar = this.a;
        oVar.getClass();
        IAlog.a("%s ad view video ad renderer callback: onSuspiciousNoUserWebActionDetected", IAlog.a(oVar));
        ViewGroup viewGroup = this.a.p;
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        o oVar2 = this.a;
        if (oVar2.u) {
            IAlog.a("%s redirect already reported for this ad", IAlog.a(oVar2));
            return;
        }
        B.a(oVar2.p.getContext(), str, str2, ((com.fyber.inneractive.sdk.flow.A) this.a).b);
        o oVar3 = this.a;
        oVar3.u = true;
        IAlog.a("%s reporting auto redirect", IAlog.a(oVar3));
    }

    public final void a(boolean z) {
    }

    public final void a(boolean z, Orientation orientation) {
    }

    public final void c() {
    }

    public final void e() {
    }

    public final void f() {
    }

    public final void i() {
    }

    public n(o oVar) {
        this.a = oVar;
    }

    public final void h() {
        this.a.a(new WebViewRendererProcessHasGoneError());
    }

    public final void j() {
        o oVar = this.a;
        S s = (S) ((com.fyber.inneractive.sdk.flow.A) oVar).b;
        if (s.j) {
            return;
        }
        s.j = true;
        oVar.C();
    }

    public final com.fyber.inneractive.sdk.ignite.m o() {
        return com.fyber.inneractive.sdk.ignite.m.NONE;
    }

    public final void onCompleted() {
        com.fyber.inneractive.sdk.player.ui.m mVar;
        o oVar = this.a;
        VideoContentListener videoContentListener = oVar.n;
        if (videoContentListener == null || (mVar = oVar.l) == null || !((com.fyber.inneractive.sdk.player.ui.e) mVar).e) {
            return;
        }
        videoContentListener.onCompleted();
    }

    public final void onPlayerError() {
        com.fyber.inneractive.sdk.player.ui.m mVar;
        o oVar = this.a;
        VideoContentListener videoContentListener = oVar.n;
        if (videoContentListener == null || (mVar = oVar.l) == null || !((com.fyber.inneractive.sdk.player.ui.e) mVar).e) {
            return;
        }
        videoContentListener.onPlayerError();
    }

    public final void onProgress(int i, int i2) {
        com.fyber.inneractive.sdk.player.ui.m mVar;
        o oVar = this.a;
        VideoContentListener videoContentListener = oVar.n;
        if (videoContentListener == null || (mVar = oVar.l) == null || !((com.fyber.inneractive.sdk.player.ui.e) mVar).e) {
            return;
        }
        videoContentListener.onProgress(i, i2);
    }

    public final void a(View view, String str) {
        if (view != null) {
            Context contextC = this.a.c(view);
            InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(contextC, str);
            this.a.a(contextC, Float.NaN, Float.NaN);
        }
    }

    public final C a(g0 g0Var, com.fyber.inneractive.sdk.util.g gVar) {
        Context context;
        com.fyber.inneractive.sdk.response.e eVar;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        o oVar = this.a;
        if (oVar.l.getContext() == null) {
            context = com.fyber.inneractive.sdk.util.o.a;
        } else {
            context = this.a.l.getContext();
        }
        x xVar = ((com.fyber.inneractive.sdk.flow.A) this.a).b;
        return oVar.a(context, (xVar == null || (eVar = ((x) ((S) xVar)).b) == null || (bVar = ((com.fyber.inneractive.sdk.response.g) eVar).O) == null) ? null : bVar.b, g0Var, gVar);
    }

    public final C a(String str, g0 g0Var, boolean z) {
        v vVar;
        x xVar;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        if (TextUtils.isEmpty(str) && (xVar = ((com.fyber.inneractive.sdk.flow.A) this.a).b) != null) {
            com.fyber.inneractive.sdk.response.e eVar = ((x) ((S) xVar)).b;
            str = (eVar == null || (bVar = ((com.fyber.inneractive.sdk.response.g) eVar).O) == null) ? null : bVar.b;
        }
        o oVar = this.a;
        z zVar = oVar.m;
        if (zVar == null && (vVar = oVar.q) != null) {
            zVar = vVar.a;
        }
        com.fyber.inneractive.sdk.flow.endcard.j jVarI = zVar != null ? zVar.i() : null;
        com.fyber.inneractive.sdk.flow.endcard.b bVarA = jVarI != null ? jVarI.b.a() : null;
        if (bVarA instanceof com.fyber.inneractive.sdk.flow.endcard.c) {
            String str2 = ((com.fyber.inneractive.sdk.flow.endcard.c) bVarA).g.g;
            if (!TextUtils.isEmpty(str2)) {
                str = str2;
            }
        }
        o oVar2 = this.a;
        return oVar2.a(oVar2.c(oVar2.p), str, g0Var, z ? com.fyber.inneractive.sdk.util.g.DEFAULT_ENDCARD : com.fyber.inneractive.sdk.util.g.VAST_ENDCARD);
    }

    public final void a(View view) {
        o oVar = this.a;
        if (((com.fyber.inneractive.sdk.flow.A) oVar).c != null) {
            oVar.a(oVar.c(view), Float.NaN, Float.NaN);
        }
    }
}
