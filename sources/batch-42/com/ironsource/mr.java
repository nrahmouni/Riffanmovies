package com.ironsource;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class mr extends ScheduledThreadPoolExecutor {
    private final vh.l<Throwable, ih.s> a;
    private final vh.l<String, ih.s> b;

    public static final class a extends Lambda implements vh.l<Throwable, ih.s> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void a(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return ih.s.a;
        }
    }

    public static final class b extends Lambda implements vh.l<String, ih.s> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final void a(String str) {
            wh.p.g(str, "it");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return ih.s.a;
        }
    }

    public mr() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public mr(int i, vh.l<? super Throwable, ih.s> lVar, vh.l<? super String, ih.s> lVar2) {
        super(i, new mk());
        wh.p.g(lVar, "report");
        wh.p.g(lVar2, "log");
        this.a = lVar;
        this.b = lVar2;
    }

    public /* synthetic */ mr(int i, vh.l lVar, vh.l lVar2, int i2, wh.i iVar) {
        this((i2 & 1) != 0 ? nr.a : i, (i2 & 2) != 0 ? a.a : lVar, (i2 & 4) != 0 ? b.a : lVar2);
    }

    private final String a(String str) {
        return mr.class.getName() + " RuntimeException caught: " + str;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        vh.l<Throwable, ih.s> lVar;
        Throwable e;
        super.afterExecute(runnable, th);
        if (th != null) {
            this.b.invoke(a(th.toString()));
            this.a.invoke(th);
            return;
        }
        if ((runnable instanceof Future) && ((Future) runnable).isDone()) {
            try {
                ((Future) runnable).get();
            } catch (InterruptedException e2) {
                n9.d().a(e2);
                this.b.invoke(a(e2.toString()));
                Thread.currentThread().interrupt();
            } catch (CancellationException e3) {
                e = e3;
                n9.d().a(e);
                this.b.invoke(a(e.toString()));
                lVar = this.a;
                lVar.invoke(e);
            } catch (ExecutionException e4) {
                n9.d().a(e4);
                this.b.invoke(a(e4.toString()));
                lVar = this.a;
                e = e4.getCause();
                lVar.invoke(e);
            }
        }
    }
}
