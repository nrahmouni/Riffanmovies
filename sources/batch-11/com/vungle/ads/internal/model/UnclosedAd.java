package com.vungle.ads.internal.model;

import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.u1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: UnclosedAd.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@f
public final class UnclosedAd {
    public static final Companion Companion = new Companion(null);
    private final String eventId;
    private String sessionId;

    /* JADX INFO: compiled from: UnclosedAd.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<UnclosedAd> serializer() {
            return UnclosedAd$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UnclosedAd(int i, String str, String str2, u1 u1Var) {
        if (1 != (i & 1)) {
            k1.a(i, 1, UnclosedAd$$serializer.INSTANCE.getDescriptor());
        }
        this.eventId = str;
        if ((i & 2) == 0) {
            this.sessionId = "";
        } else {
            this.sessionId = str2;
        }
    }

    public static /* synthetic */ UnclosedAd copy$default(UnclosedAd unclosedAd, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unclosedAd.eventId;
        }
        if ((i & 2) != 0) {
            str2 = unclosedAd.sessionId;
        }
        return unclosedAd.copy(str, str2);
    }

    public static /* synthetic */ void getEventId$annotations() {
    }

    public static /* synthetic */ void getSessionId$annotations() {
    }

    public final String component1() {
        return this.eventId;
    }

    public final String component2() {
        return this.sessionId;
    }

    public final UnclosedAd copy(String str, String str2) {
        p.g(str, "eventId");
        p.g(str2, "sessionId");
        return new UnclosedAd(str, str2);
    }

    public boolean equals(Object obj) {
        if (obj == null || !p.b(UnclosedAd.class, obj.getClass())) {
            return false;
        }
        UnclosedAd unclosedAd = (UnclosedAd) obj;
        return p.b(this.eventId, unclosedAd.eventId) && p.b(this.sessionId, unclosedAd.sessionId);
    }

    public String toString() {
        return "UnclosedAd(eventId=" + this.eventId + ", sessionId=" + this.sessionId + ')';
    }

    public UnclosedAd(String str, String str2) {
        p.g(str, "eventId");
        p.g(str2, "sessionId");
        this.eventId = str;
        this.sessionId = str2;
    }

    public static final void write$Self(UnclosedAd unclosedAd, d dVar, ti.f fVar) {
        p.g(unclosedAd, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        dVar.E(fVar, 0, unclosedAd.eventId);
        if (dVar.h(fVar, 1) || !p.b(unclosedAd.sessionId, "")) {
            dVar.E(fVar, 1, unclosedAd.sessionId);
        }
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return (this.eventId.hashCode() * 31) + this.sessionId.hashCode();
    }

    public final void setSessionId(String str) {
        p.g(str, "<set-?>");
        this.sessionId = str;
    }

    public /* synthetic */ UnclosedAd(String str, String str2, int i, i iVar) {
        this(str, (i & 2) != 0 ? "" : str2);
    }
}
