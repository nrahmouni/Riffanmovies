package com.applovin.impl;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class u1 extends v1 {
    private final b7 q0;
    private final Set r0;

    public class a implements w0.b {
        public a() {
        }

        public void a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(u1.this.h0 - ((long) (u1.this.Q.getDuration() - u1.this.Q.getCurrentPosition())));
            int iD = u1.this.D();
            HashSet hashSet = new HashSet();
            for (l7 l7Var : new HashSet(u1.this.r0)) {
                if (l7Var.a(seconds, iD)) {
                    hashSet.add(l7Var);
                    u1.this.r0.remove(l7Var);
                }
            }
            u1.this.a(hashSet);
            if (iD >= 25 && iD < 50) {
                u1.this.q0.getAdEventTracker().x();
                return;
            }
            if (iD >= 50 && iD < 75) {
                u1.this.q0.getAdEventTracker().y();
            } else if (iD >= 75) {
                u1.this.q0.getAdEventTracker().C();
            }
        }

        public boolean b() {
            return !u1.this.k0;
        }
    }

    private boolean X() {
        return this.Y != null && this.q0.z1();
    }

    @Override // com.applovin.impl.v1
    public void x() {
        a((ViewGroup) null);
    }

    @Override // com.applovin.impl.v1
    public void E() {
        a(b7.d.d, "skip");
        this.q0.getAdEventTracker().B();
        super.E();
    }

    @Override // com.applovin.impl.v1
    public void P() {
        long jZ;
        int iS;
        long millis = 0;
        if (this.q0.Y() >= 0 || this.q0.Z() >= 0) {
            if (this.q0.Y() >= 0) {
                jZ = this.q0.Y();
            } else {
                b7 b7Var = this.q0;
                o7 o7VarX1 = b7Var.x1();
                if (o7VarX1 == null || o7VarX1.d() <= 0) {
                    long j = this.h0;
                    if (j > 0) {
                        millis = j;
                    }
                } else {
                    millis = TimeUnit.SECONDS.toMillis(o7VarX1.d());
                }
                if (b7Var.f1() && (iS = (int) b7Var.s()) > 0) {
                    millis += TimeUnit.SECONDS.toMillis(iS);
                }
                jZ = (long) (millis * (((double) this.q0.Z()) / 100.0d));
            }
            c(jZ);
        }
    }

    @Override // com.applovin.impl.v1
    public void g(String str) {
        a(b7.d.h, g7.n);
        this.q0.getAdEventTracker().b(str);
        super.g(str);
    }

    @Override // com.applovin.impl.v1
    public void w() {
        this.d0.c();
        super.w();
    }

    public u1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        HashSet hashSet = new HashSet();
        this.r0 = hashSet;
        b7 b7Var = (b7) bVar;
        this.q0 = b7Var;
        if (b7Var.z1()) {
            ImageView imageViewA = h7.a(b7Var.t1().e(), activity, kVar);
            this.Y = imageViewA;
            imageViewA.setOnClickListener(new wd(this, activity, kVar));
        }
        b7.d dVar = b7.d.d;
        hashSet.addAll(b7Var.a(dVar, m7.a));
        a(b7.d.a);
        a(dVar, "creativeView");
        b7Var.getAdEventTracker().g();
    }

    private void Y() {
        if (H() && !this.r0.isEmpty()) {
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.k("AppLovinFullscreenActivity", "Firing " + this.r0.size() + " un-fired video progress trackers when video was completed.");
            }
            a(this.r0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity, com.applovin.impl.sdk.k kVar, View view) {
        Uri uriC = this.q0.t1().c();
        if (uriC != null) {
            if (com.applovin.impl.sdk.o.a()) {
                ((r1) this).c.a("AppLovinFullscreenActivity", "Industry Icon clicked, opening URL: " + uriC);
            }
            a(b7.d.g);
            x6.a(uriC, activity, kVar);
        }
    }

    @Override // com.applovin.impl.v1
    public void F() {
        super.F();
        b7 b7Var = this.q0;
        if (b7Var != null) {
            b7Var.getAdEventTracker().i();
        }
    }

    @Override // com.applovin.impl.v1
    public void T() {
        super.T();
        b7 b7Var = this.q0;
        if (b7Var != null) {
            b7Var.getAdEventTracker().j();
        }
    }

    @Override // com.applovin.impl.v1
    public void U() {
        Y();
        if (n7.a(this.q0)) {
            if (!this.k0) {
                a(b7.d.e, "creativeView");
                this.q0.getAdEventTracker().w();
                super.U();
                return;
            }
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
        }
        a("no_valid_companion_ad");
    }

    @Override // com.applovin.impl.v1
    public void W() {
        String str;
        super.W();
        b7.d dVar = b7.d.d;
        if (this.g0) {
            str = "mute";
        } else {
            str = "unmute";
        }
        a(dVar, str);
        this.q0.getAdEventTracker().b(this.g0);
    }

    @Override // com.applovin.impl.v1
    public void d(long j) {
        super.d(j);
        this.q0.getAdEventTracker().b(TimeUnit.MILLISECONDS.toSeconds(j), a7.e(((r1) this).b));
    }

    public void t() {
        b7.d dVar;
        super.t();
        if (this.k0) {
            dVar = b7.d.e;
        } else {
            dVar = b7.d.d;
        }
        a(dVar, "pause");
        this.q0.getAdEventTracker().z();
    }

    public void u() {
        b7.d dVar;
        super.u();
        if (this.k0) {
            dVar = b7.d.e;
        } else {
            dVar = b7.d.d;
        }
        a(dVar, "resume");
        this.q0.getAdEventTracker().A();
    }

    @Override // com.applovin.impl.v1
    public void a(String str) {
        if (this.q0 != null) {
            a(b7.d.d, "close");
            a(b7.d.e, "close");
        }
        super.a(str);
    }

    @Override // com.applovin.impl.v1
    public void a(ViewGroup viewGroup) {
        super.a(viewGroup);
        if (X()) {
            a(b7.d.f);
            this.Y.setVisibility(0);
        }
        this.d0.a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new a());
        ArrayList arrayList = new ArrayList();
        com.applovin.impl.a aVar = this.R;
        if (aVar != null) {
            arrayList.add(new u3(aVar, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        com.applovin.impl.adview.g gVar = this.S;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        e0 e0Var = this.T;
        if (e0Var != null) {
            arrayList.add(new u3(e0Var, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        ProgressBar progressBar = this.W;
        if (progressBar != null) {
            arrayList.add(new u3(progressBar, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        ProgressBar progressBar2 = this.X;
        if (progressBar2 != null) {
            arrayList.add(new u3(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        ImageView imageView = this.U;
        if (imageView != null) {
            arrayList.add(new u3(imageView, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        com.applovin.impl.adview.l lVar = this.V;
        if (lVar != null) {
            arrayList.add(new u3(lVar, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
        }
        com.applovin.impl.adview.k kVar = ((r1) this).j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = ((r1) this).j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        this.q0.getAdEventTracker().b(this.Q, arrayList);
    }

    @Override // com.applovin.impl.v1
    public void a(MotionEvent motionEvent, Bundle bundle) {
        a(b7.d.b);
        this.q0.getAdEventTracker().v();
        super.a(motionEvent, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Set set) {
        a(set, g7.b);
    }

    private void a(b7.d dVar) {
        a(dVar, g7.b);
    }

    private void a(b7.d dVar, String str) {
        a(dVar, str, g7.b);
    }

    private void a(b7.d dVar, g7 g7Var) {
        a(dVar, "", g7Var);
    }

    private void a(b7.d dVar, String str, g7 g7Var) {
        a(this.q0.a(dVar, str), g7Var);
    }

    private void a(Set set, g7 g7Var) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.Q.getCurrentPosition());
        p7 p7VarY1 = this.q0.y1();
        Uri uriD = p7VarY1 != null ? p7VarY1.d() : null;
        if (com.applovin.impl.sdk.o.a()) {
            ((r1) this).c.a("AppLovinFullscreenActivity", "Firing " + set.size() + " tracker(s): " + set);
        }
        n7.a(set, seconds, uriD, g7Var, ((r1) this).b);
    }
}
