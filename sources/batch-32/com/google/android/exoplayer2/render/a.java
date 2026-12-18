package com.google.android.exoplayer2.render;

import android.view.View;
import j3.t0;

/* JADX INFO: compiled from: IRender.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.render.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IRender.java */
    public interface InterfaceC0020a {
        void a(b bVar, int i, int i2);

        void b(b bVar, int i, int i2, int i3);

        void c(b bVar);
    }

    /* JADX INFO: compiled from: IRender.java */
    public interface b {
        void a(t0 t0Var);
    }

    void a(int i, int i2);

    void b(int i, int i2);

    void c(int i);

    void d(int i);

    View getRenderView();

    int getResizeMode();

    void setPixelWidthHeightRatio(float f);

    void setRenderCallback(InterfaceC0020a interfaceC0020a);
}
