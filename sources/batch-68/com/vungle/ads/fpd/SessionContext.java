package com.vungle.ads.fpd;

import com.vungle.ads.internal.util.RangeUtil;
import java.util.List;
import jh.b0;
import ri.b;
import ri.f;
import ui.d;
import vi.f0;
import vi.k1;
import vi.p0;
import vi.u1;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: SessionContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@f
public final class SessionContext {
    public static final Companion Companion = new Companion(null);
    private List<String> friends;
    private Float healthPercentile;
    private Float inGamePurchasesUSD;
    private Float levelPercentile;
    private String page;
    private Integer sessionDuration;
    private Integer sessionStartTime;
    private Integer signupDate;
    private Integer timeSpent;
    private String userID;
    private Float userLevelPercentile;
    private Float userScorePercentile;

    /* JADX INFO: compiled from: SessionContext.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<SessionContext> serializer() {
            return SessionContext$$serializer.INSTANCE;
        }
    }

    public SessionContext() {
    }

    private static /* synthetic */ void getFriends$annotations() {
    }

    private static /* synthetic */ void getHealthPercentile$annotations() {
    }

    private static /* synthetic */ void getInGamePurchasesUSD$annotations() {
    }

    private static /* synthetic */ void getLevelPercentile$annotations() {
    }

    private static /* synthetic */ void getPage$annotations() {
    }

    private static /* synthetic */ void getSessionDuration$annotations() {
    }

    private static /* synthetic */ void getSessionStartTime$annotations() {
    }

    private static /* synthetic */ void getSignupDate$annotations() {
    }

    private static /* synthetic */ void getTimeSpent$annotations() {
    }

    private static /* synthetic */ void getUserID$annotations() {
    }

    private static /* synthetic */ void getUserLevelPercentile$annotations() {
    }

    private static /* synthetic */ void getUserScorePercentile$annotations() {
    }

