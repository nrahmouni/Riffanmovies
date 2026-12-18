package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vCE.vAh;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class cl<E extends vAh> implements Bc<E> {
    public int Cc;
    public com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc EO;
    public vAh IlO;
    public Context MY;
    public com.bytedance.sdk.component.adexpress.dynamic.tV.Bc tV;

    public cl(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc, int i) {
        this.Cc = i;
        this.MY = context;
        this.EO = cc;
        this.tV = bc;
        tV();
    }

    /* JADX INFO: renamed from: Cc, reason: merged with bridge method [inline-methods] */
    public E EO() {
        return (E) this.IlO;
    }

    public void IlO() {
        this.IlO.IlO();
    }

    public void MY() {
        this.IlO.MY();
    }

    public void tV() {
        this.IlO = new vAh(this.MY, this.tV.gQ());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.MY, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.MY, 100 - this.Cc);
        this.IlO.setLayoutParams(layoutParams);
        try {
            this.IlO.setGuideText(this.tV.fdM());
        } catch (Throwable unused) {
        }
    }

    public cl(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        this(context, cc, bc, 0);
    }
}
