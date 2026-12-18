package com.fyber.inneractive.sdk.util;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class J implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f218a;
    public final /* synthetic */ M b;

    public J(M m, Context context) {
        this.b = m;
        this.f218a = context;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        M m = this.b;
        Context context = this.f218a;
        if (context == null) {
            m.getClass();
            return true;
        }
        WeakHashMap weakHashMap = (WeakHashMap) m.b.get(context);
        if (weakHashMap == null) {
            return true;
        }
        C0017j c0017j = m.d;
        Object objPoll = c0017j.f234a.poll();
        if (objPoll == null) {
            objPoll = c0017j.b.a();
        }
        HashSet<View> hashSet = (HashSet) objPoll;
        hashSet.addAll(weakHashMap.keySet());
        for (View view : hashSet) {
            L l = (L) weakHashMap.get(view);
            if (l != null) {
                float fWidth = 0.0f;
                C0017j c0017j2 = m.c;
                Object objPoll2 = c0017j2.f234a.poll();
                if (objPoll2 == null) {
                    objPoll2 = c0017j2.b.a();
                }
                Rect rect = (Rect) objPoll2;
                if (view != null && view.getParent() != null && view.isShown() && view.getGlobalVisibleRect(rect)) {
                    fWidth = (rect.width() * rect.height()) / (view.getWidth() * view.getHeight());
                }
                l.a(fWidth, rect);
                m.c.f234a.offer(rect);
            }
        }
        hashSet.clear();
        m.d.f234a.offer(hashSet);
        return true;
    }
}
