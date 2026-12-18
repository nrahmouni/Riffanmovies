package xm;

/* JADX INFO: compiled from: MediaPlayerControl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface e {
    int getBufferedPercentage();

    long getCurrentPosition();

    long getDuration();

    float getSpeed();

    boolean isFullScreen();

    boolean isPlaying();

    void pause();

    void replay(boolean z2);

    void seekTo(long j);

    void start();

    void startFullScreen();

    void stopFullScreen();
}
