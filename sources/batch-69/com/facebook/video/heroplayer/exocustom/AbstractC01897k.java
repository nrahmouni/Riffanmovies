package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.kM;
import com.facebook.ads.redexgen.X.kN;
import com.facebook.ads.redexgen.X.nW;
import com.facebook.ads.redexgen.X.nY;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC01897k extends nW<C01887j, AbstractC01877i, kM> implements kN {
    public static byte[] A01;
    public static String[] A02 = {"gN8", "v0q6HziqC5r28rLi1ZsQmD2OK0fgspik", "XftI4eRfVNg33Op0jQPz8O6PbCkMHbWE", "SdzNGuU6dc81VqISrLBD", "AmzsDcSyCxTNGO", "BjhKb3Az99p878kvj1gxEmyEzdFIjRD", "VkdZ1nUYKY17rCLbk1Npuh3A0WHSXOLE", "WDjquUi0atGhsKhHWhKEDeyGOzHRt12i"};
    public final String A00;

    public static String A0L(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 100);
            if (A02[0].length() != 3) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[2] = "7OO3CpMfw2stGNBOXFHDwltwdlKTQaUN";
            strArr[7] = "XdJDd6VP529P2X7c3MAKusUlyNrjc2WF";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0M() {
        if (A02[0].length() != 3) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[5] = "V56IsTeJwH5mFHCmn3IS5snx7jCRlGG";
        strArr[4] = "owU73l6HwKvTqc";
        A01 = new byte[]{28, 53, 44, 63, 55, 44, 42, 59, 44, 43, -25, 43, 44, 42, 54, 43, 44, -25, 44, 57, 57, 54, 57};
    }

    public abstract J7 A0g(byte[] bArr, int i, boolean z) throws kM;

    static {
        A0M();
    }

    public AbstractC01897k(String str) {
        super(new C01887j[2], new AbstractC01877i[2]);
        this.A00 = str;
        A0d(1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.0w] */
    /* JADX INFO: renamed from: A0H, reason: from bridge method before code generation */
    public final C00210w A0c() {
        return new AbstractC01877i(this) { // from class: com.facebook.ads.redexgen.X.0w
            public final AbstractC01897k A00;

            {
                this.A00 = this;
            }

            @Override // com.facebook.video.heroplayer.exocustom.AbstractC01877i
            public final void A0B() {
                this.A00.A0h(this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0I, reason: from bridge method before code generation */
    public final kM A0Y(C01887j c01887j, AbstractC01877i abstractC01877i, boolean z) {
        try {
            ByteBuffer inputData = (ByteBuffer) C3M.A01(((nY) c01887j).A02);
            abstractC01877i.A0C(((nY) c01887j).A01, A0g(inputData.array(), inputData.limit(), z), c01887j.A00);
            abstractC01877i.A01(Integer.MIN_VALUE);
            return null;
        } catch (kM e) {
            return e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0J, reason: from bridge method before code generation */
    public final kM A0Z(Throwable th) {
        return new kM(A0L(0, 23, 99), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0K, reason: from bridge method before code generation */
    public final C01887j A0a() {
        return new C01887j();
    }

    public final void A0h(AbstractC01877i abstractC01877i) {
        super.A0f(abstractC01877i);
    }

    public final void AIx(long j) {
    }
}
