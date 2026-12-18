package xm;

import android.app.Activity;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ControlWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a implements e, d {
    public final e a;
    public final d b;

    public void a(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (isFullScreen()) {
            activity.setRequestedOrientation(1);
            stopFullScreen();
        } else {
            activity.setRequestedOrientation(0);
            startFullScreen();
        }
    }

    @Override // xm.e
    public int getBufferedPercentage() {
        return this.a.getBufferedPercentage();
    }

    @Override // xm.e
    public long getCurrentPosition() {
        return this.a.getCurrentPosition();
    }

    @Override // xm.d
    public int getCutoutHeight() {
        return this.b.getCutoutHeight();
    }

    @Override // xm.e
    public long getDuration() {
        return this.a.getDuration();
    }

    @Override // xm.e
    public float getSpeed() {
        return this.a.getSpeed();
    }

    @Override // xm.d
    public boolean hasCutout() {
        return this.b.hasCutout();
    }

    @Override // xm.d
    public void hide() {
        this.b.hide();
    }

    @Override // xm.e
    public boolean isFullScreen() {
        return this.a.isFullScreen();
    }

    @Override // xm.d
    public boolean isLocked() {
        return this.b.isLocked();
    }

    @Override // xm.e
    public boolean isPlaying() {
        return this.a.isPlaying();
    }

    @Override // xm.d
    public boolean isShowing() {
        return this.b.isShowing();
    }

    @Override // xm.e
    public void pause() {
        this.a.pause();
    }

    @Override // xm.e
    public void replay(boolean z2) {
        this.a.replay(z2);
    }

    @Override // xm.e
    public void seekTo(long j) {
        this.a.seekTo(j);
    }

    @Override // xm.d
    public void setLocked(boolean z2) {
        this.b.setLocked(z2);
    }

    @Override // xm.d
    public void show() {
        this.b.show();
    }

    @Override // xm.e
    public void start() {
        this.a.start();
    }

    @Override // xm.d
    public void startFadeOut() {
        this.b.startFadeOut();
    }

    @Override // xm.e
    public void startFullScreen() {
        this.a.startFullScreen();
    }

    @Override // xm.d
    public void startProgress() {
        this.b.startProgress();
    }

    @Override // xm.d
    public void stopFadeOut() {
        this.b.stopFadeOut();
    }

    @Override // xm.e
    public void stopFullScreen() {
        this.a.stopFullScreen();
    }

    @Override // xm.d
    public void stopProgress() {
        this.b.stopProgress();
    }

    public a(@NonNull e eVar, @NonNull d dVar) {
        this.a = eVar;
        this.b = dVar;
    }

    public void b() {
        setLocked(!isLocked());
    }

    public void c() {
        if (isPlaying()) {
            pause();
        } else {
            start();
        }
    }

    public void d() {
        if (isShowing()) {
            hide();
        } else {
            show();
        }
    }
}
