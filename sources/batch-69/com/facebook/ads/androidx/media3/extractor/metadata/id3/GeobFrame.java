package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.video.heroplayer.exocustom.AbstractC01014a;
import com.facebook.video.heroplayer.exocustom.C0424Hb;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class GeobFrame extends Id3Frame {
    public static byte[] A04;
    public static String[] A05 = {"ORThrcUDJ8oSWKnVQcP1uIGpcR", "uxmFmJC1LwPq1ifvsUVY6A58XUxn", "tgzXw0", "3YcwGpAqsC36LlJyS", "bWi6NBg7EuEHzXqjFfskJtL267SBWFe", "P49DRZyRWhn5lVJGsfOn1rO7sNGr7nlu", "aaseJjWnl2zrNSL329JSGdGKj2FyDGUc", "EYKDzopnaqy6"};
    public static final Parcelable.Creator<GeobFrame> CREATOR;
    public final String A00;
    public final String A01;
    public final String A02;
    public final byte[] A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A05[4].length() == 15) {
                throw new RuntimeException();
            }
            A05[1] = "xm9FRjRm82kK4gS3u270gaYNqume";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 80);
            i4++;
        }
    }

    public static void A01() {
        A04 = new byte[]{92, 80, 20, 21, 3, 19, 2, 25, 0, 4, 25, 31, 30, 77, 117, 121, 63, 48, 53, 60, 55, 56, 52, 60, 100, 78, 84, 25, 29, 25, 17, 32, 13, 4, 17, 73, 60, 62, 52, 57};
    }

    static {
        A01();
        CREATOR = new C0424Hb();
    }

    public GeobFrame(Parcel parcel) {
        super(A00(36, 4, 43));
        this.A02 = (String) AbstractC01014a.A0f(parcel.readString());
        this.A01 = (String) AbstractC01014a.A0f(parcel.readString());
        this.A00 = (String) AbstractC01014a.A0f(parcel.readString());
        this.A03 = (byte[]) AbstractC01014a.A0f(parcel.createByteArray());
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super(A00(36, 4, 43));
        this.A02 = str;
        this.A01 = str2;
        this.A00 = str3;
        this.A03 = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        if (AbstractC01014a.A1E(this.A02, geobFrame.A02) && AbstractC01014a.A1E(this.A01, geobFrame.A01)) {
            String str = this.A00;
            String str2 = geobFrame.A00;
            if (A05[4].length() == 15) {
                throw new RuntimeException();
            }
            A05[1] = "HEIn71RMT8F4EhFByQAG1BwlOeNZ";
            if (AbstractC01014a.A1E(str, str2) && Arrays.equals(this.A03, geobFrame.A03)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052 */
    /* JADX WARN: Code duplicated, block: B:19:0x0066 */
    /* JADX WARN: Code duplicated, block: B:22:0x007c */
    public final int hashCode() {
        int result;
        String str;
        int length;
        int result2;
        int i = 17 * 31;
        int iHashCode = 0;
        if (this.A02 != null) {
            String str2 = this.A02;
            if (A05[1].length() != 28) {
                throw new RuntimeException();
            }
            A05[7] = "jAIu8v1143XL";
            result = str2.hashCode();
        } else {
            result = 0;
        }
        int result3 = (i + result) * 31;
        int result4 = this.A01 != null ? this.A01.hashCode() : 0;
        int i2 = (result3 + result4) * 31;
        if (A05[3].length() != 7) {
            A05[3] = "5ETNk8FDhPWD3cLm";
            if (this.A00 != null) {
                str = this.A00;
                String[] strArr = A05;
                String str3 = strArr[2];
                String str4 = strArr[0];
                length = str3.length();
                result2 = str4.length();
                if (length != result2) {
                    A05[3] = "kmHBQ6UCcTgjP77v2ijZb3Aa";
                    iHashCode = str.hashCode();
                } else {
                    A05[7] = "wEfpGayZOaM";
                    iHashCode = str.hashCode();
                }
            }
        } else if (this.A00 != null) {
            str = this.A00;
            String[] strArr2 = A05;
            String str5 = strArr2[2];
            String str6 = strArr2[0];
            length = str5.length();
            result2 = str6.length();
            if (length != result2) {
                A05[3] = "kmHBQ6UCcTgjP77v2ijZb3Aa";
                iHashCode = str.hashCode();
            } else {
                A05[7] = "wEfpGayZOaM";
                iHashCode = str.hashCode();
            }
        }
        int result5 = (i2 + iHashCode) * 31;
        return result5 + Arrays.hashCode(this.A03);
    }

    public final String toString() {
        return ((Id3Frame) this).A00 + A00(25, 11, 36) + this.A02 + A00(14, 11, 9) + this.A01 + A00(0, 14, 32) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeByteArray(this.A03);
    }
}
