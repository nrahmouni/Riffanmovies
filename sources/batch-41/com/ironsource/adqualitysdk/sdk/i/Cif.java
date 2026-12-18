package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.if, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Cif {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f218 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f219 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f220 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f221;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static final byte[] f222;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Cipher f223;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private SecretKey f224;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Cipher f225;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m206() {
        f221 = new int[]{-1896214613, 2127242605, -1536685129, -1657588159, -976414816, 1732588032, 161688155, -1403771074, -354302858, -217287067, -1657287664, -1068741588, 2096767000, -258481901, 867071361, 2066291674, 7280096, 1165247082};
        f218 = 167;
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.if$c */
    public class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    public Cif(byte[] bArr, String str, String str2, String str3) {
        byte[] bArrDigest;
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(m204(new int[]{1280114910, 1420891292, -1865340549, 502981028, -1252897821, -1563289652, -1538229356, -2018333098, -6739012, 207910317, -955188114, -1785488789, 1684180172, -520588770, -792884385, 365993992}, 28 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(str2);
            sb.append(str3);
            bArrDigest = secretKeyFactory.generateSecret(new PBEKeySpec(sb.toString().toCharArray(), bArr, 1024, ByteString.MIN_READ_FROM_CHUNK_SIZE)).getEncoded();
        } catch (GeneralSecurityException unused) {
            ij.m215(m204(new int[]{-797859919, 29006907, -364579138, -599361732, -767105784, 962955254, 1878500287, 324931926, -1807945289, -1529637017}, Color.red(0) + 19).intern(), m204(new int[]{-1158636369, -682445850, -1986295584, -651027725, -124578501, -1963469623, 414187190, -1644409252, 929283396, 742870093, -1709360850, 2061825394, -1482378200, -108856390, -1852403290, 2091529383, 1509637337, -1427421085, -1467314460, -65279691, 1824829871, 1079424286, -865738892, -1352773047, 432177559, -845127875, 1814619009, 702209289, 1288234021, -1424151640}, 59 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern());
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(m204(new int[]{-93192216, 220965352}, (Process.myPid() >> 22) + 3).intern());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(str2);
                sb2.append(str3);
                for (char c2 : sb2.toString().toCharArray()) {
                    messageDigest.update((byte) c2);
                }
                bArrDigest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(m204(new int[]{-702031709, -1014692929, 175812535, -2117623434, 1368231396, 650266192, -1695395992, -1593879238, 1261838370, 910808940}, 18 - MotionEvent.axisFromString("")).intern(), e);
            }
        }
        this.f224 = new SecretKeySpec(bArrDigest, m205(View.resolveSizeAndState(0, 0, 0) + 2, 3 - TextUtils.getCapsMode("", 0, 0), 239 - TextUtils.getTrimmedLength(""), "�\u000b\ufff9", false).intern());
        m207();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m204(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f221.clone();
            d.ﻛ = 0;
            while (true) {
                int i2 = d.ﻛ;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    char c2 = (char) (i3 >> 16);
                    cArr[0] = c2;
                    char c3 = (char) i3;
                    cArr[1] = c3;
                    char c4 = (char) (iArr[i2 + 1] >> 16);
                    cArr[2] = c4;
                    char c5 = (char) iArr[i2 + 1];
                    cArr[3] = c5;
                    d.ﾒ = (c2 << 16) + c3;
                    d.ｋ = (c4 << 16) + c5;
                    d.ﾒ(iArr2);
                    for (int i4 = 0; i4 < 16; i4++) {
                        int i5 = d.ﾒ ^ iArr2[i4];
                        d.ﾒ = i5;
                        d.ｋ = d.ｋ(i5) ^ d.ｋ;
                        int i6 = d.ﾒ;
                        d.ﾒ = d.ｋ;
                        d.ｋ = i6;
                    }
                    int i7 = d.ﾒ;
                    d.ﾒ = d.ｋ;
                    d.ｋ = i7;
                    d.ｋ = i7 ^ iArr2[16];
                    d.ﾒ ^= iArr2[17];
                    int i8 = d.ﻛ;
                    int i9 = d.ﾒ;
                    cArr[0] = (char) (i9 >>> 16);
                    cArr[1] = (char) i9;
                    int i10 = d.ｋ;
                    cArr[2] = (char) (i10 >>> 16);
                    cArr[3] = (char) i10;
                    d.ﾒ(iArr2);
                    int i11 = d.ﻛ;
                    cArr2[i11 << 1] = cArr[0];
                    cArr2[(i11 << 1) + 1] = cArr[1];
                    cArr2[(i11 << 1) + 2] = cArr[2];
                    cArr2[(i11 << 1) + 3] = cArr[3];
                    d.ﻛ = i11 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m205(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f218);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m207() {
        try {
            Cipher cipher = Cipher.getInstance(m205((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 14, (KeyEvent.getMaxKeyCode() >> 16) + 20, TextUtils.indexOf((CharSequence) "", '0') + 246, "\u0002\uffe7\u0005\ufff5�\u0002￡\ufff5\ufff4\ufff5￡\u0005\ufff7\ufff3\u0019 \u001b\u0016\u0016\u0013", true).intern());
            this.f225 = cipher;
            SecretKey secretKey = this.f224;
            byte[] bArr = f222;
            cipher.init(1, secretKey, new IvParameterSpec(bArr));
            Cipher cipher2 = Cipher.getInstance(m205(((Process.getThreadPriority(0) + 20) >> 6) + 14, 21 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 245, "\u0002\uffe7\u0005\ufff5�\u0002￡\ufff5\ufff4\ufff5￡\u0005\ufff7\ufff3\u0019 \u001b\u0016\u0016\u0013", true).intern());
            this.f223 = cipher2;
            cipher2.init(2, this.f224, new IvParameterSpec(bArr));
            int i = f220 + 15;
            f219 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i % 2 != 0 ? (char) 27 : '$') != 27) {
            } else {
                throw null;
            }
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(m205(TextUtils.indexOf((CharSequence) "", '0', 0) + 19, 21 - (ViewConfiguration.getScrollBarSize() >> 8), 263 - (ViewConfiguration.getEdgeSlop() >> 16), "\u0001\f\t\u0004\uffc0\u0005\u000e\u0016\t\u0012\u000f\u000e\r\u0005\u000e\u0014\uffc0ￒ￩\u000e\u0016", false).intern(), e);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized String m208(String str) {
        int i = f220 + 53;
        f219 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 != 0) {
            TextUtils.isEmpty(str);
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            int i2 = f219 + 15;
            f220 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i2 % 2 != 0) {
                return str;
            }
            throw null;
        }
        try {
            Cipher cipher = this.f225;
            StringBuilder sb = new StringBuilder();
            sb.append(m204(new int[]{2043117472, 641829778, 1990519235, 684905461, 1388929520, 1753104975, 490006985, 1687842971, 2063337078, -877454261, 1613003732, -293300188, -602252618, -1656518620, 1631285525, 1667316604, -1089604707, -1486799041, 1363312622, 1630588962}, Color.red(0) + 40).intern());
            sb.append(str);
            String strM197 = ic.m197(cipher.doFinal(sb.toString().getBytes(m204(new int[]{905371306, -2106664431, 388150726, 1685793678}, Color.alpha(0) + 5).intern())));
            int i3 = f220 + 85;
            f219 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i3 % 2 != 0 ? (char) 22 : (char) 28) != 22) {
                return strM197;
            }
            throw null;
        } catch (UnsupportedEncodingException e) {
            m207();
            throw new RuntimeException(m204(new int[]{-702031709, -1014692929, 175812535, -2117623434, 1368231396, 650266192, -1695395992, -1593879238, 1261838370, 910808940}, 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), e);
        } catch (GeneralSecurityException e2) {
            m207();
            throw new RuntimeException(m204(new int[]{-702031709, -1014692929, 175812535, -2117623434, 1368231396, 650266192, -1695395992, -1593879238, 1261838370, 910808940}, 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), e2);
        }
        throw th;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized String m209(String str) throws c {
        int i = f219 + 71;
        f220 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        if ((TextUtils.isEmpty(str) ? '\n' : 'P') == '\n') {
            int i3 = f219 + 19;
            f220 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return null;
        }
        try {
            try {
                String str2 = new String(this.f223.doFinal(ic.m191(str)), m204(new int[]{905371306, -2106664431, 388150726, 1685793678}, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 5).intern());
                if (str2.indexOf(m204(new int[]{2043117472, 641829778, 1990519235, 684905461, 1388929520, 1753104975, 490006985, 1687842971, 2063337078, -877454261, 1613003732, -293300188, -602252618, -1656518620, 1631285525, 1667316604, -1089604707, -1486799041, 1363312622, 1630588962}, 40 - KeyEvent.normalizeMetaState(0)).intern()) != 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(m204(new int[]{-842891615, 1282063807, -588598648, 61924727, -163463065, 878720347, -1129801317, 1149510841, -821243647, -1077460302, -725633011, 217000206, -1602328741, 1399756679, 81061204, 867510742, 953822853, 1329108673, 1153541259, 1732155424}, 38 - TextUtils.lastIndexOf("", '0', 0)).intern());
                    sb.append(str);
                    throw new c(sb.toString());
                }
                String strSubstring = str2.substring(m204(new int[]{2043117472, 641829778, 1990519235, 684905461, 1388929520, 1753104975, 490006985, 1687842971, 2063337078, -877454261, 1613003732, -293300188, -602252618, -1656518620, 1631285525, 1667316604, -1089604707, -1486799041, 1363312622, 1630588962}, 40 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern().length(), str2.length());
                int i5 = f220 + 63;
                f219 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                int i6 = i5 % 2;
                return strSubstring;
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(m204(new int[]{-702031709, -1014692929, 175812535, -2117623434, 1368231396, 650266192, -1695395992, -1593879238, 1261838370, 910808940}, View.getDefaultSize(0, 0) + 19).intern(), e);
            } catch (IllegalBlockSizeException e2) {
                m207();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(e2.getMessage());
                sb2.append(m205(1 - View.MeasureSpec.getMode(0), -ImageFormat.getBitsPerPixel(0), 226 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "\u0000", false).intern());
                sb2.append(str);
                throw new c(sb2.toString());
            }
        } catch (ie e3) {
            m207();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(e3.getMessage());
            sb3.append(m205(Color.argb(0, 0, 0, 0) + 1, TextUtils.indexOf("", "", 0, 0) + 1, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 225, "\u0000", false).intern());
            sb3.append(str);
            throw new c(sb3.toString());
        } catch (BadPaddingException e4) {
            m207();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(e4.getMessage());
            sb4.append(m205((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1, TextUtils.getCapsMode("", 0, 0) + 1, 226 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "\u0000", false).intern());
            sb4.append(str);
            throw new c(sb4.toString());
        }
    }

    static {
        boolean z;
        m206();
        f222 = new byte[]{16, 74, 71, -80, 32, 101, -47, 72, 117, -14, 0, -29, 70, 65, -12, 74};
        int i = f219 + 111;
        f220 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i % 2 == 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
        } else {
            throw null;
        }
    }
}
