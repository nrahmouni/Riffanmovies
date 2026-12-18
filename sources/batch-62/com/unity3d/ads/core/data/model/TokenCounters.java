package com.unity3d.ads.core.data.model;

/* JADX INFO: compiled from: TokenCounters.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class TokenCounters {
    private int seq;
    private int starts;
    private int wins;

    public static /* synthetic */ TokenCounters copy$default(TokenCounters tokenCounters, int i2, int i4, int i5, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = tokenCounters.seq;
        }
        if ((i7 & 2) != 0) {
            i4 = tokenCounters.wins;
        }
        if ((i7 & 4) != 0) {
            i5 = tokenCounters.starts;
        }
        return tokenCounters.copy(i2, i4, i5);
    }

    public final int component1() {
        return this.seq;
    }

    public final int component2() {
        return this.wins;
    }

    public final int component3() {
        return this.starts;
    }

    public final TokenCounters copy(int i2, int i4, int i5) {
        return new TokenCounters(i2, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenCounters)) {
            return false;
        }
        TokenCounters tokenCounters = (TokenCounters) obj;
        return this.seq == tokenCounters.seq && this.wins == tokenCounters.wins && this.starts == tokenCounters.starts;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.seq) * 31) + Integer.hashCode(this.wins)) * 31) + Integer.hashCode(this.starts);
    }

    public String toString() {
        return "TokenCounters(seq=" + this.seq + ", wins=" + this.wins + ", starts=" + this.starts + ')';
    }

    public final int getSeq() {
        return this.seq;
    }

    public final int getStarts() {
        return this.starts;
    }

    public final int getWins() {
        return this.wins;
    }

    public final void setSeq(int i2) {
        this.seq = i2;
    }

    public final void setStarts(int i2) {
        this.starts = i2;
    }

    public final void setWins(int i2) {
        this.wins = i2;
    }

    public TokenCounters(int i2, int i4, int i5) {
        this.seq = i2;
        this.wins = i4;
        this.starts = i5;
    }
}
