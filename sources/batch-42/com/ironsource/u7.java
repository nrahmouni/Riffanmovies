package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.p7;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class u7<Smash extends p7<?>> extends qw<Smash> {
    private boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(int i, boolean z, List<? extends Smash> list, boolean z2) {
        super(i, z, list);
        wh.p.g(list, com.ironsource.mediationsdk.d.h);
        this.h = z2;
    }

    public /* synthetic */ u7(int i, boolean z, List list, boolean z2, int i2, wh.i iVar) {
        this(i, z, list, (i2 & 8) != 0 ? false : z2);
    }

    public void c(Smash smash) {
        String str;
        wh.p.g(smash, "smash");
        if (!smash.w()) {
            IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.c() + " (non-bidder) is ready to load");
            smash.a(true);
            c().add(smash);
            return;
        }
        this.h = true;
        if (d() == 0) {
            str = "Advanced Loading: Starting to load bidder " + smash.c() + ". No other instances will be loaded at the same time.";
            smash.a(true);
            c().add(smash);
        } else {
            str = "Advanced Loading: Won't start loading bidder " + smash.c() + " as a non bidder is being loaded";
        }
        IronLog.INTERNAL.verbose(smash.g().name() + " - " + str);
        IronSourceUtils.sendAutomationLog(str);
    }

    public boolean e() {
        return super.e() || this.h;
    }
}
