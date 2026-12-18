package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.PrivateCommand;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.SpliceInsertCommand;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.SpliceNullCommand;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand;
import com.facebook.ads.androidx.media3.extractor.metadata.scte35.TimeSignalCommand;
import com.facebook.ads.redexgen.X.l4;
import com.facebook.ads.redexgen.X.nY;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8I, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C8I extends l4 {
    public static String[] A03 = {"LinnqKc1r0Ls5OIb", "1aWHF9GftncklZYsR1NJvylUpCZwYQhA", "WIGwItTSIaUh0S", "86hqVYxCYoyBTLzVv0XRyx6tGel5Hfof", "L8UaESXrw6FNBEuX", "ZSKLe1wjy7TzDmQANFt3bVwH52LTNoGA", "sWuUgP3CrL0lX60YF5iqvlGlBvq7Icsz", "4dV7lZySL5Inrb"};
    public C4R A00;
    public final C4J A02 = new C4J();
    public final C4I A01 = new C4I();

    public final Metadata A0R(C02178z c02178z, ByteBuffer byteBuffer) {
        if (this.A00 == null || c02178z.A00 != this.A00.A04()) {
            this.A00 = new C4R(((nY) c02178z).A01);
            this.A00.A05(((nY) c02178z).A01 - c02178z.A00);
        }
        byte[] bArrArray = byteBuffer.array();
        int size = byteBuffer.limit();
        this.A02.A0j(bArrArray, size);
        this.A01.A0E(bArrArray, size);
        this.A01.A09(39);
        long jA04 = (((long) this.A01.A04(1)) << 32) | ((long) this.A01.A04(32));
        this.A01.A09(20);
        int iA04 = this.A01.A04(12);
        int spliceCommandType = this.A01.A04(8);
        Metadata.Entry spliceNullCommand = null;
        this.A02.A0g(14);
        switch (spliceCommandType) {
            case 0:
                spliceNullCommand = new SpliceNullCommand();
                break;
            case 4:
                spliceNullCommand = SpliceScheduleCommand.A00(this.A02);
                break;
            case 5:
                C4J c4j = this.A02;
                String[] strArr = A03;
                if (strArr[0].length() != strArr[4].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A03;
                strArr2[0] = "3zG9Y3L3pcSl9hsO";
                strArr2[4] = "rzd7tnlstbcgZZIh";
                spliceNullCommand = SpliceInsertCommand.A00(c4j, jA04, this.A00);
                break;
            case 6:
                spliceNullCommand = TimeSignalCommand.A01(this.A02, jA04, this.A00);
                break;
            case 255:
                spliceNullCommand = PrivateCommand.A00(this.A02, iA04, jA04);
                break;
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
