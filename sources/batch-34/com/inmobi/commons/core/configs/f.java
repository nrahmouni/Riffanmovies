package com.inmobi.commons.core.configs;

import com.inmobi.media.Q6;
import com.inmobi.media.Rb;
import com.inmobi.media.Sb;
import com.inmobi.media.Tb;
import com.inmobi.media.U5;
import com.inmobi.media.Ub;
import com.inmobi.media.Vb;
import com.inmobi.media.tb;
import com.inmobi.media.ub;
import com.inmobi.media.v6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f {
    public static U5 a() {
        return new U5().a(new ub("carrierNames", SignalsConfig.NovatiqConfig.class), (tb) new v6(new Rb(), String.class)).a(new ub("control", SignalsConfig.SessionConfig.class), (tb) new v6(new Sb(), Integer.TYPE)).a(new ub("generalKeys", SignalsConfig.PublisherConfig.class), (tb) new Q6(new Tb(), String.class)).a(new ub("adSpecificKeys", SignalsConfig.PublisherConfig.class), (tb) new Q6(new Ub(), String.class)).a(new ub("versionList", SignalsConfig.Purchases.class), (tb) new v6(new Vb(), String.class));
    }
}
