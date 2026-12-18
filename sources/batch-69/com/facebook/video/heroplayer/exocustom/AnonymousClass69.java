package com.facebook.video.heroplayer.exocustom;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.69, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass69 implements Comparable<AnonymousClass69> {
    public int A00;
    public long A01;
    public Object A02;
    public final AnonymousClass71 A03;

    public AnonymousClass69(AnonymousClass71 anonymousClass71) {
        this.A03 = anonymousClass71;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final int compareTo(AnonymousClass69 anonymousClass69) {
        if ((this.A02 == null) != (anonymousClass69.A02 == null)) {
            return this.A02 != null ? -1 : 1;
        }
        if (this.A02 == null) {
            return 0;
        }
        int i = this.A00 - anonymousClass69.A00;
        if (i != 0) {
            return i;
        }
        int comparePeriodIndex = AbstractC01014a.A08(this.A01, anonymousClass69.A01);
        return comparePeriodIndex;
    }

    public final void A01(int i, long j, Object obj) {
        this.A00 = i;
        this.A01 = j;
        this.A02 = obj;
    }
}
