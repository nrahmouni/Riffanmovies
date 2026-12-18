package com.applovin.impl;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class s7 {
    private final com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f180c;

    public s7(View view, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.f179b = kVar.O();
        this.f180c = view;
    }

    public long a(y2 y2Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f179b.a("ViewabilityTracker", "Checking visibility...");
        }
        long j = 0;
        Point pointB = k0.b(this.f180c.getContext());
        if (!this.f180c.isShown()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f179b.b("ViewabilityTracker", "View is hidden");
            }
            j = 2;
        }
        if (this.f180c.getAlpha() < y2Var.c0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f179b.b("ViewabilityTracker", "View is transparent");
            }
            j |= 4;
        }
        Animation animation = this.f180c.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f179b.b("ViewabilityTracker", "View is animating");
            }
            j |= 8;
        }
        if (this.f180c.getParent() == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f179b.b("ViewabilityTracker", "No parent view found");
            }
            j |= 16;
        }
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.f180c.getContext(), this.f180c.getWidth());
        if (iPxToDp < Math.min(y2Var.i0(), pointB.x)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f179b.b("ViewabilityTracker", "View has width (" + iPxToDp + ") below threshold");
            }
            j |= 32;
        }
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.f180c.getContext(), this.f180c.getHeight());
        if (iPxToDp2 < y2Var.e0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f179b.b("ViewabilityTracker", "View has height (" + iPxToDp2 + ") below threshold");
            }
            j |= 64;
        }
        Rect rect = new Rect(0, 0, pointB.x, pointB.y);
        int[] iArr = {-1, -1};
        this.f180c.getLocationOnScreen(iArr);
        int i = iArr[0];
        Rect rect2 = new Rect(i, iArr[1], this.f180c.getWidth() + i, iArr[1] + this.f180c.getHeight());
        if (!Rect.intersects(rect, rect2)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f179b.b("ViewabilityTracker", "Rect (" + rect2 + ") outside of screen's bounds (" + rect + ")");
            }
            j |= 128;
        }
        Activity activityB = this.a.e().b();
        if (activityB != null && !r7.a(this.f180c, activityB)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f179b.b("ViewabilityTracker", "View is not in top activity's view hierarchy");
            }
            j |= 256;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f179b.a("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(j));
        }
        return j;
    }
}
