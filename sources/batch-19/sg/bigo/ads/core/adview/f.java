package sg.bigo.ads.core.adview;

import android.view.View;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.f.a.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class f extends c implements MediaView.a {
    public sg.bigo.ads.core.player.b.f b;
    public AdImageView c;
    public Boolean d;
    public Boolean e;

    @Nullable
    public VideoController f;
    public boolean g;
    private boolean h;

    public static class a implements VideoController {

        @NonNull
        private final sg.bigo.ads.core.player.b.f a;

        @Nullable
        private VideoController.VideoLifeCallback b;

        @Nullable
        private VideoController.d c;

        @Nullable
        private VideoController.c d;

        @Nullable
        private VideoController.a e;

        public a(@NonNull sg.bigo.ads.core.player.b.f fVar) {
            this.a = fVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.a getBackupLoadCallback() {
            return this.e;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.c getLoadHTMLCallback() {
            return this.d;
        }

        @Override // sg.bigo.ads.api.VideoController
        @Nullable
        public final VideoController.d getProgressChangeListener() {
            return this.c;
        }

        @Override // sg.bigo.ads.api.VideoController
        @Nullable
        public final VideoController.VideoLifeCallback getVideoLifeCallback() {
            return this.b;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isMuted() {
            sg.bigo.ads.core.player.d.a.a();
            return this.a.c();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isPaused() {
            sg.bigo.ads.core.player.d.a.a();
            return this.a.getPlayStatus() == 3;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isPlaying() {
            sg.bigo.ads.core.player.d.a.a();
            return this.a.r();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void mute(boolean z) {
            sg.bigo.ads.core.player.d.a.a();
            this.a.setMute(z);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void notifyBackupResourceReady() {
            sg.bigo.ads.core.player.d.a.a();
            sg.bigo.ads.core.player.b.f fVar = this.a;
            if (fVar instanceof sg.bigo.ads.core.player.b.e) {
                ((sg.bigo.ads.core.player.b.e) fVar).l();
            }
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void notifyPlayViewRegister() {
            sg.bigo.ads.core.player.d.a.a().a(this.a);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void notifyResourceReady() {
            sg.bigo.ads.core.player.d.a.a();
            sg.bigo.ads.core.player.b.f fVar = this.a;
            if (fVar instanceof sg.bigo.ads.core.player.b.e) {
                ((sg.bigo.ads.core.player.b.e) fVar).m();
            }
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void pause() {
            sg.bigo.ads.core.player.d.a.a();
            this.a.s();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void play() {
            sg.bigo.ads.core.player.d.a.a();
            this.a.e(true);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setBackupLoadCallback(VideoController.a aVar) {
            this.e = aVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setLoadHTMLCallback(VideoController.c cVar) {
            this.d = cVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setProgressChangeListener(VideoController.d dVar) {
            this.c = dVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setVideoLifeCallback(VideoController.VideoLifeCallback videoLifeCallback) {
            this.b = videoLifeCallback;
        }
    }

    public f(@NonNull sg.bigo.ads.api.a<?> aVar) {
        super(aVar);
        this.b = null;
        this.c = null;
        Boolean bool = Boolean.TRUE;
        this.d = bool;
        this.e = bool;
        this.h = true;
        this.g = true;
    }

    private boolean b(int i, int i2) {
        AdImageView adImageView = this.c;
        if (adImageView != null) {
            return u.a(i, i2, adImageView);
        }
        sg.bigo.ads.core.player.b.f fVar = this.b;
        if (fVar != null) {
            return u.a(i, i2, fVar);
        }
        return false;
    }

    public final void a(View view) {
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        }
        u.a(view, ((c) this).a, null, -1);
    }

    public final void a(String str) {
        sg.bigo.ads.core.player.b.e eVar = new sg.bigo.ads.core.player.b.e(((c) this).a.getContext(), 0, 0, sg.bigo.ads.api.c.b.b(1), null);
        eVar.setClickable(this.h);
        a(eVar);
        eVar.setPlayInfo$505cff1c(str);
        this.f = new a(eVar);
        this.b = eVar;
    }

    public final void a(@NonNull o oVar, @Nullable sg.bigo.ads.common.p.g gVar) {
        AdImageView adImageView;
        ImageView.ScaleType scaleType;
        AdImageView adImageView2;
        FrameLayout.LayoutParams layoutParams;
        sg.bigo.ads.api.c.b bVarB = sg.bigo.ads.api.c.b.b(oVar.x());
        if (this.c == null) {
            this.c = new AdImageView(((c) this).a.getContext());
        }
        int i = bVarB.a;
        if (i == 1) {
            adImageView = this.c;
            scaleType = ImageView.ScaleType.FIT_CENTER;
            adImageView.setScaleType(scaleType);
        } else if (i != 2) {
            if (i == 3) {
                adImageView2 = this.c;
                layoutParams = new FrameLayout.LayoutParams(-1, -2, 17);
            } else if (i == 4) {
                adImageView2 = this.c;
                layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
            }
            adImageView2.setLayoutParams(layoutParams);
            adImageView = this.c;
            scaleType = ImageView.ScaleType.FIT_CENTER;
            adImageView.setScaleType(scaleType);
        } else {
            adImageView = this.c;
            scaleType = ImageView.ScaleType.CENTER_CROP;
            adImageView.setScaleType(scaleType);
        }
        String strAS = oVar.aS();
        a(this.c);
        this.c.setBlurBorder(this.g);
        this.c.a(gVar);
        if (i.a.n().a(9) && URLUtil.isHttpUrl(strAS) && gVar != null) {
            gVar.a(1305, "Invalid http url", "");
        } else {
            this.c.a(strAS, oVar.al());
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025 */
    public final void a(@NonNull sg.bigo.ads.core.a.a aVar, @NonNull p pVar, sg.bigo.ads.core.g.c cVar) {
        int i;
        sg.bigo.ads.api.c.b bVarB = sg.bigo.ads.api.c.b.b(aVar.x());
        n nVarAU = aVar.aU();
        int i2 = pVar.x;
        int i3 = pVar.w;
        if (nVarAU == null || nVarAU.c <= 0) {
            i = i3;
        } else {
            int i4 = nVarAU.a;
            if (i4 > 0) {
                i2 = i4;
            }
            int i5 = nVarAU.b;
            if (i5 > 0) {
                i = i5;
            } else {
                i = i3;
            }
        }
        sg.bigo.ads.core.player.b.e eVar = new sg.bigo.ads.core.player.b.e(((c) this).a.getContext(), i2, i, bVarB, aVar);
        eVar.setClickable(this.h);
        a(eVar);
        eVar.setPlayInfo$505cff1c(aVar.c(((c) this).a.getContext()));
        eVar.setOnEventListener(cVar);
        this.f = new a(eVar);
        this.b = eVar;
    }

    public final void a(sg.bigo.ads.core.player.b.b bVar) {
        sg.bigo.ads.core.player.b.f fVar = this.b;
        if (fVar instanceof sg.bigo.ads.core.player.b.e) {
            ((sg.bigo.ads.core.player.b.e) fVar).setIVideoPlayerViewListener(bVar);
        }
    }

    public final void a(@NonNull sg.bigo.ads.core.player.b.d dVar) {
        dVar.setVPAIDClickable(this.h);
        a((View) dVar);
        this.f = new a(dVar);
        this.b = dVar;
    }

    public final void a(boolean z) {
        sg.bigo.ads.core.player.b.f fVar = this.b;
        if (fVar != null) {
            fVar.setClickable(z);
        } else {
            this.h = z;
        }
    }

    public final boolean a() {
        sg.bigo.ads.core.player.b.f fVar = this.b;
        return fVar != null ? fVar.isClickable() : this.h;
    }

    public final boolean a(int i, int i2) {
        int i3;
        boolean zB = b(i, i2);
        if ((super.a(i, i2) && (b(i, i2) ^ true)) && this.d.booleanValue()) {
            i3 = 9;
        } else {
            if (!zB || !this.e.booleanValue()) {
                return false;
            }
            i3 = 5;
        }
        a(i3);
        return true;
    }

    public final void b() {
        sg.bigo.ads.core.player.b.f fVar = this.b;
        if (fVar != null) {
            fVar.performClick();
        }
    }

    public final int c() {
        AdImageView adImageView = this.c;
        if (adImageView == null || adImageView.getDrawable() == null) {
            return 0;
        }
        return this.c.getDrawable().getIntrinsicHeight();
    }

    public final int d() {
        AdImageView adImageView = this.c;
        if (adImageView == null || adImageView.getDrawable() == null) {
            return 0;
        }
        return this.c.getDrawable().getIntrinsicWidth();
    }
}
