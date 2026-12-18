package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.render.RenderTextureView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import j3.m0;
import j3.t0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ExoPlayerView extends PlayerView {
    public static final String z = ExoPlayerView.class.getName();
    public com.google.android.exoplayer2.render.a.b r;
    public final int s;
    public MotionEvent t;
    public MotionEvent u;
    public boolean v;
    public float w;
    public float x;
    public final com.google.android.exoplayer2.render.a.InterfaceC0020a y;

    public class a implements com.google.android.exoplayer2.render.a.InterfaceC0020a {
        @Override // com.google.android.exoplayer2.render.a.InterfaceC0020a
        public void b(com.google.android.exoplayer2.render.a.b bVar, int i, int i2, int i3) {
        }

        public a() {
        }

        @Override // com.google.android.exoplayer2.render.a.InterfaceC0020a
        public void a(com.google.android.exoplayer2.render.a.b bVar, int i, int i2) {
            Log.d(ExoPlayerView.z, "onSurfaceCreated : width = " + i + ", height = " + i2);
            if (ExoPlayerView.this.r == null) {
                ExoPlayerView.this.r = bVar;
                ExoPlayerView exoPlayerView = ExoPlayerView.this;
                exoPlayerView.x(exoPlayerView.r);
            }
        }

        @Override // com.google.android.exoplayer2.render.a.InterfaceC0020a
        public void c(com.google.android.exoplayer2.render.a.b bVar) {
            Log.d(ExoPlayerView.z, "onSurfaceDestroy..." + ((PlayerView) ExoPlayerView.this).c.toString());
            ExoPlayerView.this.r = null;
        }
    }

    public ExoPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public ExoPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s = 200;
        this.v = true;
        this.y = new a();
    }

    public FrameLayout getContentFrameLayout() {
        return ((PlayerView) this).q;
    }

    public PlayerControlView getControllerView() {
        return ((PlayerView) this).f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        m0 m0Var;
        if (!((PlayerView) this).p) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.v = true;
            MotionEvent motionEvent3 = this.u;
            if (motionEvent3 != null && (motionEvent2 = this.t) != null && y(motionEvent2, motionEvent3, motionEvent)) {
                this.v = false;
                PlayerControlView playerControlView = ((PlayerView) this).f;
                if (playerControlView != null && (m0Var = playerControlView.O) != null) {
                    if (m0Var.getPlayWhenReady()) {
                        PlayerControlView playerControlView2 = ((PlayerView) this).f;
                        playerControlView2.P.b(playerControlView2.O, false);
                        ((PlayerView) this).f.z(1);
                    } else {
                        PlayerControlView playerControlView3 = ((PlayerView) this).f;
                        playerControlView3.P.b(playerControlView3.O, true);
                    }
                }
            }
            this.w = motionEvent.getRawX();
            this.t = MotionEvent.obtain(motionEvent);
        } else if (action == 1) {
            if (this.v) {
                this.v = false;
                if (!((PlayerView) this).f.J()) {
                    ((PlayerView) this).f.S();
                    m(true);
                } else if (((PlayerView) this).p) {
                    ((PlayerView) this).f.T();
                }
            }
            this.u = MotionEvent.obtain(motionEvent);
        } else if (action != 2) {
            if (action == 3 && this.v) {
                this.v = false;
                if (!((PlayerView) this).f.J()) {
                    ((PlayerView) this).f.S();
                    m(true);
                } else if (((PlayerView) this).p) {
                    ((PlayerView) this).f.T();
                }
            }
        } else if (this.v) {
            float rawX = motionEvent.getRawX();
            this.x = rawX;
            if (Math.abs(rawX - this.w) > 2.0f) {
                this.v = false;
            }
        }
        return true;
    }

    public void setPlayer(m0 m0Var) {
        m0 m0Var2 = ((PlayerView) this).i;
        if (m0Var2 == m0Var) {
            return;
        }
        if (m0Var2 != null) {
            m0Var2.e(((PlayerView) this).g);
            m0.d videoComponent = ((PlayerView) this).i.getVideoComponent();
            if (videoComponent != null) {
                videoComponent.b(((PlayerView) this).g);
            }
            m0.c textComponent = ((PlayerView) this).i.getTextComponent();
            if (textComponent != null) {
                textComponent.f(((PlayerView) this).g);
            }
        }
        ((PlayerView) this).i = m0Var;
        if (((PlayerView) this).j) {
            ((PlayerView) this).f.setPlayer(m0Var);
        }
        SubtitleView subtitleView = ((PlayerView) this).e;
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
            videoComponent2.d(((PlayerView) this).g);
        }
        m0.c textComponent2 = m0Var.getTextComponent();
        if (textComponent2 != null) {
            textComponent2.c(((PlayerView) this).g);
        }
        m0Var.a(((PlayerView) this).g);
        m(false);
        s(false);
        if (((PlayerView) this).c.getRenderView() instanceof RenderTextureView) {
            ((RenderTextureView) ((PlayerView) this).c).setTakeOverSurfaceTexture(true);
        }
        com.google.android.exoplayer2.render.a.b bVar = this.r;
        if (bVar != null) {
            x(bVar);
        }
        ((PlayerView) this).c.setRenderCallback(this.y);
    }

    public final void x(com.google.android.exoplayer2.render.a.b bVar) {
        if (bVar != null) {
            bVar.a((t0) ((PlayerView) this).i);
        }
    }

    public final boolean y(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
        if (motionEvent3.getEventTime() - motionEvent2.getEventTime() > 200) {
            return false;
        }
        int x = ((int) motionEvent2.getX()) - ((int) motionEvent3.getX());
        int y = ((int) motionEvent2.getY()) - ((int) motionEvent3.getY());
        if ((x * x) + (y * y) >= 10000) {
            return false;
        }
        return true;
    }
}