    public /* synthetic */ SessionContext(int i, Float f, String str, Integer num, Integer num2, Float f2, String str2, List list, Float f3, Float f4, Integer num3, Integer num4, Float f5, u1 u1Var) {
        if ((i & 0) != 0) {
            k1.a(i, 0, SessionContext$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.levelPercentile = null;
        } else {
            this.levelPercentile = f;
        }
        if ((i & 2) == 0) {
            this.page = null;
        } else {
            this.page = str;
        }
        if ((i & 4) == 0) {
            this.timeSpent = null;
        } else {
            this.timeSpent = num;
        }
        if ((i & 8) == 0) {
            this.signupDate = null;
        } else {
            this.signupDate = num2;
        }
        if ((i & 16) == 0) {
            this.userScorePercentile = null;
        } else {
            this.userScorePercentile = f2;
        }
        if ((i & 32) == 0) {
            this.userID = null;
        } else {
            this.userID = str2;
        }
        if ((i & 64) == 0) {
            this.friends = null;
        } else {
            this.friends = list;
        }
        if ((i & 128) == 0) {
            this.userLevelPercentile = null;
        } else {
            this.userLevelPercentile = f3;
        }
        if ((i & 256) == 0) {
            this.healthPercentile = null;
        } else {
            this.healthPercentile = f4;
        }
        if ((i & 512) == 0) {
            this.sessionStartTime = null;
        } else {
            this.sessionStartTime = num3;
        }
        if ((i & 1024) == 0) {
            this.sessionDuration = null;
        } else {
            this.sessionDuration = num4;
        }
        if ((i & 2048) == 0) {
            this.inGamePurchasesUSD = null;
        } else {
            this.inGamePurchasesUSD = f5;
        }
    }

    public static final void write$Self(SessionContext sessionContext, d dVar, ti.f fVar) {
        p.g(sessionContext, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        if (dVar.h(fVar, 0) || sessionContext.levelPercentile != null) {
            dVar.G(fVar, 0, f0.a, sessionContext.levelPercentile);
        }
        if (dVar.h(fVar, 1) || sessionContext.page != null) {
            dVar.G(fVar, 1, z1.a, sessionContext.page);
        }
        if (dVar.h(fVar, 2) || sessionContext.timeSpent != null) {
            dVar.G(fVar, 2, p0.a, sessionContext.timeSpent);
        }
        if (dVar.h(fVar, 3) || sessionContext.signupDate != null) {
            dVar.G(fVar, 3, p0.a, sessionContext.signupDate);
        }
        if (dVar.h(fVar, 4) || sessionContext.userScorePercentile != null) {
            dVar.G(fVar, 4, f0.a, sessionContext.userScorePercentile);
        }
        if (dVar.h(fVar, 5) || sessionContext.userID != null) {
            dVar.G(fVar, 5, z1.a, sessionContext.userID);
        }
        if (dVar.h(fVar, 6) || sessionContext.friends != null) {
            dVar.G(fVar, 6, new vi.f(z1.a), sessionContext.friends);
        }
        if (dVar.h(fVar, 7) || sessionContext.userLevelPercentile != null) {
            dVar.G(fVar, 7, f0.a, sessionContext.userLevelPercentile);
        }
        if (dVar.h(fVar, 8) || sessionContext.healthPercentile != null) {
            dVar.G(fVar, 8, f0.a, sessionContext.healthPercentile);
        }
        if (dVar.h(fVar, 9) || sessionContext.sessionStartTime != null) {
            dVar.G(fVar, 9, p0.a, sessionContext.sessionStartTime);
        }
        if (dVar.h(fVar, 10) || sessionContext.sessionDuration != null) {
            dVar.G(fVar, 10, p0.a, sessionContext.sessionDuration);
        }
        if (dVar.h(fVar, 11) || sessionContext.inGamePurchasesUSD != null) {
            dVar.G(fVar, 11, f0.a, sessionContext.inGamePurchasesUSD);
        }
    }

    public final SessionContext setFriends(List<String> list) {
        this.friends = list != null ? b0.D0(list) : null;
        return this;
    }

    public final SessionContext setHealthPercentile(float f) {
        if (RangeUtil.INSTANCE.isInRange(f, 0.0f, 100.0f)) {
            this.healthPercentile = Float.valueOf(f);
        }
        return this;
    }

    public final SessionContext setInGamePurchasesUSD(float f) {
        if (RangeUtil.isInRange$default(RangeUtil.INSTANCE, f, 0.0f, 0.0f, 4, (Object) null)) {
            this.inGamePurchasesUSD = Float.valueOf(f);
        }
        return this;
    }

    public final SessionContext setLevelPercentile(float f) {
        if (RangeUtil.INSTANCE.isInRange(f, 0.0f, 100.0f)) {
            this.levelPercentile = Float.valueOf(f);
        }
        return this;
    }

    public final SessionContext setPage(String str) {
        p.g(str, "page");
        this.page = str;
        return this;
    }

    public final SessionContext setUserID(String str) {
        p.g(str, "userID");
        this.userID = str;
        return this;
    }

    public final SessionContext setUserLevelPercentile(float f) {
        if (RangeUtil.INSTANCE.isInRange(f, 0.0f, 100.0f)) {
            this.userLevelPercentile = Float.valueOf(f);
        }
        return this;
    }

    public final SessionContext setUserScorePercentile(float f) {
        if (RangeUtil.INSTANCE.isInRange(f, 0.0f, 100.0f)) {
            this.userScorePercentile = Float.valueOf(f);
        }
        return this;
    }

    public final SessionContext setSessionDuration(int i) {
        this.sessionDuration = Integer.valueOf(i);
        return this;
    }

    public final SessionContext setSessionStartTime(int i) {
        this.sessionStartTime = Integer.valueOf(i);
        return this;
    }

    public final SessionContext setSignupDate(int i) {
        this.signupDate = Integer.valueOf(i);
        return this;
    }

    public final SessionContext setTimeSpent(int i) {
        this.timeSpent = Integer.valueOf(i);
        return this;
    }
}
