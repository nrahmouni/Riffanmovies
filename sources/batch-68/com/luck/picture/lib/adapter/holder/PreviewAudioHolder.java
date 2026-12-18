package com.luck.picture.lib.adapter.holder;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class PreviewAudioHolder extends BasePreviewHolder {
    public final Handler i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f11j;
    public TextView k;
    public TextView l;
    public TextView m;
    public SeekBar n;
    public ImageView o;
    public ImageView p;
    public MediaPlayer q;
    public boolean r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f12s;
    public final MediaPlayer.OnCompletionListener t;
    public final MediaPlayer.OnErrorListener u;
    public final MediaPlayer.OnPreparedListener v;

    public class a implements MediaPlayer.OnCompletionListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            PreviewAudioHolder.this.P();
            PreviewAudioHolder.this.G();
            PreviewAudioHolder.this.D(true);
        }
    }

    public class b implements MediaPlayer.OnErrorListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i3) {
            PreviewAudioHolder.this.G();
            PreviewAudioHolder.this.D(true);
            return false;
        }
    }

    public class c implements MediaPlayer.OnPreparedListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (!mediaPlayer.isPlaying()) {
                PreviewAudioHolder.this.P();
                PreviewAudioHolder.this.G();
                PreviewAudioHolder.this.D(true);
            } else {
                PreviewAudioHolder.this.n.setMax(mediaPlayer.getDuration());
                PreviewAudioHolder.this.O();
                PreviewAudioHolder.this.E();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentPosition = PreviewAudioHolder.this.q.getCurrentPosition();
            String strB = l8.d.b(currentPosition);
            if (!TextUtils.equals(strB, PreviewAudioHolder.this.m.getText())) {
                PreviewAudioHolder.this.m.setText(strB);
                if (((long) PreviewAudioHolder.this.q.getDuration()) - currentPosition > 1000) {
                    PreviewAudioHolder.this.n.setProgress((int) currentPosition);
                } else {
                    PreviewAudioHolder previewAudioHolder = PreviewAudioHolder.this;
                    previewAudioHolder.n.setProgress(previewAudioHolder.q.getDuration());
                }
            }
            PreviewAudioHolder.this.i.postDelayed(this, 1000 - (currentPosition % 1000));
        }
    }

    public class e implements j8.j {
        public e() {
        }

        public void a(View view, float f, float f2) {
            BasePreviewHolder.a aVar = ((BasePreviewHolder) PreviewAudioHolder.this).h;
            if (aVar != null) {
                aVar.onBackPressed();
            }
        }
    }

    public class f implements View.OnLongClickListener {
        public final /* synthetic */ LocalMedia a;

        public f(LocalMedia localMedia) {
            this.a = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BasePreviewHolder.a aVar = ((BasePreviewHolder) PreviewAudioHolder.this).h;
            if (aVar == null) {
                return false;
            }
            aVar.a(this.a);
            return false;
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewAudioHolder.this.M();
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewAudioHolder.this.B();
        }
    }

    public class i implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        public i() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                seekBar.setProgress(i);
                PreviewAudioHolder.this.J(i);
                if (PreviewAudioHolder.this.q.isPlaying()) {
                    PreviewAudioHolder.this.q.seekTo(seekBar.getProgress());
                }
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BasePreviewHolder.a aVar = ((BasePreviewHolder) PreviewAudioHolder.this).h;
            if (aVar != null) {
                aVar.onBackPressed();
            }
        }
    }

    public class k implements View.OnClickListener {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ String b;

        public k(LocalMedia localMedia, String str) {
            this.a = localMedia;
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (l8.f.a()) {
                    return;
                }
                ((BasePreviewHolder) PreviewAudioHolder.this).h.b(this.a.n());
                if (PreviewAudioHolder.this.q.isPlaying()) {
                    PreviewAudioHolder.this.C();
                } else if (PreviewAudioHolder.this.r) {
                    PreviewAudioHolder.this.H();
                } else {
                    PreviewAudioHolder.this.N(this.b);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class l implements View.OnLongClickListener {
        public final /* synthetic */ LocalMedia a;

        public l(LocalMedia localMedia) {
            this.a = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BasePreviewHolder.a aVar = ((BasePreviewHolder) PreviewAudioHolder.this).h;
            if (aVar == null) {
                return false;
            }
            aVar.a(this.a);
            return false;
        }
    }

    public final void G() {
        this.r = false;
        this.q.stop();
        this.q.reset();
    }

    public final void J(int i3) {
        this.m.setText(l8.d.b(i3));
    }

    public void c(View view) {
    }

    public void i() {
        this.r = false;
        K();
        D(true);
    }

    public void j() {
        this.r = false;
        this.i.removeCallbacks(this.f12s);
        L();
        G();
        D(true);
    }

    public final void B() {
        if (this.n.getProgress() > 3000) {
            SeekBar seekBar = this.n;
            seekBar.setProgress(seekBar.getMax());
        } else {
            SeekBar seekBar2 = this.n;
            seekBar2.setProgress((int) (((long) seekBar2.getProgress()) + 3000));
        }
        J(this.n.getProgress());
        this.q.seekTo(this.n.getProgress());
    }

    public final void C() {
        this.q.pause();
        this.r = true;
        D(false);
        P();
    }

    public void F() {
        this.i.removeCallbacks(this.f12s);
        if (this.q != null) {
            L();
            this.q.release();
            this.q = null;
        }
    }

    public final void H() {
        this.q.seekTo(this.n.getProgress());
        this.q.start();
        O();
        E();
    }

    public final void I(boolean z) {
        this.o.setEnabled(z);
        this.p.setEnabled(z);
        if (z) {
            this.o.setAlpha(1.0f);
            this.p.setAlpha(1.0f);
        } else {
            this.o.setAlpha(0.5f);
            this.p.setAlpha(0.5f);
        }
    }

    public final void K() {
        this.q.setOnCompletionListener(this.t);
        this.q.setOnErrorListener(this.u);
        this.q.setOnPreparedListener(this.v);
    }

    public final void L() {
        this.q.setOnCompletionListener(null);
        this.q.setOnErrorListener(null);
        this.q.setOnPreparedListener(null);
    }

    public final void M() {
        if (this.n.getProgress() < 3000) {
            this.n.setProgress(0);
        } else {
            SeekBar seekBar = this.n;
            seekBar.setProgress((int) (((long) seekBar.getProgress()) - 3000));
        }
        J(this.n.getProgress());
        this.q.seekTo(this.n.getProgress());
    }

    public final void O() {
        this.i.post(this.f12s);
    }

    public final void P() {
        this.i.removeCallbacks(this.f12s);
    }

    public void f(LocalMedia localMedia, int i3, int i4) {
        this.k.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ps_ic_audio_play_cover, 0, 0);
    }

    public void g() {
        ((BasePreviewHolder) this).g.setOnViewTapListener(new e());
    }

    public void h(LocalMedia localMedia) {
        ((BasePreviewHolder) this).g.setOnLongClickListener(new f(localMedia));
    }

    public PreviewAudioHolder(@NonNull View view) {
        super(view);
        this.i = new Handler(Looper.getMainLooper());
        this.q = new MediaPlayer();
        this.r = false;
        this.f12s = new d();
        this.t = new a();
        this.u = new b();
        this.v = new c();
        this.f11j = (ImageView) view.findViewById(R.id.iv_play_video);
        this.k = (TextView) view.findViewById(R.id.tv_audio_name);
        this.m = (TextView) view.findViewById(R.id.tv_current_time);
        this.l = (TextView) view.findViewById(R.id.tv_total_duration);
        this.n = (SeekBar) view.findViewById(R.id.music_seek_bar);
        this.o = (ImageView) view.findViewById(R.id.iv_play_back);
        this.p = (ImageView) view.findViewById(R.id.iv_play_fast);
    }

    public final void D(boolean z) {
        P();
        if (z) {
            this.n.setProgress(0);
            this.m.setText("00:00");
        }
        I(false);
        this.f11j.setImageResource(R.drawable.ps_ic_audio_play);
        BasePreviewHolder.a aVar = ((BasePreviewHolder) this).h;
        if (aVar != null) {
            aVar.b(null);
        }
    }

    public final void E() {
        O();
        I(true);
        this.f11j.setImageResource(R.drawable.ps_ic_audio_stop);
    }

    public final void N(String str) {
        try {
            if (x7.d.c(str)) {
                this.q.setDataSource(((RecyclerView.ViewHolder) this).itemView.getContext(), Uri.parse(str));
            } else {
                this.q.setDataSource(str);
            }
            this.q.prepare();
            this.q.seekTo(this.n.getProgress());
            this.q.start();
            this.r = false;
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void b(LocalMedia localMedia, int i3) {
        String strD = localMedia.d();
        String strF = l8.d.f(localMedia.l());
        String strE = l8.k.e(localMedia.y());
        f(localMedia, -1, -1);
        StringBuilder sb = new StringBuilder();
        sb.append(localMedia.n());
        sb.append("\n");
        sb.append(strF);
        sb.append(" - ");
        sb.append(strE);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.toString());
        String str = strF + " - " + strE;
        int iIndexOf = sb.indexOf(str);
        int length = str.length() + iIndexOf;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(l8.e.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 12.0f)), iIndexOf, length, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-10132123), iIndexOf, length, 17);
        this.k.setText(spannableStringBuilder);
        this.l.setText(l8.d.b(localMedia.m()));
        this.n.setMax((int) localMedia.m());
        I(false);
        this.o.setOnClickListener(new g());
        this.p.setOnClickListener(new h());
        this.n.setOnSeekBarChangeListener(new i());
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new j());
        this.f11j.setOnClickListener(new k(localMedia, strD));
        ((RecyclerView.ViewHolder) this).itemView.setOnLongClickListener(new l(localMedia));
    }
}
