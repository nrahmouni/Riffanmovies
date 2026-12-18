package com.inmobi.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class F7 {
    public final Context a;
    public final L8 b;
    public boolean c;
    public final Object d;
    public final AudioAttributes e;
    public AudioFocusRequest f;
    public AudioManager.OnAudioFocusChangeListener g;

    public final void a() {
        synchronized (this.d) {
            Object systemService = this.a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest audioFocusRequest = this.f;
                    if (audioFocusRequest != null) {
                        androidx.media.c.a(audioManager, audioFocusRequest);
                    }
                } else {
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.g;
                    if (onAudioFocusChangeListener != null) {
                        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                    }
                }
            }
            ih.s sVar = ih.s.a;
        }
    }

    public F7(Context context, L8 l8) {
        wh.p.g(context, "context");
        wh.p.g(l8, "audioFocusListener");
        this.a = context;
        this.b = l8;
        this.d = new Object();
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build();
        wh.p.f(audioAttributesBuild, "build(...)");
        this.e = audioAttributesBuild;
    }

    public final AudioManager.OnAudioFocusChangeListener b() {
        return new z6.w(this);
    }

    public final void c() {
        int iRequestAudioFocus;
        synchronized (this.d) {
            Object systemService = this.a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                if (this.g == null) {
                    this.g = b();
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    if (this.f == null) {
                        AudioFocusRequest.Builder audioAttributes = new AudioFocusRequest.Builder(2).setAudioAttributes(this.e);
                        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.g;
                        wh.p.d(onAudioFocusChangeListener);
                        AudioFocusRequest audioFocusRequestBuild = audioAttributes.setOnAudioFocusChangeListener(onAudioFocusChangeListener, new Handler(Looper.getMainLooper())).build();
                        wh.p.f(audioFocusRequestBuild, "build(...)");
                        this.f = audioFocusRequestBuild;
                    }
                    AudioFocusRequest audioFocusRequest = this.f;
                    wh.p.d(audioFocusRequest);
                    iRequestAudioFocus = androidx.media.b.a(audioManager, audioFocusRequest);
                } else {
                    iRequestAudioFocus = audioManager.requestAudioFocus(this.g, 3, 2);
                }
            } else {
                iRequestAudioFocus = 0;
            }
            ih.s sVar = ih.s.a;
        }
        if (iRequestAudioFocus == 1) {
            L8 l8 = this.b;
            l8.i();
            E8 e8 = l8.n;
            if (e8 == null || e8.d == null) {
                return;
            }
            e8.j = false;
            e8.i.removeView(e8.g);
            e8.i.removeView(e8.f);
            e8.a();
            return;
        }
        L8 l9 = this.b;
        l9.h();
        E8 e9 = l9.n;
        if (e9 == null || e9.d == null) {
            return;
        }
        e9.j = true;
        e9.i.removeView(e9.f);
        e9.i.removeView(e9.g);
        e9.b();
    }

    public static final void a(F7 f7, int i) {
        wh.p.g(f7, "this$0");
        if (i == -2) {
            synchronized (f7.d) {
                f7.c = true;
                ih.s sVar = ih.s.a;
            }
            L8 l8 = f7.b;
            l8.h();
            E8 e8 = l8.n;
            if (e8 == null || e8.d == null) {
                return;
            }
            e8.j = true;
            e8.i.removeView(e8.f);
            e8.i.removeView(e8.g);
            e8.b();
            return;
        }
        if (i == -1) {
            synchronized (f7.d) {
                f7.c = false;
                ih.s sVar2 = ih.s.a;
            }
            L8 l9 = f7.b;
            l9.h();
            E8 e9 = l9.n;
            if (e9 == null || e9.d == null) {
                return;
            }
            e9.j = true;
            e9.i.removeView(e9.f);
            e9.i.removeView(e9.g);
            e9.b();
            return;
        }
        if (i != 1) {
            return;
        }
        synchronized (f7.d) {
            if (f7.c) {
                L8 l10 = f7.b;
                if (l10.isPlaying()) {
                    l10.i();
                    E8 e10 = l10.n;
                    if (e10 != null && e10.d != null) {
                        e10.j = false;
                        e10.i.removeView(e10.g);
                        e10.i.removeView(e10.f);
                        e10.a();
                    }
                }
            }
            f7.c = false;
            ih.s sVar3 = ih.s.a;
        }
    }
}
