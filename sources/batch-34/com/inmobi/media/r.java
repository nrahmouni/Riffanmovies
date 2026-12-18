package com.inmobi.media;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class r extends Lambda implements vh.a {
    public final /* synthetic */ f5 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ long c;

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final ih.s invoke() {
        if (C0033s.d.compareAndSet(false, true)) {
            ((ScheduledThreadPoolExecutor) m4.c.getValue()).execute(new z6.y5(this.a, this.b, this.c));
            return ih.s.a;
        }
        f5 f5Var = this.a;
        if (f5Var == null) {
            return null;
        }
        ((g5) f5Var).c("AdAudioTracker", "Audio volume tracking is already started");
        return ih.s.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(f5 f5Var, Context context, long j) {
        super(0);
        this.a = f5Var;
        this.b = context;
        this.c = j;
    }

    public static final void a(f5 f5Var, Context context, long j) {
        if (f5Var != null) {
            ((g5) f5Var).c("AdAudioTracker", "Starting audio volume tracking");
        }
        if (C0033s.b == null) {
            Object systemService = context.getSystemService("audio");
            wh.p.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            C0033s.b = (AudioManager) systemService;
        }
        C0033s c0033s = C0033s.a;
        C0033s.a(j);
        C0032q c0032q = new C0032q(j);
        C0033s.h = c0032q;
        Kb.f().a(new int[]{IronSourceConstants.REWARDED_VIDEO_FETCH_AVAILABILITY_FALSE, 101}, c0032q);
        C0033s.c = new C0029n();
        context.registerReceiver(C0033s.c, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
        C0033s.a(Float.valueOf(c0033s.a()));
    }
}
