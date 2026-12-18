package com.fyber.inneractive.sdk.web;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class j0 extends i {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final C G;
    public com.fyber.inneractive.sdk.measurement.e H;
    public com.fyber.inneractive.sdk.measurement.tracker.f I;
    public final f0 J;
    public final g0 K;
    public final h0 L;
    public final i0 M;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public final void a(ArrayList arrayList) {
        if (((i) this).b != null) {
            String string = arrayList.toString();
            if (string.length() < 2) {
                return;
            }
            String str = "{" + string.substring(1, string.length() - 1) + "}";
            ((i) this).b.a("window.mraidbridge.fireChangeEvent(" + str + ");");
            IAlog.e("Fire changes: %s", new Object[]{str});
        }
    }

    public void j() {
        m mVar = ((i) this).b;
        if (mVar != null) {
            mVar.a("window.mraidbridge.fireReadyEvent();");
        }
    }

    public void k() {
        ArrayList arrayList = new ArrayList();
        m mVar = ((i) this).b;
        if (mVar == null || mVar.getScaleX() == 1.0f || ((i) this).b.getScaleY() == 1.0f) {
            arrayList.add(new com.fyber.inneractive.sdk.mraid.C(this.w, this.x));
            arrayList.add(new com.fyber.inneractive.sdk.mraid.A(this.u, this.v));
        } else {
            int widthDp = ((i) this).b.getWidthDp();
            int heightDp = ((i) this).b.getHeightDp();
            arrayList.add(new com.fyber.inneractive.sdk.mraid.C(widthDp, heightDp));
            arrayList.add(new com.fyber.inneractive.sdk.mraid.A(widthDp, heightDp));
        }
        m mVar2 = ((i) this).b;
        int iB = com.fyber.inneractive.sdk.util.o.b(mVar2 != null ? mVar2.getWidth() : this.u);
        m mVar3 = ((i) this).b;
        arrayList.add(new com.fyber.inneractive.sdk.mraid.z(iB, com.fyber.inneractive.sdk.util.o.b(mVar3 != null ? mVar3.getHeight() : this.v)));
        a(arrayList);
        a(new com.fyber.inneractive.sdk.mraid.D(com.fyber.inneractive.sdk.mraid.F.DEFAULT));
    }

    public final void l() {
        m mVar = ((i) this).b;
        if (mVar != null) {
            this.C = true;
            if (this.A) {
                mVar.getSettings().setMediaPlaybackRequiresUserGesture(false);
            }
            com.fyber.inneractive.sdk.util.r.b.postDelayed(this.J, 0L);
        }
    }

    public boolean m() {
        C c = this.G;
        return c != null && c.equals(C.INTERSTITIAL);
    }

    public void n() {
        m mVar;
        if (this.C && this.D && this.A && (mVar = ((i) this).b) != null) {
            mVar.a("FyberMraidVideoController.play()");
            i0 i0Var = this.M;
            if (i0Var != null) {
                com.fyber.inneractive.sdk.util.r.b.postDelayed(i0Var, 5000L);
            }
            if (this.E) {
                ((i) this).b.a("FyberMraidVideoController.mute(true)");
            }
        }
    }

    public void setAdDefaultSize(int i, int i2) {
        this.y = i;
        this.z = i2;
    }

    public void setAutoplayMRAIDVideos(boolean z) {
        this.A = z;
    }

    public void setCenteringTagsRequired(boolean z) {
        this.B = z;
    }

    public j0(boolean z, C c, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(z, rVar);
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.z = -1;
        this.A = false;
        this.B = true;
        this.C = false;
        this.D = false;
        this.E = false;
        this.I = null;
        this.J = new f0(this);
        this.K = new g0(this);
        this.L = new h0(this);
        this.M = new i0(this);
        this.G = c;
    }

    public final void a(com.fyber.inneractive.sdk.mraid.y yVar) {
        if (((i) this).b != null) {
            String str = "{" + yVar.toString() + "}";
            ((i) this).b.a("window.mraidbridge.fireChangeEvent(" + str + ");");
            IAlog.e("Fire changes: %s", new Object[]{str});
        }
    }

    public void a(Context context, boolean z) {
        Window window;
        Window window2;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (context != null) {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        }
        Rect rect = new Rect();
        boolean z2 = context instanceof Activity;
        if (z2 && (window2 = ((Activity) context).getWindow()) != null) {
            window2.getDecorView().getWindowVisibleDisplayFrame(rect);
        }
        int i = rect.top;
        View viewFindViewById = (!z2 || (window = ((Activity) context).getWindow()) == null) ? null : window.findViewById(R.id.content);
        int top = viewFindViewById != null ? viewFindViewById.getTop() - i : 0;
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        double d = i2;
        double d2 = 160.0d / ((double) displayMetrics.densityDpi);
        int widthDp = (int) (d2 * d);
        int heightDp = (int) (d2 * ((double) i3));
        int iA = (i3 - i) - top;
        m mVar = ((i) this).b;
        if (mVar != null && mVar.getScaleX() != 1.0f && ((i) this).b.getScaleY() != 1.0f) {
            widthDp = ((i) this).b.getWidthDp();
            heightDp = ((i) this).b.getHeightDp();
            iA = (com.fyber.inneractive.sdk.util.o.a(((i) this).b.getHeightDp()) - i) - top;
            this.u = this.w;
        } else {
            this.u = (int) ((160.0d / ((double) displayMetrics.densityDpi)) * d);
        }
        this.v = (int) ((160.0d / ((double) displayMetrics.densityDpi)) * ((double) iA));
        if (this.w == widthDp && this.x == heightDp) {
            return;
        }
        this.w = widthDp;
        this.x = heightDp;
        a(new com.fyber.inneractive.sdk.mraid.C(widthDp, heightDp));
        a(new com.fyber.inneractive.sdk.mraid.A(this.u, this.v));
        a(new com.fyber.inneractive.sdk.mraid.z(this.u, this.v));
        int i4 = this.y;
        if (i4 > 0 && this.z > 0) {
            a(new com.fyber.inneractive.sdk.mraid.x(com.fyber.inneractive.sdk.util.o.b(i4), com.fyber.inneractive.sdk.util.o.b(this.z)));
            return;
        }
        m mVar2 = ((i) this).b;
        if (mVar2 == null || mVar2.getWidth() <= 0 || ((i) this).b.getHeight() <= 0) {
            return;
        }
        a(new com.fyber.inneractive.sdk.mraid.x(com.fyber.inneractive.sdk.util.o.b(((i) this).b.getWidth()), com.fyber.inneractive.sdk.util.o.b(((i) this).b.getHeight())));
    }
}
