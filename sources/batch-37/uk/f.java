package uk;

import java.util.EventListener;

/* JADX INFO: compiled from: LifeCycle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface f {

    /* JADX INFO: compiled from: LifeCycle.java */
    public interface a extends EventListener {
        void E(f fVar, Throwable th2);

        void g(f fVar);

        void h(f fVar);

        void q(f fVar);

        void z(f fVar);
    }

    boolean G();

    boolean isRunning();

    boolean isStarted();

    boolean isStopped();

    boolean q();

    void start() throws Exception;

    void stop() throws Exception;
}
