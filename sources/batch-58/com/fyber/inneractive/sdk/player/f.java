package com.fyber.inneractive.sdk.player;

import android.content.Context;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.U;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveVideoError;
import com.fyber.inneractive.sdk.flow.S;
import com.fyber.inneractive.sdk.model.vast.x;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class f implements com.fyber.inneractive.sdk.player.controller.p, com.fyber.inneractive.sdk.player.controller.o {
    public com.fyber.inneractive.sdk.player.controller.q a;
    public S b;
    public InneractiveAdRequest c;
    public com.fyber.inneractive.sdk.measurement.e d;
    public com.fyber.inneractive.sdk.measurement.g e;
    public q l;
    public int m;
    public com.fyber.inneractive.sdk.model.vast.r n;
    public p f = null;
    public boolean g = true;
    public boolean h = false;
    public volatile boolean i = false;
    public boolean j = false;
    public int k = 0;
    public final c o = new c(this);

    public abstract void a(InneractiveVideoError inneractiveVideoError, JSONObject jSONObject);

    public final void a(com.fyber.inneractive.sdk.player.mediaplayer.o oVar) {
        IAlog.a("IMediaPlayerFlowManager: onPlayerError called with: %s", new Object[]{oVar.getMessage()});
        a(new InneractiveVideoError(InneractiveVideoError.Error.ERROR_FAILED_PLAYING_MEDIA_FILE, oVar), new JSONObject());
        if (this.h) {
            IAlog.a("IMediaPlayerFlowManager: onPlayerError video was prepared. This is a critical error. Aborting!", new Object[0]);
            a(new InneractiveVideoError(InneractiveVideoError.Error.ERROR_FAILED_PLAYING_ALL_MEDIA_FILES, oVar), new JSONObject());
        }
    }

    public abstract void a(com.fyber.inneractive.sdk.response.i iVar, VideoClickOrigin videoClickOrigin, x... xVarArr);

    public final void c(boolean z) {
        try {
            S s = this.b;
            com.fyber.inneractive.sdk.response.g gVar = s != null ? (com.fyber.inneractive.sdk.response.g) ((com.fyber.inneractive.sdk.flow.x) s).b : null;
            u uVar = u.VAST_MEDIA_LOAD_RETRY_ATTEMPTED;
            InneractiveAdRequest inneractiveAdRequest = this.c;
            S s2 = this.b;
            JSONArray jSONArrayB = s2 == null ? null : ((com.fyber.inneractive.sdk.flow.x) s2).c.b();
            w wVar = new w(gVar);
            wVar.c = uVar;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
            if (this.n != null && gVar != null) {
                wVar.f.put(new com.fyber.inneractive.sdk.network.x().a(String.valueOf(z), "waudio").a(this.n.g, "url").a(this.n.e, "bitrate").a(TextUtils.isEmpty(this.n.d) ? "na" : this.n.d, "mime").a(this.n.a, "delivery").a(Integer.valueOf(this.k), "media_file_index").a(this.a.d(), "player").a);
            }
            wVar.a(null);
        } catch (Exception unused) {
        }
    }

    public f(Context context, com.fyber.inneractive.sdk.config.global.r rVar) {
        boolean zBooleanValue;
        Boolean boolC;
        com.fyber.inneractive.sdk.player.controller.q aVar = null;
        try {
            if (rVar != null && (boolC = ((com.fyber.inneractive.sdk.config.global.features.w) rVar.a(com.fyber.inneractive.sdk.config.global.features.w.class)).c("use_fmp_cache_mechanism")) != null) {
                zBooleanValue = boolC.booleanValue();
            } else {
                zBooleanValue = false;
            }
            aVar = new com.fyber.inneractive.sdk.player.controller.f(context, zBooleanValue, rVar);
        } catch (Throwable th) {
            if (IAlog.a <= 3) {
                IAlog.a("Failed creating exo player", new Object[0]);
                th.printStackTrace();
            }
        }
        aVar = aVar == null ? new com.fyber.inneractive.sdk.player.controller.a(context) : aVar;
        this.a = aVar;
        if (!aVar.b.contains(this)) {
            aVar.b.add(this);
        }
        com.fyber.inneractive.sdk.player.controller.q qVar = this.a;
        if (!qVar.c.contains(this)) {
            qVar.c.add(this);
        }
        this.a.f = this.o;
    }

    public static boolean a(int i, int i2, T t) {
        if (i2 == 1 || InneractiveAdManager.isCurrentUserAChild()) {
            return true;
        }
        if (i <= 15999) {
            return false;
        }
        U u = t != null ? ((com.fyber.inneractive.sdk.config.S) t).f : null;
        return (u == null || u.h == Skip.DEFAULT || u.j == UnitDisplayType.REWARDED) ? false : true;
    }

    public static int a(f fVar) {
        com.fyber.inneractive.sdk.response.e eVar;
        S s = fVar.b;
        if (s == null || (eVar = ((com.fyber.inneractive.sdk.flow.x) s).b) == null) {
            return -1;
        }
        return ((com.fyber.inneractive.sdk.response.e) ((com.fyber.inneractive.sdk.response.g) eVar)).y;
    }

    public static boolean a(com.fyber.inneractive.sdk.config.global.r rVar, com.fyber.inneractive.sdk.ignite.m mVar) {
        mVar.getClass();
        if (mVar == com.fyber.inneractive.sdk.ignite.m.TRUE_SINGLE_TAP && IAConfigManager.O.E.n() && rVar != null && rVar.a(com.fyber.inneractive.sdk.config.global.features.o.class) != null) {
            Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.o) rVar.a(com.fyber.inneractive.sdk.config.global.features.o.class)).c("enable_app_info_button");
            if (boolC != null ? boolC.booleanValue() : true) {
                return true;
            }
        }
        return false;
    }
}
