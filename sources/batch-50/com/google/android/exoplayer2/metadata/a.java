package com.google.android.exoplayer2.metadata;

import a4.b;
import a4.c;
import a4.d;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e5.h0;
import j3.e;
import j3.e0;
import j3.p0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MetadataRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends e implements Handler.Callback {
    public final b l;
    public final d m;

    @Nullable
    public final Handler n;
    public final c o;
    public final Metadata[] p;
    public final long[] q;
    public int r;
    public int s;

    @Nullable
    public a4.a t;
    public boolean u;
    public long v;

    public a(d dVar, @Nullable Looper looper) {
        this(dVar, looper, b.a);
    }

    public boolean isReady() {
        return true;
    }

    public final void x(Metadata metadata, List<Metadata.Entry> list) {
        for (int i = 0; i < metadata.d(); i++) {
            Format wrappedMetadataFormat = metadata.c(i).getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !this.l.a(wrappedMetadataFormat)) {
                list.add(metadata.c(i));
            } else {
                a4.a aVarB = this.l.b(wrappedMetadataFormat);
                byte[] bArr = (byte[]) e5.a.e(metadata.c(i).getWrappedMetadataBytes());
                this.o.clear();
                this.o.b(bArr.length);
                ((ByteBuffer) h0.i(((m3.e) this.o).b)).put(bArr);
                this.o.c();
                Metadata metadataA = aVarB.a(this.o);
                if (metadataA != null) {
                    x(metadataA, list);
                }
            }
        }
    }

    public a(d dVar, @Nullable Looper looper, b bVar) {
        super(4);
        this.m = (d) e5.a.e(dVar);
        this.n = looper == null ? null : h0.w(looper, this);
        this.l = (b) e5.a.e(bVar);
        this.o = new c();
        this.p = new Metadata[5];
        this.q = new long[5];
    }

    public final void A(Metadata metadata) {
        this.m.o(metadata);
    }

    public int a(Format format) {
        if (this.l.a(format)) {
            return p0.create(e.w(null, format.l) ? 4 : 2);
        }
        return p0.create(0);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        A((Metadata) message.obj);
        return true;
    }

    public boolean isEnded() {
        return this.u;
    }

    public void render(long j, long j2) {
        if (!this.u && this.s < 5) {
            this.o.clear();
            e0 e0VarI = i();
            int iU = u(e0VarI, this.o, false);
            if (iU == -4) {
                if (this.o.isEndOfStream()) {
                    this.u = true;
                } else if (!this.o.isDecodeOnly()) {
                    c cVar = this.o;
                    cVar.g = this.v;
                    cVar.c();
                    Metadata metadataA = ((a4.a) h0.i(this.t)).a(this.o);
                    if (metadataA != null) {
                        ArrayList arrayList = new ArrayList(metadataA.d());
                        x(metadataA, arrayList);
                        if (!arrayList.isEmpty()) {
                            Metadata metadata = new Metadata(arrayList);
                            int i = this.r;
                            int i2 = this.s;
                            int i3 = (i + i2) % 5;
                            this.p[i3] = metadata;
                            this.q[i3] = ((m3.e) this.o).d;
                            this.s = i2 + 1;
                        }
                    }
                }
            } else if (iU == -5) {
                this.v = ((Format) e5.a.e(e0VarI.c)).m;
            }
        }
        if (this.s > 0) {
            long[] jArr = this.q;
            int i4 = this.r;
            if (jArr[i4] <= j) {
                z((Metadata) h0.i(this.p[i4]));
                Metadata[] metadataArr = this.p;
                int i5 = this.r;
                metadataArr[i5] = null;
                this.r = (i5 + 1) % 5;
                this.s--;
            }
        }
    }

    public void t(Format[] formatArr, long j) {
        this.t = this.l.b(formatArr[0]);
    }

    public final void y() {
        Arrays.fill(this.p, (Object) null);
        this.r = 0;
        this.s = 0;
    }

    public final void z(Metadata metadata) {
        Handler handler = this.n;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            A(metadata);
        }
    }

    public void n() {
        y();
        this.t = null;
    }

    public void p(long j, boolean z) {
        y();
        this.u = false;
    }
}
