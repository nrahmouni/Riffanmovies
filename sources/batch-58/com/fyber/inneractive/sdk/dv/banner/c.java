package com.fyber.inneractive.sdk.dv.banner;

import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.interfaces.d;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;
import com.google.android.gms.ads.AdView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c extends A implements d {
    public ViewGroup k;

    public final void a(int i) {
    }

    public final void a(ViewGroup viewGroup) {
        x xVar;
        if (((A) this).a == null) {
            IAlog.f("%sYou must set the spot to render before calling renderAd", new Object[]{IAlog.a(this)});
            return;
        }
        if (viewGroup == null || (xVar = ((A) this).b) == null) {
            return;
        }
        b bVar = (b) xVar;
        if (((com.fyber.inneractive.sdk.dv.a) bVar).i != null) {
            ((com.fyber.inneractive.sdk.dv.a) bVar).h = this;
            if (bVar.j) {
                u();
                bVar.j = false;
            }
            this.k = viewGroup;
            viewGroup.addView((View) ((com.fyber.inneractive.sdk.dv.a) ((b) ((A) this).b)).i);
        }
    }

    public final void l() {
    }

    public final void p() {
    }

    public final void q() {
    }

    public final boolean b(View view) {
        ViewGroup viewGroup = this.k;
        return viewGroup != null && viewGroup.equals(view);
    }

    public final int d() {
        Object obj;
        x xVar = ((A) this).b;
        if (xVar == null || (obj = ((com.fyber.inneractive.sdk.dv.a) ((b) xVar)).i) == null || ((AdView) obj).getAdSize() == null) {
            return 0;
        }
        return o.a(((AdView) ((com.fyber.inneractive.sdk.dv.a) ((b) ((A) this).b)).i).getAdSize().getWidth());
    }

    public final void destroy() {
        x xVar = ((A) this).b;
        if (xVar != null) {
            Object obj = ((com.fyber.inneractive.sdk.dv.a) ((b) xVar)).i;
            if (obj != null) {
                ((AdView) obj).destroy();
            }
            b bVar = (b) ((A) this).b;
            ((com.fyber.inneractive.sdk.dv.a) bVar).g = null;
            ((com.fyber.inneractive.sdk.dv.a) bVar).i = null;
        }
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.k = null;
        }
        super.destroy();
    }

    public final int n() {
        Object obj;
        x xVar = ((A) this).b;
        if (xVar == null || (obj = ((com.fyber.inneractive.sdk.dv.a) ((b) xVar)).i) == null || ((AdView) obj).getAdSize() == null) {
            return 0;
        }
        return o.a(((AdView) ((com.fyber.inneractive.sdk.dv.a) ((b) ((A) this).b)).i).getAdSize().getHeight());
    }

    public final void s() {
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.k = null;
        }
    }

    public final View x() {
        return this.k;
    }

    public final void u() {
        i iVar;
        L l;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar;
        C();
        x xVar = ((A) this).b;
        if (xVar != null && (iVar = (i) ((x) ((b) xVar)).b) != null) {
            b(iVar);
            T t = ((x) ((b) ((A) this).b)).d;
            if (t != null && (l = ((S) t).c) != null) {
                com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION;
                if (l.b == UnitDisplayType.MRECT) {
                    cVar = com.fyber.inneractive.sdk.cache.session.enums.c.RECTANGLE_DISPLAY;
                } else {
                    cVar = com.fyber.inneractive.sdk.cache.session.enums.c.BANNER_DISPLAY;
                }
                A.a(aVar, cVar);
            }
        }
    }

    public final boolean a(x xVar) {
        return xVar instanceof com.fyber.inneractive.sdk.dv.a;
    }
}
