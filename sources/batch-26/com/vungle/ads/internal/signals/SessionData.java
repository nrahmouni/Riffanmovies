package com.vungle.ads.internal.signals;

import com.vungle.ads.internal.model.UnclosedAd;
import com.vungle.ads.internal.model.UnclosedAd$;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.u1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: SessionData.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@f
public final class SessionData {
    public static final Companion Companion = new Companion(null);
    private final int sessionCount;
    private long sessionCreationTime;
    private int sessionDepthCounter;
    private long sessionDuration;
    private final String sessionId;
    private List<SignaledAd> signaledAd;
    private List<UnclosedAd> unclosedAd;

    /* JADX INFO: compiled from: SessionData.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<SessionData> serializer() {
            return SessionData$$serializer.INSTANCE;
        }
    }

    public SessionData(int i) {
        this.sessionCount = i;
        String string = UUID.randomUUID().toString();
        p.f(string, "randomUUID().toString()");
        this.sessionId = string;
        this.sessionCreationTime = System.currentTimeMillis() / 1000;
        this.signaledAd = new ArrayList();
        this.unclosedAd = new ArrayList();
    }

    public static /* synthetic */ SessionData copy$default(SessionData sessionData, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sessionData.sessionCount;
        }
        return sessionData.copy(i);
    }

    public static /* synthetic */ void getSessionCount$annotations() {
    }

    public static /* synthetic */ void getSessionCreationTime$annotations() {
    }

    public static /* synthetic */ void getSessionDepthCounter$annotations() {
    }

    public static /* synthetic */ void getSessionDuration$annotations() {
    }

    public static /* synthetic */ void getSessionId$annotations() {
    }

    public static /* synthetic */ void getSignaledAd$annotations() {
    }

    public static /* synthetic */ void getUnclosedAd$annotations() {
    }

    public final int component1() {
        return this.sessionCount;
    }

    public final SessionData copy(int i) {
        return new SessionData(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SessionData) && this.sessionCount == ((SessionData) obj).sessionCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.sessionCount);
    }

    public String toString() {
        return "SessionData(sessionCount=" + this.sessionCount + ')';
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001c */
    public static final void write$Self(SessionData sessionData, d dVar, ti.f fVar) {
        boolean z;
        p.g(sessionData, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        dVar.v(fVar, 0, sessionData.sessionCount);
        if (dVar.h(fVar, 1)) {
            z = true;
        } else {
            String str = sessionData.sessionId;
            String string = UUID.randomUUID().toString();
            p.f(string, "randomUUID().toString()");
            if (p.b(str, string)) {
                z = false;
            } else {
                z = true;
            }
        }
        if (z) {
            dVar.E(fVar, 1, sessionData.sessionId);
        }
        if (dVar.h(fVar, 2) || sessionData.sessionCreationTime != System.currentTimeMillis() / 1000) {
            dVar.D(fVar, 2, sessionData.sessionCreationTime);
        }
        if (dVar.h(fVar, 3) || !p.b(sessionData.signaledAd, new ArrayList())) {
            dVar.y(fVar, 3, new vi.f(SignaledAd$$serializer.INSTANCE), sessionData.signaledAd);
        }
        if (dVar.h(fVar, 4) || sessionData.sessionDuration != 0) {
            dVar.D(fVar, 4, sessionData.sessionDuration);
        }
        if (dVar.h(fVar, 5) || sessionData.sessionDepthCounter != 0) {
            dVar.v(fVar, 5, sessionData.sessionDepthCounter);
        }
        if (dVar.h(fVar, 6) || !p.b(sessionData.unclosedAd, new ArrayList())) {
            dVar.y(fVar, 6, new vi.f(UnclosedAd$.serializer.INSTANCE), sessionData.unclosedAd);
        }
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public final long getSessionCreationTime() {
        return this.sessionCreationTime;
    }

    public final int getSessionDepthCounter() {
        return this.sessionDepthCounter;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final List<SignaledAd> getSignaledAd() {
        return this.signaledAd;
    }

    public final List<UnclosedAd> getUnclosedAd() {
        return this.unclosedAd;
    }

    public final void setSessionCreationTime(long j) {
        this.sessionCreationTime = j;
    }

    public final void setSessionDepthCounter(int i) {
        this.sessionDepthCounter = i;
    }

    public final void setSessionDuration(long j) {
        this.sessionDuration = j;
    }

    public final void setSignaledAd(List<SignaledAd> list) {
        p.g(list, "<set-?>");
        this.signaledAd = list;
    }

    public final void setUnclosedAd(List<UnclosedAd> list) {
        p.g(list, "<set-?>");
        this.unclosedAd = list;
    }

    public /* synthetic */ SessionData(int i, int i2, String str, long j, List list, long j2, int i3, List list2, u1 u1Var) {
        if (1 != (i & 1)) {
            k1.a(i, 1, SessionData$$serializer.INSTANCE.getDescriptor());
        }
        this.sessionCount = i2;
        if ((i & 2) == 0) {
            String string = UUID.randomUUID().toString();
            p.f(string, "randomUUID().toString()");
            this.sessionId = string;
        } else {
            this.sessionId = str;
        }
        if ((i & 4) == 0) {
            this.sessionCreationTime = System.currentTimeMillis() / 1000;
        } else {
            this.sessionCreationTime = j;
        }
        if ((i & 8) == 0) {
            this.signaledAd = new ArrayList();
        } else {
            this.signaledAd = list;
        }
        if ((i & 16) == 0) {
            this.sessionDuration = 0L;
        } else {
            this.sessionDuration = j2;
        }
        if ((i & 32) == 0) {
            this.sessionDepthCounter = 0;
        } else {
            this.sessionDepthCounter = i3;
        }
        if ((i & 64) == 0) {
            this.unclosedAd = new ArrayList();
        } else {
            this.unclosedAd = list2;
        }
    }
}
