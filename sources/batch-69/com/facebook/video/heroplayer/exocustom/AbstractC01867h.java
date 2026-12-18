package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.kI;
import com.facebook.ads.redexgen.X.kL;
import com.facebook.ads.redexgen.X.kM;
import com.facebook.ads.redexgen.X.kN;
import com.facebook.ads.redexgen.X.nY;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC01867h implements kN {
    public static String[] A06 = {"A1ZwXb6JdBVxSPYV1ZzpyUVQy2gRfJA9", "vkvPFBYHwcZnb4NzphHjmgFJFbjiYwSo", "W7sj7Up3ABI8RZFTAAZOEHe7srfTkl57", "fls3PiASqtk6GqNgTZFqwBZFoYeyHn2V", "1yDmXHBn42mad7W8CPx8A7RWKYn1BqT7", "CjPJSc8sfbO2R56Y3Yx9Z137FYjSqvlb", "2KSypf5DjPiLYF3nQ7brfSsHONTUzR5A", "k5ePLg8NJJ"};
    public long A00;
    public long A01;
    public C00180t A02;
    public final ArrayDeque<C00180t> A03 = new ArrayDeque<>();
    public final ArrayDeque<AbstractC01877i> A04;
    public final PriorityQueue<C00180t> A05;

    public abstract kI A0Z();

    public abstract void A0b(C01887j c01887j);

    public abstract boolean A0d();

    public AbstractC01867h() {
        for (int i = 0; i < 10; i++) {
            this.A03.add(new C00180t(null));
        }
        this.A04 = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque<AbstractC01877i> arrayDeque = this.A04;
            final kL kLVar = new kL(this);
            arrayDeque.add(new AbstractC01877i(kLVar) { // from class: com.facebook.ads.redexgen.X.0s
                public C5S<C00170s> A00;

                /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.5S != com.facebook.ads.androidx.media3.decoder.DecoderOutputBuffer$Owner<com.facebook.ads.androidx.media3.extractor.text.cea.CeaDecoder$CeaOutputBuffer> */
                {
                    this.A00 = kLVar;
                }

                @Override // com.facebook.video.heroplayer.exocustom.AbstractC01877i
                public final void A0B() {
                    this.A00.AGz(this);
                }
            });
        }
        this.A05 = new PriorityQueue<>();
    }

    private void A0U(C00180t c00180t) {
        c00180t.A0A();
        this.A03.add(c00180t);
    }

    public final long A0V() {
        return this.A00;
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5O
    /* JADX INFO: renamed from: A0W, reason: from bridge method before code generation */
    public C01887j A5j() throws kM {
        C3M.A08(this.A02 == null);
        if (this.A03.isEmpty()) {
            return null;
        }
        this.A02 = this.A03.pollFirst();
        return this.A02;
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5O
    /* JADX INFO: renamed from: A0X */
    public AbstractC01877i A5l() throws kM {
        if (this.A04.isEmpty()) {
            return null;
        }
        while (true) {
            boolean zIsEmpty = this.A05.isEmpty();
            if (A06[5].charAt(7) != 's') {
                throw new RuntimeException();
            }
            A06[6] = "DOprmnWJZ9SCRw8WSrP7EOY5DTOSvJmV";
            if (!zIsEmpty) {
                C00180t c00180tPeek = this.A05.peek();
                if (A06[7].length() != 10) {
                    throw new RuntimeException();
                }
                A06[2] = "urX0HrInINzEpwrp6LaPdmgGjQDQJQna";
                if (((nY) ((C00180t) AbstractC01014a.A0f(c00180tPeek))).A01 <= this.A00) {
                    C00180t c00180t = (C00180t) AbstractC01014a.A0f(this.A05.poll());
                    if (c00180t.A05()) {
                        AbstractC01877i abstractC01877i = (AbstractC01877i) AbstractC01014a.A0f(this.A04.pollFirst());
                        abstractC01877i.A00(4);
                        A0U(c00180t);
                        String[] strArr = A06;
                        if (strArr[4].charAt(25) != strArr[3].charAt(25)) {
                            return abstractC01877i;
                        }
                        String[] strArr2 = A06;
                        strArr2[4] = "oxl05cpa7UEpdlHPP7s3uyaLsYMYJfaH";
                        strArr2[3] = "7KvbtL7fQFgbKwZtHueu0Zl9fYEN12Vy";
                        return abstractC01877i;
                    }
                    A0b(c00180t);
                    if (A0d()) {
                        kI kIVarA0Z = A0Z();
                        AbstractC01877i abstractC01877i2 = (AbstractC01877i) AbstractC01014a.A0f(this.A04.pollFirst());
                        long j = ((nY) c00180t).A01;
                        String[] strArr3 = A06;
                        if (strArr3[4].charAt(25) != strArr3[3].charAt(25)) {
                            throw new RuntimeException();
                        }
                        A06[5] = "oIgvRTusAdocLQHm4RFtRlwv19XF7U3W";
                        abstractC01877i2.A0C(j, kIVarA0Z, Long.MAX_VALUE);
                        A0U(c00180t);
                        return abstractC01877i2;
                    }
                    A0U(c00180t);
                }
            }
            return null;
        }
    }

    public final AbstractC01877i A0Y() {
        return this.A04.pollFirst();
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5O
    /* JADX INFO: renamed from: A0a, reason: from bridge method before code generation */
    public void AGZ(C01887j c01887j) throws kM {
        C3M.A07(c01887j == this.A02);
        C00180t c00180t = (C00180t) c01887j;
        if (c00180t.A04()) {
            A0U(c00180t);
        } else {
            long j = this.A01;
            this.A01 = 1 + j;
            c00180t.A00 = j;
            this.A05.add(c00180t);
        }
        if (A06[7].length() != 10) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[0] = "rj1eyhsOe6SuoM1rYy40tvsoNCkJE80J";
        strArr[1] = "ibYLffFAaVDMN4cD1vowu1tbJEM8Lkom";
        this.A02 = null;
    }

    public final void A0c(AbstractC01877i abstractC01877i) {
        abstractC01877i.A0A();
        this.A04.add(abstractC01877i);
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5O
    public void AGr() {
    }

    public void AIx(long j) {
        this.A00 = j;
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5O
    public void flush() {
        this.A01 = 0L;
        this.A00 = 0L;
        while (!this.A05.isEmpty()) {
            A0U((C00180t) AbstractC01014a.A0f(this.A05.poll()));
        }
        if (this.A02 != null) {
            A0U(this.A02);
            this.A02 = null;
        }
    }
}
