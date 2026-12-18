package io.bidmachine.analytics.internal;

import com.explorestack.protobuf.Struct;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.protobuf.sdk.Event;
import io.bidmachine.protobuf.sdk.Monitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class P extends Y<P> {
    private final String f;
    private final Struct g;
    private final List<Q> h;

    public P(String str, String str2, Struct struct, List<Q> list, p0 p0Var) {
        super(o0.c, str, p0Var, null, 8, null);
        this.f = str2;
        this.g = struct;
        this.h = list;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public P a() {
        return this;
    }

    public /* synthetic */ P(String str, String str2, Struct struct, List list, p0 p0Var, int i, wh.i iVar) {
        this(str, str2, struct, list, (i & 16) != 0 ? p0.g.a() : p0Var);
    }

    public byte[] b() {
        try {
            Result.a aVar = Result.Companion;
            Monitor.Builder name = Monitor.newBuilder().setName(this.f);
            List<Q> list = this.h;
            ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
            for (Q q : list) {
                Monitor.Record.Builder timestamp = Monitor.Record.newBuilder().setFields(b0.a(q.a())).setTimestamp(b0.a(q.f()));
                q0 q0VarB = q.b();
                if (q0VarB != null) {
                    timestamp.setError(Error.newBuilder().setName(q0VarB.a()).setError(Error.Data.newBuilder().setCode(Z.a(q0VarB.c()).getNumber()).setDescription(q0VarB.b()).build()).build());
                }
                arrayList.add(timestamp.build());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                name.addRecords((Monitor.Record) it.next());
            }
            return Event.newBuilder().setMonitor(name.build()).setExtrasPrivate(this.g).build().toByteArray();
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Result.constructor-impl(kotlin.c.a(th));
            return null;
        }
    }
}
