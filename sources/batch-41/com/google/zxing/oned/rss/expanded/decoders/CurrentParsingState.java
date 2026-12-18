package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class CurrentParsingState {
    public int a = 0;
    public State b = State.NUMERIC;

    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    public int a() {
        return this.a;
    }

    public void b(int i) {
        this.a += i;
    }

    public boolean c() {
        return this.b == State.ALPHA;
    }

    public boolean d() {
        return this.b == State.ISO_IEC_646;
    }

    public void e() {
        this.b = State.ALPHA;
    }

    public void f() {
        this.b = State.ISO_IEC_646;
    }

    public void g() {
        this.b = State.NUMERIC;
    }

    public void h(int i) {
        this.a = i;
    }
}
