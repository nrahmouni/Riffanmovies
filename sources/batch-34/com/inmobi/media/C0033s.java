package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;

/* JADX INFO: renamed from: com.inmobi.media.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0033s {
    public static AudioManager b;
    public static C0029n c;
    public static ScheduledFuture f;
    public static C0032q h;
    public static final C0033s a = new C0033s();
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final AtomicReference e = new AtomicReference(null);
    public static final Set g = Collections.synchronizedSet(new LinkedHashSet());

    public static void a(f5 f5Var, Ka ka) {
        wh.p.g(ka, "listener");
        ((ScheduledThreadPoolExecutor) m4.c.getValue()).execute(new z6.f6(f5Var, ka));
    }

    public static final void b(f5 f5Var, Ka ka) {
        wh.p.g(ka, "$listener");
        if (f5Var != null) {
            ((g5) f5Var).c("AdAudioTracker", "Adding audio volume change listener. Existing listeners - " + g.size());
        }
        Set<WeakReference> set = g;
        wh.p.f(set, "listeners");
        for (WeakReference weakReference : set) {
            if (weakReference.get() == null) {
                g.remove(weakReference);
            }
        }
        Set set2 = g;
        boolean zIsEmpty = set2.isEmpty();
        set2.add(new WeakReference(ka));
        Float f2 = (Float) e.get();
        Float fValueOf = f2 != null ? Float.valueOf(y2.a(f2.floatValue() * 100.0f)) : null;
        ka.a.b("window.mraidview.broadcastEvent('audioVolumeChange', " + fValueOf + ");");
        if (!zIsEmpty) {
            if (f5Var != null) {
                ((g5) f5Var).c("AdAudioTracker", "Resuming audio volume change listener");
                return;
            }
            return;
        }
        if (f5Var != null) {
            ((g5) f5Var).c("AdAudioTracker", "Starting audio volume change listener");
        }
        Context contextD = Kb.d();
        if (contextD == null) {
            if (f5Var != null) {
                ((g5) f5Var).b("AdAudioTracker", "Context is null. Cannot start audio volume tracking");
            }
            a((Float) null);
            return;
        }
        LinkedHashMap linkedHashMap = K2.a;
        Throwable th = Result.exceptionOrNull-impl(z2.a(new r(f5Var, contextD, ((AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getMraid3Config().getMuteChangeInterval())));
        if (th != null) {
            if (f5Var != null) {
                ((g5) f5Var).b("AdAudioTracker", "Error starting audio volume tracking - " + th.getMessage());
            }
            a((Float) null);
        }
    }

    public static void c(f5 f5Var, Ka ka) {
        wh.p.g(ka, "listener");
        ((ScheduledThreadPoolExecutor) m4.c.getValue()).execute(new z6.c6(f5Var, ka));
    }

    public static final void d(f5 f5Var, Ka ka) {
        wh.p.g(ka, "$listener");
        if (f5Var != null) {
            ((g5) f5Var).c("AdAudioTracker", "Removing audio volume change listener");
        }
        Set<WeakReference> set = g;
        wh.p.f(set, "listeners");
        for (WeakReference weakReference : set) {
            if (wh.p.b(weakReference.get(), ka)) {
                g.remove(weakReference);
            }
        }
        if (g.isEmpty()) {
            if (f5Var != null) {
                ((g5) f5Var).c("AdAudioTracker", "Stopping audio volume change listener");
            }
            Context contextD = Kb.d();
            if (contextD == null) {
                if (f5Var != null) {
                    ((g5) f5Var).b("AdAudioTracker", "Context is null. Cannot stop audio volume tracking");
                }
                a((Float) null);
                return;
            }
            if (!d.compareAndSet(true, false)) {
                if (f5Var != null) {
                    ((g5) f5Var).c("AdAudioTracker", "Audio volume tracking is already stopped");
                    return;
                }
                return;
            }
            if (f5Var != null) {
                ((g5) f5Var).c("AdAudioTracker", "Stopping audio volume tracking");
            }
            Throwable th = Result.exceptionOrNull-impl(z2.a(new C0031p(contextD)));
            if (th == null || f5Var == null) {
                return;
            }
            ((g5) f5Var).b("AdAudioTracker", "Error cleaning up audio volume tracker - " + th.getMessage());
        }
    }

    public static final void e() {
        if (d.get() && b()) {
            a(Float.valueOf(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD));
        }
    }

    public static void a(long j) {
        f = ((ScheduledThreadPoolExecutor) m4.c.getValue()).scheduleWithFixedDelay(new z6.e6(), 0L, j, TimeUnit.MILLISECONDS);
    }

    public static void c() {
        if (!E3.a.H()) {
            a((Float) null);
        } else {
            ((ScheduledThreadPoolExecutor) m4.c.getValue()).execute(new z6.d6());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0026 */
    public final synchronized float a() {
        float f2;
        boolean zB = b();
        AudioManager audioManager = b;
        int streamVolume = audioManager != null ? audioManager.getStreamVolume(3) : 0;
        AudioManager audioManager2 = b;
        int streamMaxVolume = audioManager2 != null ? audioManager2.getStreamMaxVolume(3) : 0;
        if (zB || streamVolume < 0) {
            f2 = StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD;
        } else if (streamVolume > streamMaxVolume) {
            f2 = 1.0f;
        } else if (streamMaxVolume == 0) {
            f2 = StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD;
        } else {
            f2 = streamVolume / streamMaxVolume;
        }
        return f2;
    }

    public static void a(Float f2) {
        if (wh.p.a((Float) e.getAndSet(f2), f2)) {
            return;
        }
        Iterator it = g.iterator();
        while (it.hasNext()) {
            Ka ka = (Ka) ((WeakReference) it.next()).get();
            if (ka != null) {
                Float fValueOf = f2 != null ? Float.valueOf(y2.a(f2.floatValue() * 100.0f)) : null;
                ka.a.b("window.mraidview.broadcastEvent('audioVolumeChange', " + fValueOf + ");");
            }
        }
    }

    public static final void d() {
        a(Float.valueOf(a.a()));
    }

    public static boolean b() {
        if (E3.a.H()) {
            AudioManager audioManager = b;
            if (audioManager != null && audioManager.isStreamMute(3)) {
                return true;
            }
        } else {
            AudioManager audioManager2 = b;
            if (audioManager2 != null && audioManager2.getStreamVolume(3) == 0) {
                return true;
            }
        }
        return Kb.o();
    }
}
