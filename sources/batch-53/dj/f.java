package dj;

import ej.k;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* JADX INFO: compiled from: IDanmakuView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface f {

    /* JADX INFO: compiled from: IDanmakuView.java */
    public interface a {
        boolean a(f fVar);

        boolean b(k kVar);

        boolean c(k kVar);
    }

    void a(ej.c cVar);

    boolean c();

    void f(Long l);

    void g(hj.a aVar, DanmakuContext danmakuContext);

    k getCurrentVisibleDanmakus();

    a getOnDanmakuClickListener();

    float getXOff();

    float getYOff();

    void h(boolean z);

    void hide();

    boolean isPaused();

    void pause();

    void release();

    void resume();

    void setCallback(c.d dVar);

    void show();

    void start();

    void toggle();
}
