package com.ironsource.adqualitysdk.sdk.i;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class iw {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f317 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static boolean f318 = true;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f319 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f320 = 44;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f321 = {'z', 145, 160, 163, 155, 158, 151, 'y', 141, 154, 147, 129, 142, 152, 'L', 156, 159, 143, 161, 153, 157, 149, 148, '~', 'x', 't', 144, 162, 127};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f322 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final iz f323;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private boolean f324 = false;

    public interface b {
        /* JADX INFO: renamed from: ﾇ */
        iu mo261();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ iz m254(iw iwVar) {
        int i = f317;
        int i2 = i + 15;
        f319 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        char c = i2 % 2 != 0 ? 'a' : (char) 1;
        iz izVar = iwVar.f323;
        if (c == 'a') {
            int i3 = 90 / 0;
        }
        int i4 = i + 115;
        f319 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i4 % 2 != 0 ? (char) 22 : '=') != 22) {
            return izVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final iz m259() {
        int i = f317 + 91;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f319 = i2;
        int i3 = i % 2;
        iz izVar = this.f323;
        int i4 = i2 + 95;
        f317 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return izVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m255(iw iwVar, iy iyVar, b bVar) {
        int i = f319 + 93;
        f317 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        iwVar.m256(iyVar, bVar);
        int i3 = f317 + 85;
        f319 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m257(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.ｋ) {
            char[] cArr2 = f321;
            int i2 = f320;
            if (f318) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f322) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m258() {
        int i = f317 + 27;
        f319 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        this.f323.ﻛ();
        this.f324 = true;
        int i3 = f319 + 77;
        f317 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
    }

    @TargetApi(3)
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m260(final String str, final JSONObject jSONObject, iy iyVar) {
        String strIntern;
        int packedPositionType;
        int i = f319 + 45;
        f317 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        if ((TextUtils.isEmpty(str) ? '\'' : 'P') == 'P') {
            m256(iyVar, new b() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.1
                @Override // com.ironsource.adqualitysdk.sdk.i.iw.b
                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                public final iu mo261() {
                    return iv.m241(jSONObject, str);
                }
            });
            return;
        }
        int i3 = f319 + 41;
        f317 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 == 0 ? ';' : '.') != ';') {
            strIntern = m257(null, null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "\u0086\u0082\u008b\u0089\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            packedPositionType = ExpandableListView.getPackedPositionType(0L) + 127;
        } else {
            strIntern = m257(null, null, 20 / (ViewConfiguration.getWindowTouchSlop() / 33), "\u0086\u0082\u008b\u0089\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            packedPositionType = 65 % ExpandableListView.getPackedPositionType(1L);
        }
        n.ﱟ(strIntern, m257(null, null, packedPositionType, "\u009b\u0082\u009b\u0096\u009c\u0085\u0086\u0090\u008f\u0083\u0085\u008a\u008f\u0082\u0086\u0082\u0084\u008f\u0086\u0082\u008e\u009b\u008a\u0089\u009a\u0082\u0091\u008a\u0085\u0090\u0091\u0082\u0086\u008f\u0086\u0085\u008f\u0099\u0098\u008c\u008f\u0086\u0082\u0097\u0083\u0096\u0082\u008f\u0083\u0091\u0082\u0093\u0095\u0082\u0086\u008f\u0094\u0085\u0083\u0091\u0093\u0092\u008f\u0083\u0091\u0085\u0090\u008f\u0085\u0083\u008f\u0082\u008e\u008d\u0089\u008a\u008c").intern());
    }

    public iw(Context context) {
        this.f323 = new iz(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m256(final iy iyVar, final b bVar) {
        int i = f317 + 99;
        f319 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        if ((this.f324 ? '[' : 'I') != 'I') {
            n.ｋ(m257(null, null, 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "\u0086\u0082\u008b\u0089\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m257(null, null, 127 - View.resolveSizeAndState(0, 0, 0), "\u008a\u0084\u0085\u009b\u0083\u0093\u0097\u0091\u008f\u0091\u0089\u0084\u008f\u0086\u0082\u008b\u0089\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u008f\u008a\u0082\u0097\u0084\u008f\u0083\u0091\u0082\u0093\u0095\u0082\u0098\u0082\u0087\u0085\u009c\u008a\u0096\u008f\u0085\u0083\u008f\u009b\u0082\u0096\u0086\u0083\u008f\u0082\u008a\u0085\u0082\u0094\u0085\u009d").intern());
            return;
        }
        ju.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.4

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f327 = 1;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static long f328 = 6296192607542500884L;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f329;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private void m262(final iy iyVar2, b bVar2) {
                if (!iw.m254(iw.this).ﾒ()) {
                    m263(iyVar2, bVar2);
                    int i3 = f327 + 83;
                    f329 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i4 = i3 % 2;
                    return;
                }
                try {
                    final iu iuVarMo261 = bVar2.mo261();
                    if (iuVarMo261 == null) {
                        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.4.2

                            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                            private static int f333 = 1;

                            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                            private static int f334 = 0;

                            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                            private static char[] f335 = {'G', 'o', 't', ' ', 'a', 's', 'e', 'r', 'v', 'u', 'c', 'd', 'i', 'f', 'n', 'h', '2', '0', 'p', ':', 'H', 'I', 'J', 'K', 'L'};

                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            private static char f336 = 5;

                            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                            private static String m265(byte b2, String str, int i5) {
                                String str2;
                                Object charArray = str;
                                if (str != null) {
                                    charArray = str.toCharArray();
                                }
                                char[] cArr = (char[]) charArray;
                                synchronized (i.ﻏ) {
                                    char[] cArr2 = f335;
                                    char c = f336;
                                    char[] cArr3 = new char[i5];
                                    if (i5 % 2 != 0) {
                                        i5--;
                                        cArr3[i5] = (char) (cArr[i5] - b2);
                                    }
                                    if (i5 > 1) {
                                        i.ﾒ = 0;
                                        while (true) {
                                            int i6 = i.ﾒ;
                                            if (i6 >= i5) {
                                                break;
                                            }
                                            i.ﾇ = cArr[i6];
                                            i.ﻛ = cArr[i.ﾒ + 1];
                                            if (i.ﾇ == i.ﻛ) {
                                                cArr3[i.ﾒ] = (char) (i.ﾇ - b2);
                                                cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b2);
                                            } else {
                                                i.ｋ = i.ﾇ / c;
                                                i.ﱟ = i.ﾇ % c;
                                                i.ﻐ = i.ﻛ / c;
                                                i.ﮐ = i.ﻛ % c;
                                                if (i.ﱟ == i.ﮐ) {
                                                    i.ｋ = ((i.ｋ + c) - 1) % c;
                                                    i.ﻐ = ((i.ﻐ + c) - 1) % c;
                                                    int i7 = (i.ｋ * c) + i.ﱟ;
                                                    int i8 = (i.ﻐ * c) + i.ﮐ;
                                                    int i9 = i.ﾒ;
                                                    cArr3[i9] = cArr2[i7];
                                                    cArr3[i9 + 1] = cArr2[i8];
                                                } else if (i.ｋ == i.ﻐ) {
                                                    i.ﱟ = ((i.ﱟ + c) - 1) % c;
                                                    i.ﮐ = ((i.ﮐ + c) - 1) % c;
                                                    int i10 = (i.ｋ * c) + i.ﱟ;
                                                    int i11 = (i.ﻐ * c) + i.ﮐ;
                                                    int i12 = i.ﾒ;
                                                    cArr3[i12] = cArr2[i10];
                                                    cArr3[i12 + 1] = cArr2[i11];
                                                } else {
                                                    int i13 = (i.ｋ * c) + i.ﮐ;
                                                    int i14 = (i.ﻐ * c) + i.ﱟ;
                                                    int i15 = i.ﾒ;
                                                    cArr3[i15] = cArr2[i13];
                                                    cArr3[i15 + 1] = cArr2[i14];
                                                }
                                            }
                                            i.ﾒ += 2;
                                        }
                                    }
                                    str2 = new String(cArr3);
                                }
                                return str2;
                            }

                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ﾒ */
                            public final void mo233() throws Exception {
                                int iM238;
                                int i5 = f333 + 59;
                                f334 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                                if (i5 % 2 != 0) {
                                    throw null;
                                }
                                iu iuVar = iuVarMo261;
                                if (iuVar != null) {
                                    iM238 = iuVar.m237().m238();
                                    int i6 = f334 + 73;
                                    f333 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
                                    int i7 = i6 % 2;
                                } else {
                                    iM238 = -1;
                                }
                                iy iyVar3 = iyVar2;
                                iu iuVar2 = iuVarMo261;
                                StringBuilder sb = new StringBuilder();
                                sb.append(m265((byte) (70 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u0001\u0002\u0003\u0004\u0000\u0004\u0006\u0007\b\t\u0007\b\u0001\b¸¸\u0002\u0006\u0004\u0002\b\u0002\u0007\u0000\u0000\u0003\u0005\u0006\u0000\r\u0006\u0010\b\u0001\f\r¬¬\u0007\b\t\u000b\u0003\u0004\u0000\u0011\t\u0013\u0001\u0012vv\u0004\u0002\b\u0002\u000b\u0004\u0002\b\u0007\u0006\u0010\u0003\n\t\t\u0010f", 69 - (ViewConfiguration.getTouchSlop() >> 8)).intern());
                                sb.append(iM238);
                                iyVar3.m283(iuVar2, sb.toString());
                            }
                        });
                        return;
                    }
                    String strM253 = iv.m253(iuVarMo261);
                    String strIntern = m264("\ude5a焲胦펪捷눩역ᒌꑭ\uf721۫妒\ue955㠁", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 44866).intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m264("\ude53䛊\uef02ᐧ벱╁䩁\uf2b6᯿聎⢛凼\uf62bỉ蟈Ⱞ啷ﶥ戉譙㎳壴섂榕軾㜲徃쒟活鉼㫘ꌍ졑炷馶㹐ꚙ쿵琺鳃טꨬ퍪篎\ue042ऩ", 39089 - View.combineMeasuredStates(0, 0)).intern());
                    sb.append(strM253);
                    n.ﱡ(strIntern, sb.toString());
                    s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.4.3
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ﾒ */
                        public final void mo233() throws Exception {
                            iyVar2.m282(iuVarMo261);
                        }
                    });
                    int i5 = f327 + 27;
                    f329 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i6 = i5 % 2;
                } catch (Exception e) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m264("\ude41踋纗⼥龼䱄㲒\ued77巳\u0dcd嗀ꪪᬶ쯍렚棨\ud971触禒☘隭䝱㟐\ue456哽ը\uf50bꖌሼ싹", TextUtils.lastIndexOf("", '0', 0, 0) + 20594).intern());
                    sb2.append(e.getLocalizedMessage());
                    iyVar2.m283(null, sb2.toString());
                }
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private void m263(final iy iyVar2, final b bVar2) {
                iw.m254(iw.this).ﻐ(new ir() { // from class: com.ironsource.adqualitysdk.sdk.i.iw.4.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.ir
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo229() {
                        iw.m254(iw.this).ﾒ(this);
                        iw.m255(iw.this, iyVar2, bVar2);
                    }
                });
                int i3 = f327 + 27;
                f329 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m264(String str, int i3) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (g.ﾇ) {
                    g.ﾒ = i3;
                    char[] cArr2 = new char[cArr.length];
                    g.ｋ = 0;
                    while (true) {
                        int i4 = g.ｋ;
                        if (i4 < cArr.length) {
                            cArr2[i4] = (char) (((long) (cArr[i4] ^ (g.ﾒ * i4))) ^ f328);
                            g.ｋ++;
                        } else {
                            str2 = new String(cArr2);
                        }
                    }
                }
                return str2;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ﾒ */
            public final void mo233() {
                int i3 = f329 + 11;
                f327 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i3 % 2 != 0) {
                    m262(iyVar, bVar);
                } else {
                    m262(iyVar, bVar);
                    int i4 = 4 / 0;
                }
            }
        });
        int i3 = f317 + 55;
        f319 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
