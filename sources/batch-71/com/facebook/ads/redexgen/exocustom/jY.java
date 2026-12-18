package com.facebook.ads.redexgen.exocustom;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.ads.redexgen.X.4I;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.4R;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.KW;
import com.facebook.ads.redexgen.X.Ka;
import com.facebook.ads.redexgen.X.Kb;
import com.facebook.ads.redexgen.X.Ke;
import com.facebook.ads.redexgen.X.Kf;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class jY implements KW {
    public static String[] A05 = {"ueDbV1wfakHSWIQF7BEzGoLlZXsjLXAz", "DUk", "o0l", "JXBQRCbHgV51hCMTPiBs95yrGLtJ9vRB", "UUCtZFjpq77XJSMaCIYouODFHgisrwF4", "OUp13aafPcRzH6W84Z44X0AbLYnCU3jN", "RRsP4MaHzu2rfmisltpPpgYoVzHnYDNm", "WbSPhlBTq3Mh8neaDCFEdYJRI0JZWypJ"};
    public final int A00;
    public final /* synthetic */ jX A04;
    public final 4I A03 = new 4I(new byte[5]);
    public final SparseArray<Kf> A01 = new SparseArray<>();
    public final SparseIntArray A02 = new SparseIntArray();

    /* JADX WARN: Code duplicated, block: B:45:0x0176 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=14; index=14
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final void A52(4J r13) {
        4R r6;
        if (r13.A0I() != 2) {
            return;
        }
        if (this.A04.A09 == 1 || this.A04.A09 == 2 || this.A04.A02 == 1) {
            r6 = (4R) this.A04.A0I.get(0);
        } else {
            r6 = new 4R(((4R) this.A04.A0I.get(0)).A02());
            this.A04.A0I.add(r6);
        }
        if ((r13.A0I() & 128) == 0) {
            return;
        }
        r13.A0g(1);
        int iA0M = r13.A0M();
        int i = 3;
        r13.A0g(3);
        r13.A0h(this.A03, 2);
        this.A03.A09(3);
        int i2 = 13;
        this.A04.A01 = this.A03.A04(13);
        r13.A0h(this.A03, 2);
        int i3 = 4;
        this.A03.A09(4);
        r13.A0g(this.A03.A04(12));
        int i4 = 21;
        if (this.A04.A09 == 2 && this.A04.A05 == null) {
            this.A04.A05 = this.A04.A0H.A5N(21, new Kb(21, null, null, 4a.A07));
            if (this.A04.A05 != null) {
                this.A04.A05.AA2(r6, this.A04.A03, new Ke(iA0M, 21, 8192));
            }
        }
        this.A01.clear();
        this.A02.clear();
        int iA07 = r13.A07();
        while (iA07 > 0) {
            r13.A0h(this.A03, 5);
            int iA04 = this.A03.A04(8);
            this.A03.A09(i);
            int iA05 = this.A03.A04(i2);
            this.A03.A09(i3);
            int iA06 = this.A03.A04(12);
            Kb kbA00 = A00(r13, iA06);
            if (iA04 == 6 || iA04 == 5) {
                iA04 = kbA00.A00;
            }
            iA07 -= iA06 + 5;
            int i5 = this.A04.A09 == 2 ? iA04 : iA05;
            if (!this.A04.A0C.get(i5)) {
                Kf kfA5N = (this.A04.A09 == 2 && iA04 == i4) ? this.A04.A05 : this.A04.A0H.A5N(iA04, kbA00);
                if (this.A04.A09 == 2) {
                    SparseIntArray sparseIntArray = this.A02;
                    String[] strArr = A05;
                    if (strArr[0].charAt(21) == strArr[3].charAt(21)) {
                        throw new RuntimeException();
                    }
                    A05[7] = "JJxGvbQzsWrYD5XHKTSp80Ux1McJryio";
                    if (iA05 < sparseIntArray.get(i5, 8192)) {
                        this.A02.put(i5, iA05);
                        this.A01.put(i5, kfA5N);
                    }
                } else {
                    this.A02.put(i5, iA05);
                    this.A01.put(i5, kfA5N);
                }
            }
            i4 = 21;
            i = 3;
            i3 = 4;
            i2 = 13;
        }
        int size = this.A02.size();
        for (int i6 = 0; i6 < size; i6++) {
            int iKeyAt = this.A02.keyAt(i6);
            int iValueAt = this.A02.valueAt(i6);
            this.A04.A0C.put(iKeyAt, true);
            this.A04.A0D.put(iValueAt, true);
            Kf kfValueAt = this.A01.valueAt(i6);
            if (kfValueAt != null) {
                if (kfValueAt != this.A04.A05) {
                    kfValueAt.AA2(r6, this.A04.A03, new Ke(iA0M, iKeyAt, 8192));
                }
                this.A04.A0B.put(iValueAt, kfValueAt);
            }
        }
        if (this.A04.A09 != 2) {
            this.A04.A0B.remove(this.A00);
            this.A04.A02 = this.A04.A09 != 1 ? this.A04.A02 - 1 : 0;
            if (this.A04.A02 == 0) {
                this.A04.A03.A6G();
                this.A04.A08 = true;
                return;
            }
            return;
        }
        if (this.A04.A08) {
            return;
        }
        GY gy = this.A04.A03;
        String[] strArr2 = A05;
        if (strArr2[1].length() != strArr2[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr3 = A05;
        strArr3[0] = "hBvWu7G0FYrLQDeafFD7KKlceKy2jgRX";
        strArr3[3] = "VoSHbxg0JUdlXnrGoiizfFeUaWFRK7d9";
        gy.A6G();
        this.A04.A02 = 0;
        this.A04.A08 = true;
    }

    public jY(jX jXVar, int i) {
        this.A04 = jXVar;
        this.A00 = i;
    }

    private Kb A00(4J r13, int i) {
        int descriptorTag = r13.A09();
        int descriptorLength = descriptorTag + i;
        int i2 = -1;
        String strTrim = null;
        ArrayList arrayList = null;
        while (r13.A09() < descriptorLength) {
            int positionOfNextDescriptor = r13.A0I();
            int iA09 = r13.A09() + r13.A0I();
            if (iA09 > descriptorLength) {
                break;
            }
            if (positionOfNextDescriptor == 5) {
                long jA0Q = r13.A0Q();
                if (jA0Q == 1094921523) {
                    i2 = 129;
                } else if (jA0Q == 1161904947) {
                    i2 = 135;
                } else if (jA0Q == 1094921524) {
                    i2 = 172;
                } else if (jA0Q == 1212503619) {
                    i2 = 36;
                }
            } else if (positionOfNextDescriptor == 106) {
                i2 = 129;
            } else if (positionOfNextDescriptor == 122) {
                i2 = 135;
            } else {
                String[] strArr = A05;
                String str = strArr[1];
                String str2 = strArr[2];
                int descriptorsStartPosition = str.length();
                if (descriptorsStartPosition != str2.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A05;
                strArr2[0] = "GzIOqzBb8TAh93bRV2CN08O62ZCaAqRX";
                strArr2[3] = "fp9XAk3ifz38aVsym619EhTf04al4HEa";
                if (positionOfNextDescriptor == 127) {
                    int descriptorsStartPosition2 = r13.A0I();
                    if (descriptorsStartPosition2 == 21) {
                        i2 = 172;
                    }
                } else if (positionOfNextDescriptor == 123) {
                    i2 = 138;
                } else {
                    String[] strArr3 = A05;
                    String str3 = strArr3[1];
                    String str4 = strArr3[2];
                    int descriptorsStartPosition3 = str3.length();
                    if (descriptorsStartPosition3 != str4.length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr4 = A05;
                    strArr4[5] = "wqYpRyaK4cDMDpt9hZQKwXCqV01Ydwf6";
                    strArr4[4] = "1qKbohas3rI7JmruTyrxsTuTEMq9fdbm";
                    if (positionOfNextDescriptor == 10) {
                        String strA0W = r13.A0W(3);
                        String[] strArr5 = A05;
                        String str5 = strArr5[1];
                        String str6 = strArr5[2];
                        int descriptorsStartPosition4 = str5.length();
                        if (descriptorsStartPosition4 != str6.length()) {
                            strTrim = strA0W.trim();
                        } else {
                            A05[6] = "aW10g0SpfKclE3j5mqsPv8AasgcB3Ji3";
                            strTrim = strA0W.trim();
                        }
                    } else if (positionOfNextDescriptor == 89) {
                        i2 = 89;
                        arrayList = new ArrayList();
                        while (r13.A09() < iA09) {
                            String strTrim2 = r13.A0W(3).trim();
                            int iA0I = r13.A0I();
                            byte[] bArr = new byte[4];
                            r13.A0k(bArr, 0, 4);
                            arrayList.add(new Ka(strTrim2, iA0I, bArr));
                        }
                    } else if (positionOfNextDescriptor == 111) {
                        i2 = 257;
                    }
                }
            }
            r13.A0g(iA09 - r13.A09());
        }
        r13.A0f(descriptorLength);
        return new Kb(i2, strTrim, arrayList, Arrays.copyOfRange(r13.A0l(), descriptorTag, descriptorLength));
    }

    public final void AA2(4R r1, GY gy, Ke ke) {
    }
}
