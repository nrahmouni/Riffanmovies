package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0022g extends Lambda implements vh.a {
    public final /* synthetic */ C0023h a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0022g(C0023h c0023h) {
        super(0);
        this.a = c0023h;
    }

    public final Object invoke() {
        return new AdMetaInfo(this.a.o(), this.a.E());
    }
}
