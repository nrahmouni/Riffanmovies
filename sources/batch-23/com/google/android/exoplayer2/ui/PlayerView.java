package com.google.android.exoplayer2.ui;

import a5.c;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import chuangyuan.ycj.videolibrary.R;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.render.RenderSurfaceView;
import com.google.android.exoplayer2.render.RenderTextureView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import e5.h0;
import f5.i;
import j3.f;
import j3.l0;
import j3.m0;
import java.util.List;
import r4.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class PlayerView extends FrameLayout {
    public final FrameLayout a;
    public final View b;
    public final com.google.android.exoplayer2.render.a c;
    public final AppCompatImageView d;
    public final SubtitleView e;
    public final PlayerControlView f;
    public final b g;
    public final FrameLayout h;
    public m0 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public FrameLayout q;

    public final class b extends m0.a implements j, i {
        public b() {
        }

        public void onCues(List<r4.b> list) {
            SubtitleView subtitleView = PlayerView.this.e;
            if (subtitleView != null) {
                subtitleView.onCues(list);
            }
        }

        public void onPlayerStateChanged(boolean z, int i) {
            if (PlayerView.this.l() && PlayerView.this.o) {
                PlayerView.this.j();
            } else {
                PlayerView.this.m(false);
            }
        }

        public void onPositionDiscontinuity(int i) {
            if (PlayerView.this.l() && PlayerView.this.o) {
                PlayerView.this.j();
            }
        }

        public void onRenderedFirstFrame() {
            if (PlayerView.this.b != null) {
                PlayerView.this.b.setVisibility(4);
            }
        }

        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            com.google.android.exoplayer2.render.a aVar;
            if (PlayerView.this.a == null || (aVar = PlayerView.this.c) == null) {
                return;
            }
            aVar.setPixelWidthHeightRatio(f);
            PlayerView.this.c.a(i, i2);
            PlayerView.this.c.b(0, 0);
        }

        public void u(TrackGroupArray trackGroupArray, c cVar) {
            PlayerView.this.s(false);
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    @SuppressLint({"InlinedApi"})
    public final boolean k(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    public final boolean n(Bitmap bitmap) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                this.d.setImageBitmap(bitmap);
                this.d.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final boolean o(Metadata metadata) {
        for (int i = 0; i < metadata.d(); i++) {
            Metadata.Entry entryC = metadata.c(i);
            if (entryC instanceof ApicFrame) {
                byte[] bArr = ((ApicFrame) entryC).e;
                return n(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        int color;
        boolean zHasValue;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        int i3;
        super(context, attributeSet, i);
        this.p = false;
        if (isInEditMode()) {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            ImageView imageView = new ImageView(context);
            if (h0.a >= 23) {
                g(getResources(), imageView);
            } else {
                f(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int resourceId = R.layout.simple_exo_view;
        int i4 = 4;
        int i5 = 5000;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PlayerView, 0, 0);
            try {
                int i6 = R.styleable.PlayerView_shutter_background_color;
                zHasValue = typedArrayObtainStyledAttributes.hasValue(i6);
                color = typedArrayObtainStyledAttributes.getColor(i6, 0);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlayerView_player_layout_id, resourceId);
                z3 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_use_artwork, true);
                z4 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_use_controller, true);
                i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerView_surface_type, 1);
                i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerView_resize_mode, 4);
                i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.PlayerView_show_timeout, 5000);
                z5 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_hide_on_touch, true);
                z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_auto_show, true);
                this.l = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_keep_content_on_player_reset, this.l);
                boolean z7 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                z2 = z7;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z = true;
            z2 = true;
            color = 0;
            zHasValue = false;
            z3 = true;
            z4 = true;
            i2 = 1;
            z5 = true;
        }
        this.q = (FrameLayout) LayoutInflater.from(context).inflate(resourceId, this);
        this.g = new b();
        setDescendantFocusability(262144);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.exo_content_frame);
        this.a = frameLayout;
        View viewFindViewById = findViewById(R.id.exo_shutter);
        this.b = viewFindViewById;
        if (viewFindViewById != null && zHasValue) {
            viewFindViewById.setBackgroundColor(color);
        }
        if (frameLayout == null || i2 == 0) {
            z6 = true;
            this.c = null;
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
            com.google.android.exoplayer2.render.a renderTextureView = i2 == 2 ? new RenderTextureView(context) : new RenderSurfaceView(context);
            this.c = renderTextureView;
            if (i2 == 2) {
                z6 = true;
                ((RenderTextureView) renderTextureView).setTakeOverSurfaceTexture(true);
            } else {
                z6 = true;
            }
            renderTextureView.getRenderView().setLayoutParams(layoutParams);
            frameLayout.addView(renderTextureView.getRenderView(), 0);
            renderTextureView.c(i4);
        }
        this.h = (FrameLayout) findViewById(R.id.exo_overlay);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.exo_artwork);
        this.d = appCompatImageView;
        this.k = (!z3 || appCompatImageView == null) ? false : z6;
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.e = subtitleView;
        if (subtitleView != null) {
            subtitleView.f();
            subtitleView.g();
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R.id.exo_controller);
        View viewFindViewById2 = findViewById(R.id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f = playerControlView;
            i3 = 0;
        } else if (viewFindViewById2 != null) {
            i3 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f = playerControlView2;
            playerControlView2.setLayoutParams(viewFindViewById2.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById2);
            viewGroup.removeView(viewFindViewById2);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i3 = 0;
            this.f = null;
        }
        PlayerControlView playerControlView3 = this.f;
        this.m = playerControlView3 == null ? i3 : i5;
        this.p = z5;
        this.n = z;
        this.o = z2;
        this.j = (!z4 || playerControlView3 == null) ? i3 : z6;
        j();
    }

    public static void f(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R.drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color));
    }

    @TargetApi(23)
    public static void g(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R.drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        m0 m0Var = this.i;
        if (m0Var != null && m0Var.isPlayingAd()) {
            this.h.requestFocus();
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean z = k(keyEvent.getKeyCode()) && this.j && !this.f.J();
        m(true);
        return z || h(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        View view = this.b;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public boolean getControllerAutoShow() {
        return this.n;
    }

    public boolean getControllerHideOnTouch() {
        return this.p;
    }

    public int getControllerShowTimeoutMs() {
        return this.m;
    }

    public m0 getPlayer() {
        return this.i;
    }

    public int getResizeMode() {
        e5.a.f(this.a != null);
        return this.c.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.e;
    }

    public boolean getUseController() {
        return this.j;
    }

    public com.google.android.exoplayer2.render.a getVideoSurfaceView() {
        return this.c;
    }

    public boolean h(KeyEvent keyEvent) {
        return this.j && this.f.B(keyEvent);
    }

    public void i() {
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(android.R.color.transparent);
            this.d.setVisibility(4);
        }
    }

    public void j() {
        PlayerControlView playerControlView = this.f;
        if (playerControlView != null) {
            playerControlView.E();
        }
    }

    public final boolean l() {
        m0 m0Var = this.i;
        return m0Var != null && m0Var.isPlayingAd() && this.i.getPlayWhenReady();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.j || this.i == null || motionEvent.getActionMasked() != 0) {
            return false;
        }
        if (!this.f.J()) {
            m(true);
        } else if (this.p) {
            this.f.E();
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!this.j || this.i == null) {
            return false;
        }
        m(true);
        return true;
    }

    public boolean p() {
        m0 m0Var = this.i;
        if (m0Var == null) {
            return true;
        }
        int playbackState = m0Var.getPlaybackState();
        return this.n && (playbackState == 1 || playbackState == 4 || !this.i.getPlayWhenReady());
    }

    public final void r(boolean z) {
        if (this.j) {
            this.f.setShowTimeoutMs(z ? 0 : this.m);
            this.f.U();
        }
    }

    public void s(boolean z) {
        m0 m0Var = this.i;
        if (m0Var == null || m0Var.getCurrentTrackGroups().c()) {
            if (this.l) {
                return;
            }
            i();
            e();
            return;
        }
        if (z && !this.l) {
            e();
        }
        c currentTrackSelections = this.i.getCurrentTrackSelections();
        for (int i = 0; i < currentTrackSelections.a; i++) {
            if (this.i.getRendererType(i) == 2 && currentTrackSelections.a(i) != null) {
                i();
                return;
            }
        }
        e();
        this.k = true;
        for (int i2 = 0; i2 < currentTrackSelections.a; i2++) {
            com.google.android.exoplayer2.trackselection.c cVarA = currentTrackSelections.a(i2);
            if (cVarA != null) {
                for (int i3 = 0; i3 < cVarA.length(); i3++) {
                    Metadata metadata = cVarA.getFormat(i3).g;
                    if (metadata != null && o(metadata)) {
                        return;
                    }
                }
            }
        }
        i();
    }

    public void setControlDispatcher(@Nullable f fVar) {
        e5.a.f(this.f != null);
        this.f.setControlDispatcher(fVar);
    }

    public void setControllerAutoShow(boolean z) {
        this.n = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.o = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        e5.a.f(this.f != null);
        this.p = z;
    }

    public void setControllerShowTimeoutMs(int i) {
        e5.a.f(this.f != null);
        this.m = i;
        if (this.f.J()) {
            q();
        }
    }

    public void setControllerVisibilityListener(PlayerControlView.f fVar) {
        e5.a.f(this.f != null);
        this.f.setVisibilityListener(fVar);
    }

    public void setFastForwardIncrementMs(int i) {
        e5.a.f(this.f != null);
        this.f.setFastForwardIncrementMs(i);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.l != z) {
            this.l = z;
            s(false);
        }
    }

    public void setPlaybackPreparer(@Nullable l0 l0Var) {
        e5.a.f(this.f != null);
        this.f.setPlaybackPreparer(l0Var);
    }

    public void setPlayer(m0 m0Var) {
        m0 m0Var2 = this.i;
        if (m0Var2 == m0Var) {
            return;
        }
        if (m0Var2 != null) {
            m0Var2.e(this.g);
            m0.d videoComponent = this.i.getVideoComponent();
            if (videoComponent != null) {
                videoComponent.b(this.g);
                Object obj = this.c;
                if (obj instanceof TextureView) {
                    videoComponent.clearVideoTextureView((TextureView) obj);
                } else if (obj instanceof SurfaceView) {
                    videoComponent.clearVideoSurfaceView((SurfaceView) obj);
                }
            }
            m0.c textComponent = this.i.getTextComponent();
            if (textComponent != null) {
                textComponent.f(this.g);
            }
        }
        this.i = m0Var;
        if (this.j) {
            this.f.setPlayer(m0Var);
        }
        SubtitleView subtitleView = this.e;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        s(true);
        if (m0Var == null) {
            j();
            i();
            return;
        }
        m0.d videoComponent2 = m0Var.getVideoComponent();
        if (videoComponent2 != null) {
            Object obj2 = this.c;
            if (obj2 instanceof TextureView) {
                videoComponent2.setVideoTextureView((TextureView) obj2);
            } else if (obj2 instanceof SurfaceView) {
                videoComponent2.setVideoSurfaceView((SurfaceView) obj2);
            }
            videoComponent2.d(this.g);
        }
        m0.c textComponent2 = m0Var.getTextComponent();
        if (textComponent2 != null) {
            textComponent2.c(this.g);
        }
        m0Var.a(this.g);
        m(false);
        s(false);
    }

    public void setRepeatToggleModes(int i) {
        e5.a.f(this.f != null);
        this.f.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        e5.a.f(this.a != null);
        this.c.c(i);
    }

    public void setRewindIncrementMs(int i) {
        e5.a.f(this.f != null);
        this.f.setRewindIncrementMs(i);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        e5.a.f(this.f != null);
        this.f.setShowMultiWindowTimeBar(z);
    }

    public void setShowShuffleButton(boolean z) {
        e5.a.f(this.f != null);
        this.f.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.b;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseController(boolean z) {
        e5.a.f((z && this.f == null) ? false : true);
        if (this.j == z) {
            return;
        }
        this.j = z;
        if (z) {
            this.f.setPlayer(this.i);
            return;
        }
        PlayerControlView playerControlView = this.f;
        if (playerControlView != null) {
            playerControlView.E();
            this.f.setPlayer(null);
        }
    }

    public void m(boolean z) {
        boolean z2;
        if ((!l() || !this.o) && this.j) {
            if (this.f.J() && this.f.getShowTimeoutMs() <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zP = p();
            if (z || z2 || zP) {
                r(zP);
            }
        }
    }

    public void q() {
        r(p());
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        com.google.android.exoplayer2.render.a aVar = this.c;
        if (aVar instanceof SurfaceView) {
            aVar.getRenderView().setVisibility(i);
        }
    }
}
