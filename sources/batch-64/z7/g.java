package z7;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import c8.q;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.widget.MediaPlayerView;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MediaPlayerEngine.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g implements k<MediaPlayerView> {
    public final CopyOnWriteArrayList<q> a = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: MediaPlayerEngine.java */
    public class a implements MediaPlayer.OnPreparedListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            mediaPlayer.start();
            for (int i = 0; i < g.this.a.size(); i++) {
                ((q) g.this.a.get(i)).a();
            }
        }
    }

    /* JADX INFO: compiled from: MediaPlayerEngine.java */
    public class b implements MediaPlayer.OnCompletionListener {
        public final /* synthetic */ MediaPlayerView a;

        public b(MediaPlayerView mediaPlayerView) {
            this.a = mediaPlayerView;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.reset();
            for (int i = 0; i < g.this.a.size(); i++) {
                ((q) g.this.a.get(i)).b();
            }
            this.a.b();
        }
    }

    /* JADX INFO: compiled from: MediaPlayerEngine.java */
    public class c implements MediaPlayer.OnErrorListener {
        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            for (int i3 = 0; i3 < g.this.a.size(); i3++) {
                ((q) g.this.a.get(i3)).onPlayerError();
            }
            return false;
        }

        public c() {
        }
    }

    @Override // z7.k
    public void a(q qVar) {
        if (qVar != null) {
            this.a.remove(qVar);
        } else {
            this.a.clear();
        }
    }

    @Override // z7.k
    public View f(Context context) {
        return new MediaPlayerView(context);
    }

    @Override // z7.k
    public void h(q qVar) {
        if (this.a.contains(qVar)) {
            return;
        }
        this.a.add(qVar);
    }

    @Override // z7.k
    /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
    public void b(MediaPlayerView mediaPlayerView) {
        mediaPlayerView.e();
    }

    @Override // z7.k
    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public boolean e(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // z7.k
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public void j(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    @Override // z7.k
    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public void d(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayerD = mediaPlayerView.d();
        mediaPlayerD.setOnPreparedListener(new a());
        mediaPlayerD.setOnCompletionListener(new b(mediaPlayerView));
        mediaPlayerD.setOnErrorListener(new c());
    }

    @Override // z7.k
    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public void i(MediaPlayerView mediaPlayerView) {
        mediaPlayerView.e();
    }

    @Override // z7.k
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void g(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override // z7.k
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void c(MediaPlayerView mediaPlayerView, LocalMedia localMedia) {
        mediaPlayerView.getMediaPlayer().setLooping(PictureSelectionConfig.c().C0);
        mediaPlayerView.f(localMedia.d());
    }
}
