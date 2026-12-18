package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import androidx.annotation.MainThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jj {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static jj f29;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<View> f33 = new ArrayList();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<jn> f32 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private List<View> f30 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private il f31 = new il() { // from class: com.ironsource.adqualitysdk.sdk.i.jj.5
        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final void m39() {
            List list = jx.ﻐ();
            jj.this.f30.clear();
            jj.this.f30.addAll(jj.this.f33);
            for (int i = 0; i < list.size(); i++) {
                View view = (View) list.get(i);
                jj.this.f30.remove(view);
                if (!jj.this.f33.contains(view)) {
                    jj.this.f33.add(view);
                    jj.this.m35(view);
                }
            }
            for (int i2 = 0; i2 < jj.this.f30.size(); i2++) {
                View view2 = (View) jj.this.f30.get(i2);
                jj.this.f33.remove(view2);
                jj.this.m32(view2);
            }
            jj.this.f30.clear();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public synchronized void m35(View view) {
        Iterator<jn> it = this.f32.iterator();
        while (it.hasNext()) {
            it.next().mo25(view);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static synchronized jj m30() {
        if (f29 == null) {
            f29 = new jj();
        }
        return f29;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public synchronized void m32(View view) {
        Iterator<jn> it = this.f32.iterator();
        while (it.hasNext()) {
            it.next().mo24(view);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m37(jn jnVar) {
        synchronized (this) {
            this.f32.remove(jnVar);
            if (this.f32.size() == 0) {
                s.ﻐ(new jc.3(jc.ﻐ(), this.f31));
            }
        }
    }

    private jj() {
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m36(final jn jnVar) {
        synchronized (this) {
            this.f32.add(jnVar);
        }
        s.ﻐ(new jc.4(jc.ﻐ(), this.f31));
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jj.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m38() {
                Iterator it = jj.this.f33.iterator();
                while (it.hasNext()) {
                    jnVar.mo25((View) it.next());
                }
            }
        });
    }
}
