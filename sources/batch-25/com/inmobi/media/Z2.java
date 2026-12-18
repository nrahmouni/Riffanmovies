package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.VideoFeedsPlayer;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Z2 {
    public final h a;
    public final long b;
    public final String c = Z2.class.getSimpleName();
    public final d3 d = new d3();
    public long e = -1L;
    public final AtomicBoolean f = new AtomicBoolean();
    public final AtomicBoolean g = new AtomicBoolean();

    public final void a() {
        h hVar;
        h hVar2;
        Long lM;
        String strH;
        Boolean boolC;
        wh.p.d(this.c);
        h hVar3 = this.a;
        if (hVar3 != null && (boolC = hVar3.C()) != null) {
            boolean zBooleanValue = boolC.booleanValue();
            c3 c3Var = c3.a;
            Context contextD = Kb.d();
            if (contextD != null) {
                wh.p.d("c3");
                if (zBooleanValue != c3.d()) {
                    wh.p.d("c3");
                    ConcurrentHashMap concurrentHashMap = e6.b;
                    e6.a(d6.a(contextD, "c_data_store"), "isEnabled", zBooleanValue, false, 4, null);
                    if (!zBooleanValue) {
                        c3Var.e();
                    }
                }
            }
        }
        if (c3.d() && !this.f.getAndSet(true)) {
            this.e = System.currentTimeMillis();
            if (!this.g.get()) {
                h hVar4 = this.a;
                if ((hVar4 != null ? hVar4.h() : null) != null && (strH = this.a.h()) != null) {
                    d3 d3Var = this.d;
                    d3Var.getClass();
                    wh.p.g(strH, "<set-?>");
                    d3Var.a = strH;
                    wh.p.d(this.c);
                }
            }
            if (!this.g.get() && (hVar2 = this.a) != null && (lM = hVar2.m()) != null) {
                this.d.b = lM.longValue();
                wh.p.d(this.c);
            }
            if (!this.g.get()) {
                this.d.e = this.b;
                wh.p.d(this.c);
            }
            if (!this.g.get() && (hVar = this.a) != null) {
                this.d.f = hVar.n();
                wh.p.d(this.c);
            }
            long j = this.e / ((long) VideoFeedsPlayer.INTERVAL_TIME_PLAY_TIME_CD_THREAD);
            if (this.g.get()) {
                return;
            }
            this.d.c = j;
            wh.p.d(this.c);
        }
    }

    public Z2(h hVar, long j) {
        this.a = hVar;
        this.b = j;
    }

    public final void b() {
        if (!c3.d()) {
            wh.p.d(this.c);
            return;
        }
        if (!this.f.get()) {
            wh.p.d(this.c);
            return;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.e);
        if (!this.g.get()) {
            this.d.d = iCurrentTimeMillis;
            wh.p.d(this.c);
        }
        if (this.g.getAndSet(true)) {
            wh.p.d(this.c);
        } else {
            wh.p.d(this.c);
            Kb.a(new z6.f4(this));
        }
    }

    public static final void a(Z2 z2) {
        List listH;
        AdConfig.ContextualDataConfig contextualData;
        AdConfig.ContextualDataConfig contextualData2;
        AdConfig.ContextualDataConfig contextualData3;
        AdConfig.ContextualDataConfig contextualData4;
        wh.p.g(z2, "this$0");
        c3 c3Var = c3.a;
        d3 d3Var = z2.d;
        wh.p.g(d3Var, "contextualDataModel");
        synchronized (c3Var) {
            wh.p.d("c3");
            long jCurrentTimeMillis = System.currentTimeMillis();
            AdConfig adConfig = c3.e;
            int maxAdRecords = 0;
            long expiryTime = jCurrentTimeMillis - ((long) (((adConfig == null || (contextualData4 = adConfig.getContextualData()) == null) ? 0 : contextualData4.getExpiryTime()) * VideoFeedsPlayer.INTERVAL_TIME_PLAY_TIME_CD_THREAD));
            AdConfig adConfig2 = c3.e;
            c3.a(expiryTime, ((adConfig2 == null || (contextualData3 = adConfig2.getContextualData()) == null) ? 0 : contextualData3.getMaxAdRecords()) - 1);
            AdConfig adConfig3 = c3.e;
            if (adConfig3 == null || (contextualData2 = adConfig3.getContextualData()) == null || (listH = contextualData2.getSkipFields()) == null) {
                listH = jh.s.h();
            }
            String string = e3.a(d3Var, listH).toString();
            wh.p.f(string, "toString(...)");
            Z3 z3 = new Z3(a4.a(string, c3.f), jCurrentTimeMillis);
            c3.b.add(z3);
            Object objClone = c3.b.clone();
            wh.p.e(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            c3.c = (LinkedList) objClone;
            AdConfig adConfig4 = c3.e;
            if (adConfig4 != null && (contextualData = adConfig4.getContextualData()) != null) {
                maxAdRecords = contextualData.getMaxAdRecords();
            }
            wh.p.d("c3");
            Y2 y2 = (Y2) Db.d.getValue();
            y2.getClass();
            Objects.toString(z3);
            y2.a(z3);
            y2.a("id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > " + expiryTime + " ORDER BY timestamp DESC LIMIT " + maxAdRecords + ") foo);", null);
            ih.s sVar = ih.s.a;
        }
    }
}
