package com.inmobi.media;

import android.app.KeyguardManager;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import com.google.android.gms.ads.RequestConfiguration;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.InMobiVideoBridge;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class L8 extends TextureView implements MediaController.MediaPlayerControl {
    public static final String C = L8.class.getSimpleName();
    public final MediaPlayer.OnErrorListener A;
    public final K8 B;
    public Uri a;
    public Surface b;
    public g8 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public H8 i;
    public G8 j;
    public F8 k;
    public boolean l;
    public I8 m;
    public E8 n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public Handler s;
    public boolean t;
    public final F7 u;
    public MediaPlayer.OnVideoSizeChangedListener v;
    public final J8 w;
    public final MediaPlayer.OnCompletionListener x;
    public final MediaPlayer.OnInfoListener y;
    public final MediaPlayer.OnBufferingUpdateListener z;

    public static final void a(L8 l8, MediaPlayer mediaPlayer) {
        wh.p.g(l8, "this$0");
        try {
            l8.d();
        } catch (Exception e) {
            wh.p.f(C, "TAG");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public static final boolean b(L8 l8, MediaPlayer mediaPlayer, int i, int i2) {
        wh.p.g(l8, "this$0");
        if (3 != i) {
            return true;
        }
        l8.a(8, 8);
        return true;
    }

    public static final void c(L8 l8, MediaPlayer mediaPlayer, int i, int i2) {
        wh.p.g(l8, "this$0");
        l8.e = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        l8.f = videoHeight;
        if (l8.e == 0 || videoHeight == 0) {
            return;
        }
        l8.requestLayout();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void seekTo(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L8(Context context) {
        super(context);
        wh.p.g(context, "context");
        this.h = Integer.MIN_VALUE;
        Context context2 = getContext();
        wh.p.f(context2, "getContext(...)");
        this.u = new F7(context2, this);
        requestLayout();
        invalidate();
        this.v = new z6.t0(this);
        this.w = new J8(this);
        this.x = new z6.u0(this);
        this.y = new z6.v0(this);
        this.z = new z6.w0(this);
        this.A = new z6.x0(this);
        this.B = new K8(this);
    }

    private final void setVideoURI(Uri uri) {
        this.a = uri;
        e();
        requestLayout();
        invalidate();
    }

    public final void b() {
        try {
            if (this.a != null) {
                Kb.a(new z6.s0(this));
            }
        } catch (Exception unused) {
            wh.p.f(C, "TAG");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canPause() {
        return this.p;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekBackward() {
        return this.q;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekForward() {
        return this.r;
    }

    public final void d() {
        g8 g8Var = this.c;
        if (g8Var != null) {
            g8Var.a = 5;
        }
        if (g8Var != null) {
            g8Var.b = 5;
        }
        E8 e8 = this.n;
        if (e8 != null) {
            e8.c();
        }
        I8 i8 = this.m;
        if (i8 != null) {
            i8.removeMessages(1);
        }
        Object tag = getTag();
        if (tag instanceof C8) {
            C8 c8 = (C8) tag;
            Object obj = ((D7) c8).t.get("didCompleteQ4");
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) obj).booleanValue()) {
                ((D7) c8).t.put("didCompleteQ4", Boolean.TRUE);
                H8 h8 = this.i;
                if (h8 != null) {
                    ((Z7) h8).a((byte) 3);
                }
            }
            ((D7) c8).t.put("didSignalVideoCompleted", Boolean.TRUE);
            HashMap map = ((D7) c8).t;
            if (map != null) {
                Boolean bool = Boolean.FALSE;
                map.put("didCompleteQ1", bool);
                map.put("didCompleteQ2", bool);
                map.put("didCompleteQ3", bool);
                map.put("didPause", bool);
                map.put("didStartPlaying", bool);
                map.put("didQ4Fire", bool);
            }
            if (c8.B) {
                start();
                return;
            }
            this.u.a();
            Object obj2 = ((D7) c8).t.get("isFullScreen");
            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj2).booleanValue()) {
                a(8, 0);
            }
        }
    }

    public final void e() {
        g8 g8Var;
        E8 mediaController;
        byte bByteValue;
        g8 g8VarA;
        if (this.a == null || this.b == null) {
            return;
        }
        if (this.c == null) {
            Object tag = getTag();
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (c8 != null) {
                Object obj = ((D7) c8).t.get("placementType");
                wh.p.e(obj, "null cannot be cast to non-null type kotlin.Byte");
                bByteValue = ((Byte) obj).byteValue();
            } else {
                bByteValue = 1;
            }
            if (1 == bByteValue) {
                g8VarA = new g8();
            } else {
                Object obj2 = g8.d;
                g8VarA = f8.a();
            }
            this.c = g8VarA;
            int i = this.d;
            if (i != 0) {
                g8VarA.setAudioSessionId(i);
            } else {
                this.d = g8VarA.getAudioSessionId();
            }
            try {
                g8 g8Var2 = this.c;
                if (g8Var2 != null) {
                    Context applicationContext = getContext().getApplicationContext();
                    Uri uri = this.a;
                    wh.p.d(uri);
                    g8Var2.setDataSource(applicationContext, uri, (Map<String, String>) null);
                }
            } catch (IOException unused) {
                g8 g8Var3 = this.c;
                if (g8Var3 != null) {
                    g8Var3.a = -1;
                }
                if (g8Var3 == null) {
                    return;
                }
                g8Var3.b = -1;
                return;
            }
        }
        try {
            g8 g8Var4 = this.c;
            if (g8Var4 != null) {
                g8Var4.setOnPreparedListener(this.w);
                g8Var4.setOnVideoSizeChangedListener(this.v);
                g8Var4.setOnCompletionListener(this.x);
                g8Var4.setOnErrorListener(this.A);
                g8Var4.setOnInfoListener(this.y);
                g8Var4.setOnBufferingUpdateListener(this.z);
                InMobiVideoBridge.MediaPlayerSetSurface(g8Var4, this.b);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                g8 g8Var5 = this.c;
                if (g8Var5 != null) {
                    g8Var5.setAudioAttributes(this.u.e);
                }
            } else {
                g8 g8Var6 = this.c;
                if (g8Var6 != null) {
                    g8Var6.setAudioStreamType(3);
                }
            }
            g8 g8Var7 = this.c;
            if (g8Var7 != null) {
                g8Var7.prepareAsync();
            }
            this.o = 0;
            g8 g8Var8 = this.c;
            if (g8Var8 != null) {
                g8Var8.a = 1;
            }
            if (g8Var8 != null && (mediaController = getMediaController()) != null) {
                mediaController.setMediaPlayer(this);
                mediaController.setEnabled(a());
                mediaController.d();
            }
            Object tag2 = getTag();
            if (tag2 instanceof C8) {
                Object obj3 = ((D7) ((C8) tag2)).t.get("shouldAutoPlay");
                wh.p.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) obj3).booleanValue() && (g8Var = this.c) != null) {
                    g8Var.b = 3;
                }
                Object obj4 = ((D7) ((C8) tag2)).t.get("didCompleteQ4");
                wh.p.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) obj4).booleanValue()) {
                    a(8, 0);
                    return;
                }
            }
            a(0, 0);
        } catch (Exception e) {
            g8 g8Var9 = this.c;
            if (g8Var9 != null) {
                g8Var9.a = -1;
            }
            if (g8Var9 != null) {
                g8Var9.b = -1;
            }
            this.A.onError(g8Var9, 1, 0);
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void f() {
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
        }
        this.b = null;
        g();
    }

    public final void g() {
        g8 g8Var;
        I8 i8 = this.m;
        if (i8 != null) {
            i8.removeMessages(1);
        }
        F7 f7 = this.u;
        f7.a();
        if (Build.VERSION.SDK_INT >= 26) {
            f7.f = null;
        }
        f7.g = null;
        Object tag = getTag();
        boolean z = tag instanceof C8;
        if (z) {
            ((D7) ((C8) tag)).t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
        }
        g8 g8Var2 = this.c;
        if (g8Var2 != null) {
            g8Var2.a = 0;
        }
        if (g8Var2 != null) {
            g8Var2.b = 0;
        }
        if (g8Var2 != null) {
            try {
                g8Var2.reset();
            } catch (Exception e) {
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        }
        g8 g8Var3 = this.c;
        if (g8Var3 != null) {
            g8Var3.setOnPreparedListener(null);
            g8Var3.setOnVideoSizeChangedListener(null);
            g8Var3.setOnCompletionListener(null);
            g8Var3.setOnErrorListener(null);
            g8Var3.setOnInfoListener(null);
            g8Var3.setOnBufferingUpdateListener(null);
        }
        if (z) {
            Object obj = ((D7) ((C8) tag)).t.get("placementType");
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Byte");
            if (((Byte) obj).byteValue() == 0 && (g8Var = this.c) != null) {
                g8Var.a();
            }
        } else {
            g8 g8Var4 = this.c;
            if (g8Var4 != null) {
                g8Var4.a();
            }
        }
        wh.p.f(C, "TAG");
        this.c = null;
    }

    public final F7 getAudioFocusManager$media_release() {
        return this.u;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.d == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.d = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.d;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.c != null) {
            return this.o;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        g8 g8Var = this.c;
        if (g8Var == null || !a()) {
            return 0;
        }
        return g8Var.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        g8 g8Var = this.c;
        if (g8Var == null || !a()) {
            return -1;
        }
        return g8Var.getDuration();
    }

    public final int getLastVolume() {
        return this.h;
    }

    public final MediaPlayer.OnVideoSizeChangedListener getMSizeChangedListener() {
        return this.v;
    }

    public final E8 getMediaController() {
        return this.n;
    }

    public final g8 getMediaPlayer() {
        return this.c;
    }

    public final boolean getPauseScheduled() {
        return this.t;
    }

    public final G8 getPlaybackEventListener() {
        return this.j;
    }

    public final H8 getQuartileCompletedListener() {
        return this.i;
    }

    public final int getState() {
        g8 g8Var = this.c;
        if (g8Var != null) {
            return g8Var.a;
        }
        return 0;
    }

    public final void h() {
        g8 g8Var = this.c;
        if (g8Var != null) {
            this.g = 0;
            g8Var.setVolume(0.0f, 0.0f);
            Object tag = getTag();
            if (tag instanceof C8) {
                ((D7) ((C8) tag)).t.put("currentMediaVolume", 0);
            }
        }
    }

    public final void i() {
        g8 g8Var = this.c;
        if (g8Var != null) {
            this.g = 1;
            g8Var.setVolume(1.0f, 1.0f);
            Object tag = getTag();
            if (tag instanceof C8) {
                ((D7) ((C8) tag)).t.put("currentMediaVolume", 15);
            }
        }
    }

    public final void k() {
        if (this.c != null) {
            if (isPlaying()) {
                this.u.c();
            } else {
                i();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059 */
    /* JADX WARN: Code duplicated, block: B:27:0x005b */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        try {
            int defaultSize = View.getDefaultSize(this.e, i);
            int defaultSize2 = View.getDefaultSize(this.f, i2);
            if (this.e > 0 && this.f > 0) {
                int mode = View.MeasureSpec.getMode(i);
                int size = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                int size2 = View.MeasureSpec.getSize(i2);
                if (mode == 1073741824 && mode2 == 1073741824) {
                    int i5 = this.e;
                    int i6 = i5 * size2;
                    int i7 = this.f;
                    int i8 = size * i7;
                    if (i6 < i8) {
                        i4 = i8 / i5;
                        defaultSize2 = i4;
                        defaultSize = size;
                    } else if (i6 > i8) {
                        defaultSize = i6 / i7;
                        defaultSize2 = size2;
                    } else {
                        defaultSize2 = size2;
                        defaultSize = size;
                    }
                } else if (mode == 1073741824) {
                    int i9 = (this.f * size) / this.e;
                    if (mode2 != Integer.MIN_VALUE || i9 <= size2) {
                        defaultSize2 = i9;
                    } else {
                        defaultSize2 = size2;
                    }
                    defaultSize = size;
                } else if (mode2 == 1073741824) {
                    i3 = (this.e * size2) / this.f;
                    if (mode != Integer.MIN_VALUE || i3 <= size) {
                        defaultSize = i3;
                        defaultSize2 = size2;
                    } else {
                        defaultSize2 = size2;
                        defaultSize = size;
                    }
                } else {
                    int i10 = this.e;
                    int i11 = this.f;
                    if (mode2 != Integer.MIN_VALUE || i11 <= size2) {
                        i3 = i10;
                        size2 = i11;
                    } else {
                        i3 = (size2 * i10) / i11;
                    }
                    if (mode != Integer.MIN_VALUE || i3 <= size) {
                        defaultSize = i3;
                        defaultSize2 = size2;
                    } else {
                        i4 = (i11 * size) / i10;
                        defaultSize2 = i4;
                        defaultSize = size;
                    }
                }
            }
            setMeasuredDimension(defaultSize, defaultSize2);
        } catch (Exception unused) {
            wh.p.f(C, "TAG");
        }
    }

    public final void setIsLockScreen(boolean z) {
        this.l = z;
    }

    public final void setLastVolume(int i) {
        this.h = i;
    }

    public final void setMSizeChangedListener(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        wh.p.g(onVideoSizeChangedListener, "<set-?>");
        this.v = onVideoSizeChangedListener;
    }

    public final void setMediaController(E8 e8) {
        E8 mediaController;
        if (e8 != null) {
            this.n = e8;
            if (this.c == null || (mediaController = getMediaController()) == null) {
                return;
            }
            mediaController.setMediaPlayer(this);
            mediaController.setEnabled(a());
            mediaController.d();
        }
    }

    public final void setMediaErrorListener(F8 f8) {
        this.k = f8;
    }

    public final void setPlaybackEventListener(G8 g8) {
        this.j = g8;
    }

    public final void setQuartileCompletedListener(H8 h8) {
        this.i = h8;
    }

    private final void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public final int getVideoVolume() {
        if (isPlaying()) {
            return this.g;
        }
        return -1;
    }

    public final int getVolume() {
        if (a()) {
            return this.g;
        }
        return -1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean isPlaying() {
        g8 g8Var;
        if (a() && (g8Var = this.c) != null && g8Var.isPlaying()) {
            return true;
        }
        return false;
    }

    public final void j() {
        g8 g8Var;
        if (a() && (g8Var = this.c) != null && g8Var.isPlaying()) {
            g8 g8Var2 = this.c;
            if (g8Var2 != null) {
                g8Var2.pause();
            }
            g8 g8Var3 = this.c;
            if (g8Var3 != null) {
                g8Var3.seekTo(0);
            }
            this.u.a();
            Object tag = getTag();
            if (tag instanceof C8) {
                C8 c8 = (C8) tag;
                HashMap map = ((D7) c8).t;
                Boolean bool = Boolean.TRUE;
                map.put("didPause", bool);
                ((D7) c8).t.put("seekPosition", 0);
                ((D7) c8).t.put("didCompleteQ4", bool);
            }
            g8 g8Var4 = this.c;
            if (g8Var4 != null) {
                g8Var4.a = 4;
            }
            G8 g8 = this.j;
            if (g8 != null) {
                ((a8) g8).a((byte) 4);
            }
        }
        g8 g8Var5 = this.c;
        if (g8Var5 != null) {
            g8Var5.b = 4;
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        g8 g8Var;
        if (a() && (g8Var = this.c) != null && g8Var.isPlaying()) {
            g8 g8Var2 = this.c;
            if (g8Var2 != null) {
                g8Var2.pause();
            }
            g8 g8Var3 = this.c;
            if (g8Var3 != null) {
                g8Var3.a = 4;
            }
            this.u.a();
            Object tag = getTag();
            if (tag instanceof C8) {
                C8 c8 = (C8) tag;
                ((D7) c8).t.put("didPause", Boolean.TRUE);
                ((D7) c8).t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
            }
            G8 g8 = this.j;
            if (g8 != null) {
                ((a8) g8).a((byte) 2);
            }
        }
        g8 g8Var4 = this.c;
        if (g8Var4 != null) {
            g8Var4.b = 4;
        }
        this.t = false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0056 */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0 */
    @Override // android.widget.MediaController.MediaPlayerControl
    public final void start() {
        C8 c8;
        boolean z;
        g8 g8Var;
        int iIntValue;
        boolean zC;
        I8 i8;
        g8 g8Var2;
        Object systemService = getContext().getSystemService("power");
        wh.p.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        Object systemService2 = getContext().getSystemService("keyguard");
        wh.p.e(systemService2, "null cannot be cast to non-null type android.app.KeyguardManager");
        boolean zIsKeyguardLocked = ((KeyguardManager) systemService2).isKeyguardLocked();
        boolean zIsInteractive = ((PowerManager) systemService).isInteractive();
        boolean zA = a();
        Object tag = getTag();
        if (tag instanceof C8) {
            c8 = (C8) tag;
        } else {
            c8 = null;
        }
        boolean z2 = false;
        if (c8 != null) {
            Object obj = ((D7) c8).t.get("shouldAutoPlay");
            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) obj).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        if (zA && !z) {
            a(8, 0);
        }
        if (zA && zIsInteractive && (g8Var = this.c) != null && !g8Var.isPlaying() && z && (this.l || !zIsKeyguardLocked)) {
            if (c8 != null) {
                Object obj2 = ((D7) c8).t.get("didCompleteQ4");
                wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                if (!((Boolean) obj2).booleanValue()) {
                    Object obj3 = ((D7) c8).t.get("seekPosition");
                    wh.p.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) obj3).intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                iIntValue = 0;
            }
            if (c8 != null) {
                zC = c8.c();
            } else {
                zC = false;
            }
            if (zC) {
                this.u.c();
            } else {
                c();
            }
            if (a() && (g8Var2 = this.c) != null) {
                g8Var2.seekTo(iIntValue);
            }
            g8 g8Var3 = this.c;
            if (g8Var3 != null) {
                InMobiVideoBridge.MediaPlayerStart(g8Var3);
            }
            g8 g8Var4 = this.c;
            if (g8Var4 != null) {
                g8Var4.a = 3;
            }
            a(8, 8);
            if (c8 != null) {
                HashMap map = ((D7) c8).t;
                Boolean bool = Boolean.FALSE;
                map.put("didCompleteQ4", bool);
                Object obj4 = ((D7) c8).t.get("didPause");
                wh.p.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) obj4).booleanValue()) {
                    G8 g8 = this.j;
                    if (g8 != null) {
                        ((a8) g8).a((byte) 3);
                    }
                    ((D7) c8).t.put("didPause", bool);
                } else {
                    G8 g9 = this.j;
                    if (g9 != null) {
                        ((a8) g9).a((byte) 1);
                    }
                }
                I8 i9 = this.m;
                if (i9 != null && !i9.hasMessages(1)) {
                    z2 = true;
                }
                if (z2 && (i8 = this.m) != null) {
                    i8.sendEmptyMessage(1);
                }
            }
            E8 e8 = this.n;
            if (e8 != null) {
                e8.d();
            }
        }
        g8 g8Var5 = this.c;
        if (g8Var5 != null) {
            g8Var5.b = 3;
        }
    }

    public static final void b(L8 l8) {
        wh.p.g(l8, "this$0");
        l8.pause();
    }

    public final void c() {
        if (this.c != null) {
            this.u.a();
            h();
        }
    }

    public static final void a(L8 l8, MediaPlayer mediaPlayer, int i) {
        wh.p.g(l8, "this$0");
        l8.o = i;
    }

    public static final boolean a(L8 l8, MediaPlayer mediaPlayer, int i, int i2) {
        wh.p.g(l8, "this$0");
        wh.p.f(C, "TAG");
        F8 f8 = l8.k;
        if (f8 != null) {
            b8 b8Var = (b8) f8;
            t7 t7Var = b8Var.a.b;
            if (!t7Var.t && (t7Var instanceof A8)) {
                try {
                    ((A8) t7Var).a(b8Var.b, i);
                } catch (Exception e) {
                    d8 d8Var = b8Var.a;
                    f5 f5Var = d8Var.f;
                    if (f5Var != null) {
                        String str = d8Var.g;
                        ((g5) f5Var).b(str, Ed.a(e, j6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in handling the onVideoError event; ")));
                    }
                }
            }
        }
        g8 g8Var = l8.c;
        if (g8Var != null) {
            g8Var.a = -1;
        }
        if (g8Var != null) {
            g8Var.b = -1;
        }
        E8 e8 = l8.n;
        if (e8 != null) {
            e8.c();
        }
        l8.b();
        return true;
    }

    public static final void a(L8 l8) {
        wh.p.g(l8, "this$0");
        String strValueOf = String.valueOf(l8.a);
        k1 k1VarA = Db.a();
        k1VarA.getClass();
        wh.p.g(strValueOf, "diskUrl");
        ArrayList arrayListA = R1.a(k1VarA, "disk_uri=? ", new String[]{strValueOf}, null, null, "created_ts DESC ", 1, 12);
        j jVar = arrayListA.isEmpty() ? null : (j) arrayListA.get(0);
        int iNextInt = Integer.MAX_VALUE & new Random().nextInt();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (jVar != null) {
            String str = jVar.b;
            wh.p.g(str, "url");
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (str == null) {
                str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            Db.a().a(new j(iNextInt, str, null, 0, jCurrentTimeMillis, jCurrentTimeMillis2, jCurrentTimeMillis3, 0L));
        }
    }

    public final boolean a() {
        g8 g8Var = this.c;
        if (g8Var == null) {
            return true;
        }
        int i = g8Var.a;
        return (i == -1 || i == 0 || i == 1) ? false : true;
    }

    public final void a(int i) {
        if (this.t || 4 == getState()) {
            return;
        }
        if (this.s == null) {
            this.s = new Handler(Looper.getMainLooper());
        }
        if (i > 0) {
            this.t = true;
            c();
            Handler handler = this.s;
            if (handler != null) {
                handler.postDelayed(new z6.y0(this), i * 1000);
                return;
            }
            return;
        }
        pause();
    }

    public final void a(int i, int i2) {
        if (this.c != null) {
            ViewParent parent = getParent();
            M8 m8 = parent instanceof M8 ? (M8) parent : null;
            ProgressBar progressBar = m8 != null ? m8.getProgressBar() : null;
            if (progressBar != null) {
                progressBar.setVisibility(i);
            }
            ViewParent parent2 = getParent();
            M8 m9 = parent2 instanceof M8 ? (M8) parent2 : null;
            ImageView posterImage = m9 != null ? m9.getPosterImage() : null;
            if (posterImage == null) {
                return;
            }
            posterImage.setVisibility(i2);
        }
    }
}
