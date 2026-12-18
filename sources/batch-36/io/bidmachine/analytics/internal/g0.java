package io.bidmachine.analytics.internal;

import com.explorestack.protobuf.BytesValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.protobuf.sdk.Event;
import io.bidmachine.protobuf.sdk.Reader;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g0 extends Y<g0> {
    private final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Struct f41g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<h0> f42h;
    private final a i;

    public interface a {
        BytesValue a(h0.a aVar);
    }

    public g0(String str, String str2, Struct struct, List<h0> list, a aVar, p0 p0Var) {
        super(o0.c, str, p0Var, null, 8, null);
        this.f = str2;
        this.f41g = struct;
        this.f42h = list;
        this.i = aVar;
    }

    public byte[] b() {
        Object next;
        Timestamp timestampA;
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            Reader.Builder name = Reader.newBuilder().setName(this.f);
            List<h0> list = this.f42h;
            ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
            for (h0 h0Var : list) {
                Reader.Record.Builder rule = Reader.Record.newBuilder().setRule(Reader.Rule.newBuilder().setGeneralRule(Reader.Rule.GeneralRule.newBuilder().setTag(b0.a(h0Var.e().b())).setPath(b0.a(h0Var.e().a())).build()));
                q0 q0VarB = h0Var.b();
                if (q0VarB == null) {
                    try {
                        Result.a aVar2 = Result.Companion;
                        obj = Result.constructor-impl(rule.setRawData(this.i.a(h0Var.e())));
                    } catch (Throwable th) {
                        Result.a aVar3 = Result.Companion;
                        obj = Result.constructor-impl(kotlin.c.a(th));
                    }
                    Throwable th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        q0VarB = new q0(this.f, th2 instanceof FileNotFoundException ? q0.a.f : th2 instanceof SecurityException ? q0.a.h : q0.a.e, s0.a(th2));
                    }
                }
                if (q0VarB != null) {
                    rule.setError(Error.newBuilder().setName(q0VarB.a()).setError(Error.Data.newBuilder().setCode(Z.a(q0VarB.c()).getNumber()).setDescription(q0VarB.b()).build()).build());
                }
                arrayList.add(rule.build());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                name.addRecords((Reader.Record) it.next());
            }
            Iterator<T> it2 = this.f42h.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long jF = ((h0) next).f();
                    do {
                        Object next2 = it2.next();
                        long jF2 = ((h0) next2).f();
                        if (jF < jF2) {
                            next = next2;
                            jF = jF2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            h0 h0Var2 = (h0) next;
            if (h0Var2 != null && (timestampA = b0.a(h0Var2.f())) != null) {
                name.setTimestamp(timestampA);
            }
            return Event.newBuilder().setReader(name.build()).setExtrasPrivate(this.f41g).build().toByteArray();
        } catch (Throwable th3) {
            Result.a aVar4 = Result.Companion;
            Result.constructor-impl(kotlin.c.a(th3));
            return null;
        }
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public g0 a() {
        return this;
    }

    public /* synthetic */ g0(String str, String str2, Struct struct, List list, a aVar, p0 p0Var, int i, wh.i iVar) {
        this(str, str2, struct, list, aVar, (i & 32) != 0 ? p0.g.a() : p0Var);
    }
}
