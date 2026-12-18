package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.J5;
import com.facebook.ads.redexgen.X.kM;
import com.facebook.ads.redexgen.X.kN;
import com.facebook.ads.redexgen.X.m7;
import com.facebook.ads.redexgen.X.nY;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.95, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass95 implements kN {
    public static String[] A05 = {"09FvAMDbH0ybjBvy7etGUlmvLnEax64M", "9UhXzLA65KAjnLS2nIkoWygikqgIUMi6", "7x5jjcV5dGluzAi4xLXm7mPjpISGuC5w", "OMb242EU3cjCZF5lkBhqnraDuTpVEe8I", "YkwDHYmprJhwUHAQbO7ClYxi5co4mZVB", "F0wri1MO2ggHk2Yd2fKtZmsEqFQ1SY6P", "VahsyjeijnOod8dsGLMZVGg77qfAqG3R", "hv5jyUmHRXfPhpozztfXRSgwdurH1xzL"};
    public int A00;
    public boolean A01;
    public final J5 A02 = new J5();
    public final C01887j A03 = new C01887j();
    public final Deque<AbstractC01877i> A04 = new ArrayDeque();

    public AnonymousClass95() {
        for (int i = 0; i < 2; i++) {
            this.A04.addFirst(new AbstractC01877i() { // from class: com.facebook.ads.redexgen.X.10
                @Override // com.facebook.video.heroplayer.exocustom.AbstractC01877i
                public final void A0B() {
                    this.A00.A04(this);
                }
            });
        }
        this.A00 = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.video.heroplayer.exocustom.C5O
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final C01887j A5j() throws kM {
        C3M.A08(!this.A01);
        if (this.A00 != 0) {
            return null;
        }
        this.A00 = 1;
        return this.A03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.video.heroplayer.exocustom.C5O
    /* JADX INFO: renamed from: A01, reason: from bridge method before code generation */
    public final AbstractC01877i A5l() throws kM {
        C3M.A08(!this.A01);
        if (this.A00 != 2 || this.A04.isEmpty()) {
            return null;
        }
        AbstractC01877i abstractC01877iRemoveFirst = this.A04.removeFirst();
        if (this.A03.A05()) {
            String[] strArr = A05;
            if (strArr[5].charAt(13) == strArr[0].charAt(13)) {
                throw new RuntimeException();
            }
            A05[4] = "JYyYZLdoMjCFjS6FBvPaG66m4kKjUjXi";
            abstractC01877iRemoveFirst.A00(4);
        } else {
            abstractC01877iRemoveFirst.A0C(((nY) this.A03).A01, new m7(((nY) this.A03).A01, this.A02.A02(((ByteBuffer) C3M.A01(((nY) this.A03).A02)).array())), 0L);
        }
        this.A03.A0A();
        this.A00 = 0;
        return abstractC01877iRemoveFirst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.video.heroplayer.exocustom.C5O
    /* JADX INFO: renamed from: A03, reason: from bridge method before code generation */
    public final void AGZ(C01887j c01887j) throws kM {
        C3M.A08(!this.A01);
        C3M.A08(this.A00 == 1);
        C3M.A07(this.A03 == c01887j);
        this.A00 = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(AbstractC01877i abstractC01877i) {
        C3M.A08(this.A04.size() < 2);
        C3M.A07(!this.A04.contains(abstractC01877i));
        abstractC01877i.A0A();
        this.A04.addFirst(abstractC01877i);
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5O
    public final void AGr() {
        this.A01 = true;
    }

    public final void AIx(long j) {
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5O
    public final void flush() {
        C3M.A08(!this.A01);
        this.A03.A0A();
        this.A00 = 0;
    }
}
