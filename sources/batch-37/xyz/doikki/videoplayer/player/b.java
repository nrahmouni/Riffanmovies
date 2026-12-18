package xyz.doikki.videoplayer.player;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.Map;

/* JADX INFO: compiled from: AndroidMediaPlayer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b extends xyz.doikki.videoplayer.player.a implements MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnInfoListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {
    public MediaPlayer a;
    public int b;
    public Context c;
    public boolean d;

    /* JADX INFO: compiled from: AndroidMediaPlayer.java */
    public class a extends Thread {
        public final /* synthetic */ MediaPlayer a;

        public a(MediaPlayer mediaPlayer) {
            this.a = mediaPlayer;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.a.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public long getTcpSpeed() {
        return 0L;
    }

    public final boolean isVideo() {
        try {
            for (MediaPlayer.TrackInfo trackInfo : this.a.getTrackInfo()) {
                if (trackInfo.getTrackType() == 1) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        if (i != 3) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onInfo(i, i2);
            return true;
        }
        if (!this.d) {
            return true;
        }
        ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onInfo(i, i2);
        this.d = false;
        return true;
    }

    public void prepareAsync() {
        try {
            this.d = true;
            this.a.prepareAsync();
        } catch (IllegalStateException unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public void setDataSource(String str, Map<String, String> map) {
        try {
            this.a.setDataSource(this.c, Uri.parse(str), map);
        } catch (Exception unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public void setOptions() {
    }

    public int getBufferedPercentage() {
        return this.b;
    }

    public long getCurrentPosition() {
        return this.a.getCurrentPosition();
    }

    public long getDuration() {
        return this.a.getDuration();
    }

    public float getSpeed() {
        try {
            float speed = this.a.getPlaybackParams().getSpeed();
            if (speed == 0.0f) {
                return 1.0f;
            }
            return speed;
        } catch (Exception unused) {
            return 1.0f;
        }
    }

    public void initPlayer() {
        this.a = new MediaPlayer();
        setOptions();
        this.a.setAudioStreamType(3);
        this.a.setOnErrorListener(this);
        this.a.setOnCompletionListener(this);
        this.a.setOnInfoListener(this);
        this.a.setOnBufferingUpdateListener(this);
        this.a.setOnPreparedListener(this);
        this.a.setOnVideoSizeChangedListener(this);
    }

    public boolean isPlaying() {
        return this.a.isPlaying();
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.b = i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onCompletion();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onPrepared();
        start();
        if (isVideo()) {
            return;
        }
        ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onInfo(3, 0);
    }

    public void pause() {
        try {
            this.a.pause();
        } catch (IllegalStateException unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public void release() {
        this.a.setOnErrorListener(null);
        this.a.setOnCompletionListener(null);
        this.a.setOnInfoListener(null);
        this.a.setOnBufferingUpdateListener(null);
        this.a.setOnPreparedListener(null);
        this.a.setOnVideoSizeChangedListener(null);
        stop();
        MediaPlayer mediaPlayer = this.a;
        this.a = null;
        new a(mediaPlayer).start();
    }

    public void seekTo(long j) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.bykv.vk.openvk.IlO.IlO.MY.EO.a.a(this.a, j, 3);
            } else {
                this.a.seekTo((int) j);
            }
        } catch (IllegalStateException unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public void setDisplay(SurfaceHolder surfaceHolder) {
        try {
            this.a.setDisplay(surfaceHolder);
        } catch (Exception unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public void setLooping(boolean z) {
        this.a.setLooping(z);
    }

    public void setSpeed(float f) {
        try {
            MediaPlayer mediaPlayer = this.a;
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f));
        } catch (Exception unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public void setSurface(Surface surface) {
        try {
            this.a.setSurface(surface);
        } catch (Exception unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public void setVolume(float f, float f2) {
        this.a.setVolume(f, f2);
    }

    public void start() {
        try {
            this.a.start();
        } catch (IllegalStateException unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public void stop() {
        try {
            this.a.stop();
        } catch (IllegalStateException unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }

    public b(Context context) {
        this.c = context.getApplicationContext();
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        int videoWidth = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        if (videoWidth != 0 && videoHeight != 0) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onVideoSizeChanged(videoWidth, videoHeight);
        }
    }

    public void reset() {
        stop();
        this.a.reset();
        this.a.setSurface(null);
        this.a.setDisplay(null);
        this.a.setVolume(1.0f, 1.0f);
    }

    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
        try {
            this.a.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        } catch (Exception unused) {
            ((xyz.doikki.videoplayer.player.a) this).mPlayerEventListener.onError();
        }
    }
}
