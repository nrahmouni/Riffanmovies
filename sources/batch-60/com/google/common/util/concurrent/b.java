package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import k5.l;
import o5.i;

/* JADX INFO: compiled from: ForwardingListenableFuture.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b<V> extends o5.c<V> implements i<V> {

    /* JADX INFO: compiled from: ForwardingListenableFuture.java */
    public static abstract class a<V> extends b<V> {
        public final i<V> a;

        @Override // com.google.common.collect.r1
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final i<V> e() {
            return this.a;
        }

        public a(i<V> iVar) {
            this.a = (i) l.m(iVar);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract i<? extends V> delegate();

    public void addListener(Runnable runnable, Executor executor) {
        delegate().addListener(runnable, executor);
    }
}
