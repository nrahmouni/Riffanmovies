package com.fyber.inneractive.sdk.player.controller;

import android.view.View;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.util.EnumC0014g;
import com.fyber.inneractive.sdk.util.g0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface F {
    com.fyber.inneractive.sdk.util.C a(g0 g0Var, EnumC0014g enumC0014g);

    com.fyber.inneractive.sdk.util.C a(String str, g0 g0Var, boolean z);

    void a(View view);

    void a(View view, String str);

    void a(String str, String str2);

    void a(boolean z);

    void a(boolean z, Orientation orientation);

    void c();

    void e();

    void f();

    void h();

    void i();

    void j();

    com.fyber.inneractive.sdk.ignite.m o();

    void onCompleted();

    void onPlayerError();

    void onProgress(int i, int i2);
}
