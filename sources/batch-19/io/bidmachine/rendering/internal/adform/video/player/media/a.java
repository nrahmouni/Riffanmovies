package io.bidmachine.rendering.internal.adform.video.player.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import io.bidmachine.rendering.model.Error;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends io.bidmachine.rendering.internal.adform.video.player.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Context f20l;
    private final MediaPlayer m;
    private final io.bidmachine.rendering.internal.adform.video.player.media.b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f21o = 1.0f;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.video.player.media.a$a, reason: collision with other inner class name */
    public class C0001a implements io.bidmachine.rendering.internal.adform.video.player.media.c {
        public C0001a() {
        }

        @Override // io.bidmachine.rendering.internal.adform.video.player.media.c
        public void a() {
            if (a.this.F()) {
                a.this.b(new Error("Surface Destroyed"));
            }
        }
    }

    public class b implements MediaPlayer.OnCompletionListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            a.this.L();
        }
    }

    public class c implements MediaPlayer.OnErrorListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            a.this.a(new Error("MediaPlayer - onError (what - " + i + ", extra - " + i2 + ")"));
            return true;
        }
    }

    public class d implements MediaPlayer.OnPreparedListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            mediaPlayer.seekTo(1);
            a.this.v();
        }
    }

    public class e implements MediaPlayer.OnSeekCompleteListener {
        public e() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            a aVar = a.this;
            aVar.b(aVar.r());
        }
    }

    public a(Context context) {
        this.f20l = context.getApplicationContext();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.m = mediaPlayer;
        mediaPlayer.setLooping(false);
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        mediaPlayer.setOnPreparedListener(new d());
        mediaPlayer.setOnErrorListener(new c());
        mediaPlayer.setOnSeekCompleteListener(new e());
        mediaPlayer.setOnCompletionListener(new b());
        io.bidmachine.rendering.internal.adform.video.player.media.b bVar = new io.bidmachine.rendering.internal.adform.video.player.media.b(context);
        this.n = bVar;
        bVar.setListener(new C0001a());
        bVar.setMediaPlayer(mediaPlayer);
    }

    public void B() {
        super.B();
        t();
    }

    public void C() {
        super.C();
        u();
    }

    public long c() {
        return this.m.getDuration();
    }

    public float d() {
        return this.f21o;
    }

    public boolean f() {
        return this.m.isPlaying();
    }

    public boolean h() {
        return false;
    }

    public void j() {
        this.m.pause();
    }

    public void k() {
        this.m.start();
    }

    public void n() {
        this.m.prepareAsync();
    }

    public void o() {
        this.m.stop();
    }

    public View p() {
        return this.n;
    }

    public void c(float f) {
        this.f21o = f;
        super.c(f);
        b(f);
    }

    public long b() {
        return this.m.getCurrentPosition();
    }

    public void a(long j2) {
        this.m.seekTo((int) j2);
    }

    public void b(Uri uri) throws IOException {
        this.m.reset();
        this.m.setDataSource(this.f20l, uri);
    }

    public void a(float f) {
        this.m.setVolume(f, f);
    }

    public void a() {
        super.a();
        this.n.a();
        this.m.reset();
        this.m.release();
    }
}
