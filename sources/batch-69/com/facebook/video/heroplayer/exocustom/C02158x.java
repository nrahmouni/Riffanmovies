package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.androidx.media3.extractor.metadata.icy.IcyInfo;
import com.facebook.ads.redexgen.X.iY;
import com.facebook.ads.redexgen.X.ia;
import com.facebook.ads.redexgen.X.l4;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C02158x extends l4 {
    public static byte[] A02;
    public static String[] A03 = {"Lh0eiN4oYILfPl4jy3dJZhwMArdhxg", "ZZdJzt9nksvE8tVcjKh5yb5LHp4DKBwy", "Dbw1S4FpTZ", "Q8KOrM0jMS", "", "1W", "E5bBazuIHkpw9TIkFnjV805WNgqTNchu", "VvZ"};
    public static final Pattern A04;
    public final CharsetDecoder A01 = ia.A06.newDecoder();
    public final CharsetDecoder A00 = ia.A01.newDecoder();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {72, 78, 75, 95, 73, 93, 71, 72, 78, 74, 95, 73, 71, 91, 11, 12, 10, 29, 25, 21, 12, 17, 12, 20, 29, 17, 22, 16, 7, 3, 15, 23, 16, 14};
        String[] strArr = A03;
        if (strArr[3].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        A03[7] = "K4Z";
        A02 = bArr;
    }

    static {
        A02();
        A04 = Pattern.compile(A00(0, 14, 85), 32);
    }

    private String A01(ByteBuffer byteBuffer) {
        try {
            String string = this.A01.decode(byteBuffer).toString();
            this.A01.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.A01.reset();
            byteBuffer.rewind();
            try {
                return this.A00.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.A00.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.A01.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x005f */
    public final Metadata A0R(C02178z c02178z, ByteBuffer byteBuffer) {
        byte b;
        String strA01 = A01(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (strA01 == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        String str = null;
        String name = null;
        Pattern pattern = A04;
        String icyString = A03[7];
        if (icyString.length() != 3) {
            throw new RuntimeException();
        }
        A03[4] = "";
        Matcher matcher = pattern.matcher(strA01);
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String key = iY.A01(strGroup);
                switch (key.hashCode()) {
                    case -315603473:
                        if (key.equals(A00(25, 9, 87))) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                        break;
                    case 1646559960:
                        if (key.equals(A00(14, 11, 77))) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        str = strGroup2;
                        break;
                    case 1:
                        name = strGroup2;
                        break;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, name));
    }
}
