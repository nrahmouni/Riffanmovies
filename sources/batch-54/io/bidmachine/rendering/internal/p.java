package io.bidmachine.rendering.internal;

import io.bidmachine.rendering.model.MethodParams;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class p extends y {
    private final MethodParams c;

    public p(MethodParams methodParams, io.bidmachine.rendering.internal.event.b bVar) {
        super(bVar);
        this.c = methodParams;
    }

    @Override // io.bidmachine.rendering.internal.y
    public String r() {
        return this.c.getName();
    }

    public MethodParams s() {
        return this.c;
    }
}
