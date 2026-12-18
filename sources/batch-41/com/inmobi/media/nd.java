package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class nd extends md {
    public final Ya e;

    @Override // com.inmobi.media.md
    public final void a(byte b) {
    }

    @Override // com.inmobi.media.md
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
    }

    @Override // com.inmobi.media.md
    public final void a(HashMap map) {
    }

    @Override // com.inmobi.media.md
    public final void e() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd(Ya ya) {
        super(ya);
        wh.p.g(ya, "mRenderView");
        this.e = ya;
    }

    @Override // com.inmobi.media.md
    public final void a(Context context, byte b) {
        wh.p.g(context, "context");
    }

    @Override // com.inmobi.media.md
    public final View d() {
        this.c = new WeakReference(this.e);
        return this.e;
    }

    @Override // com.inmobi.media.md
    public final void a(View view) {
        wh.p.g(view, "childView");
    }

    @Override // com.inmobi.media.md
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        wh.p.g(viewGroup, "parent");
        return d();
    }
}
