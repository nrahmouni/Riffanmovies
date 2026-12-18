package com.ironsource;

import com.ironsource.p7;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class pw<Smash extends p7<?>> {
    private final qw<Smash> a;

    public pw(qw<Smash> qwVar) {
        wh.p.g(qwVar, "smashPicker");
        this.a = qwVar;
    }

    public final List<Smash> a() {
        return this.a.c();
    }

    public final boolean b() {
        return this.a.c().isEmpty() && this.a.a().isEmpty();
    }

    public final boolean c() {
        return this.a.d() == 0;
    }
}
