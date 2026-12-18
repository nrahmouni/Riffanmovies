package io.bidmachine.analytics.internal;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class L {
    private final int a;
    private final StringBuffer b;
    private Long c;

    public final void a(String str) throws IOException {
        if (this.b.length() + str.length() < this.a) {
            this.b.append((CharSequence) str).append('\n');
            this.c = Long.valueOf(System.currentTimeMillis());
        }
    }

    public final Long a() {
        return this.c;
    }

    public String toString() {
        return this.b.toString();
    }

    public L(int i, int i3) {
        this.a = i3;
        this.b = new StringBuffer(i);
    }
}
