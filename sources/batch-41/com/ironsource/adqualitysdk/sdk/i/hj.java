package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hj extends gy<MediaPlayer.OnSeekCompleteListener> implements MediaPlayer.OnSeekCompleteListener {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f128 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f129 = 18;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f130 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private a f131;

    public interface a {
        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        void m71(hj hjVar, MediaPlayer mediaPlayer);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m70(int i, int i2, int i3, String str, boolean z) {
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
                cArr2[i5] = (char) (cArr2[i5] - f129);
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

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        int i = f128 + 123;
        f130 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f131.m71(this, mediaPlayer);
        } catch (Throwable th) {
            kb.ﾇ(m70(10 - (ViewConfiguration.getScrollBarSize() >> 8), 30 - TextUtils.lastIndexOf("", '0'), KeyEvent.keyCodeFromString("") + 120, "\n\u0007\t\uffdd\u0005\uffff\uffff￭\b￩\f\t\u000e\ufffb\f\t�\uffff\uffde\f\uffff\b\uffff\u000e\r\u0003￦\uffff\u000e\uffff\u0006", true).intern(), m70(AndroidCharacter.getMirror('0') - 26, KeyEvent.keyCodeFromString("") + 35, 115 - Color.alpha(0), "\u000e\uffbf\u0011\u0004\r\u0004\u0013\u0012\b￫\u0001\ufff3\f\uffbf\r\b\uffbf\u0011\u000e\u0011\u0011￤\u0004\u0013\u0004\u000b\u000f\f\u000e￢\n\u0004\u0004\ufff2\r", true).intern(), th, false);
        }
        if (mo50() != null) {
            int i3 = f128 + 11;
            f130 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            mo50().onSeekComplete(mediaPlayer);
        }
        int i5 = f128 + 107;
        f130 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i5 % 2 == 0 ? '$' : 'S') != 'S') {
            int i6 = 51 / 0;
        }
    }

    public hj(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener, a aVar) {
        super(onSeekCompleteListener);
        this.f131 = aVar;
    }
}
