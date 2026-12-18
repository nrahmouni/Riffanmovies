package okio;

import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: Utf8.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i) {
        if (i >= 0 && i <= 31) {
            return true;
        }
        return 127 <= i && i <= 159;
    }

    public static final boolean isUtf8Continuation(byte b) {
        return (b & 192) == 128;
    }

    public static final long size(String str) {
        p.g(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static final long size(String str, int i) {
        p.g(str, "<this>");
        return size$default(str, i, 0, 2, null);
    }

    public static final int process2Utf8Bytes(byte[] bArr, int i, int i2, l<? super Integer, s> lVar) {
        p.g(bArr, "<this>");
        p.g(lVar, "yield");
        int i3 = i + 1;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            lVar.invoke(numValueOf);
            return 1;
        }
        byte b = bArr[i];
        byte b2 = bArr[i3];
        if (!((b2 & 192) == 128)) {
            lVar.invoke(numValueOf);
            return 1;
        }
        int i4 = (b2 ^ 3968) ^ (b << 6);
        if (i4 < 128) {
            lVar.invoke(numValueOf);
            return 2;
        }
        lVar.invoke(Integer.valueOf(i4));
        return 2;
    }

    public static final int process3Utf8Bytes(byte[] bArr, int i, int i2, l<? super Integer, s> lVar) {
        p.g(bArr, "<this>");
        p.g(lVar, "yield");
        int i3 = i + 2;
        boolean z = false;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            lVar.invoke(numValueOf);
            int i4 = i + 1;
            if (i2 > i4) {
                if ((bArr[i4] & 192) == 128) {
                    return 2;
                }
            }
            return 1;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if (!((b2 & 192) == 128)) {
            lVar.invoke(numValueOf);
            return 1;
        }
        byte b3 = bArr[i3];
        if (!((b3 & 192) == 128)) {
            lVar.invoke(numValueOf);
            return 2;
        }
        int i5 = ((b3 ^ (-123008)) ^ (b2 << 6)) ^ (b << 12);
        if (i5 < 2048) {
            lVar.invoke(numValueOf);
            return 3;
        }
        if (55296 <= i5 && i5 <= 57343) {
            z = true;
        }
        if (z) {
            lVar.invoke(numValueOf);
            return 3;
        }
        lVar.invoke(Integer.valueOf(i5));
        return 3;
    }

    public static final int process4Utf8Bytes(byte[] bArr, int i, int i2, l<? super Integer, s> lVar) {
        p.g(bArr, "<this>");
        p.g(lVar, "yield");
        int i3 = i + 3;
        boolean z = false;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            lVar.invoke(numValueOf);
            int i4 = i + 1;
            if (i2 > i4) {
                if ((bArr[i4] & 192) == 128) {
                    int i5 = i + 2;
                    if (i2 > i5) {
                        if ((bArr[i5] & 192) == 128) {
                            return 3;
                        }
                    }
                    return 2;
                }
            }
            return 1;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if (!((b2 & 192) == 128)) {
            lVar.invoke(numValueOf);
            return 1;
        }
        byte b3 = bArr[i + 2];
        if (!((b3 & 192) == 128)) {
            lVar.invoke(numValueOf);
            return 2;
        }
        byte b4 = bArr[i3];
        if (!((b4 & 192) == 128)) {
            lVar.invoke(numValueOf);
            return 3;
        }
        int i6 = (((b4 ^ 3678080) ^ (b3 << 6)) ^ (b2 << 12)) ^ (b << 18);
        if (i6 > 1114111) {
            lVar.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i6 && i6 <= 57343) {
            z = true;
        }
        if (z) {
            lVar.invoke(numValueOf);
            return 4;
        }
        if (i6 < 65536) {
            lVar.invoke(numValueOf);
            return 4;
        }
        lVar.invoke(Integer.valueOf(i6));
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0171 */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2 */
    public static final void processUtf16Chars(byte[] bArr, int i, int i2, l<? super Character, s> lVar) {
        int i3;
        char c;
        p.g(bArr, "<this>");
        p.g(lVar, "yield");
        int i4 = i;
        while (i4 < i2) {
            byte b = bArr[i4];
            if (b >= 0) {
                lVar.invoke(Character.valueOf((char) b));
                i4++;
                while (i4 < i2) {
                    byte b2 = bArr[i4];
                    if (b2 < 0) {
                        break;
                    }
                    i4++;
                    lVar.invoke(Character.valueOf((char) b2));
                }
            } else {
                boolean z = false;
                if ((b >> 5) == -2) {
                    int i5 = i4 + 1;
                    if (i2 > i5) {
                        byte b3 = bArr[i5];
                        if ((b3 & 192) == 128) {
                            int i6 = (b << 6) ^ (b3 ^ 3968);
                            lVar.invoke(Character.valueOf(i6 < 128 ? (char) REPLACEMENT_CODE_POINT : (char) i6));
                            s sVar = s.a;
                            i3 = 2;
                            i4 += i3;
                        }
                    }
                    lVar.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                    s sVar2 = s.a;
                    i3 = 1;
                    i4 += i3;
                } else if ((b >> 4) == -2) {
                    int i7 = i4 + 2;
                    if (i2 <= i7) {
                        lVar.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                        s sVar3 = s.a;
                        int i8 = i4 + 1;
                        if (i2 > i8) {
                            if ((bArr[i8] & 192) == 128) {
                                i3 = 2;
                            }
                        }
                        i3 = 1;
                    } else {
                        byte b4 = bArr[i4 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i7];
                            if ((b5 & 192) == 128) {
                                int i9 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                if (i9 >= 2048) {
                                    if (55296 <= i9 && i9 <= 57343) {
                                        z = true;
                                    }
                                    if (z) {
                                        c = (char) REPLACEMENT_CODE_POINT;
                                    } else {
                                        c = (char) i9;
                                    }
                                } else {
                                    c = (char) REPLACEMENT_CODE_POINT;
                                }
                                lVar.invoke(Character.valueOf(c));
                                s sVar4 = s.a;
                                i3 = 3;
                            } else {
                                lVar.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                                s sVar5 = s.a;
                                i3 = 2;
                            }
                        } else {
                            lVar.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            s sVar6 = s.a;
                            i3 = 1;
                        }
                    }
                    i4 += i3;
                } else if ((b >> 3) == -2) {
                    int i10 = i4 + 3;
                    if (i2 <= i10) {
                        lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                        s sVar7 = s.a;
                        int i11 = i4 + 1;
                        if (i2 > i11) {
                            if ((bArr[i11] & 192) == 128) {
                                int i12 = i4 + 2;
                                if (i2 > i12) {
                                    if ((bArr[i12] & 192) == 128) {
                                        i3 = 3;
                                    }
                                }
                                i3 = 2;
                            }
                        }
                        i3 = 1;
                    } else {
                        byte b6 = bArr[i4 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i4 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i10];
                                if ((b8 & 192) == 128) {
                                    int i13 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i13 <= 1114111) {
                                        if (55296 <= i13 && i13 <= 57343) {
                                            z = true;
                                        }
                                        if (z || i13 < 65536 || i13 == 65533) {
                                            lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                        } else {
                                            lVar.invoke(Character.valueOf((char) ((i13 >>> 10) + HIGH_SURROGATE_HEADER)));
                                            lVar.invoke(Character.valueOf((char) ((i13 & 1023) + LOG_SURROGATE_HEADER)));
                                        }
                                    } else {
                                        lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                    }
                                    s sVar8 = s.a;
                                    i3 = 4;
                                } else {
                                    lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                    s sVar9 = s.a;
                                    i3 = 3;
                                }
                            } else {
                                lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                s sVar10 = s.a;
                                i3 = 2;
                            }
                        } else {
                            lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                            s sVar11 = s.a;
                            i3 = 1;
                        }
                    }
                    i4 += i3;
                } else {
                    lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                    i4++;
                }
            }
        }
    }

    public static final void processUtf8Bytes(String str, int i, int i2, l<? super Byte, s> lVar) {
        int i3;
        p.g(str, "<this>");
        p.g(lVar, "yield");
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (p.i(cCharAt, 128) < 0) {
                lVar.invoke(Byte.valueOf((byte) cCharAt));
                i++;
                while (i < i2 && p.i(str.charAt(i), 128) < 0) {
                    lVar.invoke(Byte.valueOf((byte) str.charAt(i)));
                    i++;
                }
            } else {
                if (p.i(cCharAt, 2048) < 0) {
                    lVar.invoke(Byte.valueOf((byte) ((cCharAt >> 6) | 192)));
                    lVar.invoke(Byte.valueOf((byte) ((cCharAt & '?') | 128)));
                } else {
                    boolean z = false;
                    if (55296 <= cCharAt && cCharAt <= 57343) {
                        if (p.i(cCharAt, 56319) <= 0 && i2 > (i3 = i + 1)) {
                            char cCharAt2 = str.charAt(i3);
                            if (56320 <= cCharAt2 && cCharAt2 <= 57343) {
                                z = true;
                            }
                            if (z) {
                                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                                lVar.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                                lVar.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                                lVar.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                                lVar.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                                i += 2;
                            }
                        }
                        lVar.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                    } else {
                        lVar.invoke(Byte.valueOf((byte) ((cCharAt >> '\f') | 224)));
                        lVar.invoke(Byte.valueOf((byte) (((cCharAt >> 6) & 63) | 128)));
                        lVar.invoke(Byte.valueOf((byte) ((cCharAt & '?') | 128)));
                    }
                }
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016f */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce */
    public static final void processUtf8CodePoints(byte[] bArr, int i, int i2, l<? super Integer, s> lVar) {
        int i3;
        Integer numValueOf;
        Integer numValueOf2;
        p.g(bArr, "<this>");
        p.g(lVar, "yield");
        int i4 = i;
        while (i4 < i2) {
            byte b = bArr[i4];
            if (b >= 0) {
                lVar.invoke(Integer.valueOf(b));
                i4++;
                while (i4 < i2) {
                    byte b2 = bArr[i4];
                    if (b2 < 0) {
                        break;
                    }
                    i4++;
                    lVar.invoke(Integer.valueOf(b2));
                }
            } else {
                boolean z = false;
                if ((b >> 5) == -2) {
                    int i5 = i4 + 1;
                    if (i2 > i5) {
                        byte b3 = bArr[i5];
                        if ((b3 & 192) == 128) {
                            int i6 = (b << 6) ^ (b3 ^ 3968);
                            lVar.invoke(i6 < 128 ? Integer.valueOf(REPLACEMENT_CODE_POINT) : Integer.valueOf(i6));
                            s sVar = s.a;
                            i3 = 2;
                            i4 += i3;
                        }
                    }
                    lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    s sVar2 = s.a;
                    i3 = 1;
                    i4 += i3;
                } else if ((b >> 4) == -2) {
                    int i7 = i4 + 2;
                    if (i2 <= i7) {
                        lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        s sVar3 = s.a;
                        int i8 = i4 + 1;
                        if (i2 > i8) {
                            if ((bArr[i8] & 192) == 128) {
                                i3 = 2;
                            }
                        }
                        i3 = 1;
                    } else {
                        byte b4 = bArr[i4 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i7];
                            if ((b5 & 192) == 128) {
                                int i9 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                if (i9 >= 2048) {
                                    if (55296 <= i9 && i9 <= 57343) {
                                        z = true;
                                    }
                                    if (z) {
                                        numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
                                    } else {
                                        numValueOf = Integer.valueOf(i9);
                                    }
                                } else {
                                    numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
                                }
                                lVar.invoke(numValueOf);
                                s sVar4 = s.a;
                                i3 = 3;
                            } else {
                                lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                s sVar5 = s.a;
                                i3 = 2;
                            }
                        } else {
                            lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            s sVar6 = s.a;
                            i3 = 1;
                        }
                    }
                    i4 += i3;
                } else if ((b >> 3) == -2) {
                    int i10 = i4 + 3;
                    if (i2 <= i10) {
                        lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        s sVar7 = s.a;
                        int i11 = i4 + 1;
                        if (i2 > i11) {
                            if ((bArr[i11] & 192) == 128) {
                                int i12 = i4 + 2;
                                if (i2 > i12) {
                                    if ((bArr[i12] & 192) == 128) {
                                        i3 = 3;
                                    }
                                }
                                i3 = 2;
                            }
                        }
                        i3 = 1;
                    } else {
                        byte b6 = bArr[i4 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i4 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i10];
                                if ((b8 & 192) == 128) {
                                    int i13 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i13 <= 1114111) {
                                        if (55296 <= i13 && i13 <= 57343) {
                                            z = true;
                                        }
                                        if (!z && i13 >= 65536) {
                                            numValueOf2 = Integer.valueOf(i13);
                                        } else {
                                            numValueOf2 = Integer.valueOf(REPLACEMENT_CODE_POINT);
                                        }
                                    } else {
                                        numValueOf2 = Integer.valueOf(REPLACEMENT_CODE_POINT);
                                    }
                                    lVar.invoke(numValueOf2);
                                    s sVar8 = s.a;
                                    i3 = 4;
                                } else {
                                    lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    s sVar9 = s.a;
                                    i3 = 3;
                                }
                            } else {
                                lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                s sVar10 = s.a;
                                i3 = 2;
                            }
                        } else {
                            lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            s sVar11 = s.a;
                            i3 = 1;
                        }
                    }
                    i4 += i3;
                } else {
                    lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    i4++;
                }
            }
        }
    }

    public static final long size(String str, int i, int i2) {
        int i3;
        p.g(str, "<this>");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(p.p("beginIndex < 0: ", Integer.valueOf(i)).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        long j = 0;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                j++;
            } else {
                if (cCharAt < 2048) {
                    i3 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i3 = 3;
                } else {
                    int i4 = i + 1;
                    char cCharAt2 = i4 < i2 ? str.charAt(i4) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j++;
                        i = i4;
                    } else {
                        j += (long) 4;
                        i += 2;
                    }
                }
                j += (long) i3;
            }
            i++;
        }
        return j;
    }

    public static /* synthetic */ long size$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return size(str, i, i2);
    }
}
