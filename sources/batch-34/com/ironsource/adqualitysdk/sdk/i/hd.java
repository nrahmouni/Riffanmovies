package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.inmobi.commons.core.configs.RootConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class hd extends gy<MediaPlayer.OnInfoListener> implements MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f12 = {1260408040, 1699075126, 1632814538, 2069126387, -544002379, -755987528, -1610226379, -1252824617, 1498879879, 1126469655, 1688257541, 739692328, 167538209, -764167520, -634473638, -495941216, -1708373931, 1000449791};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f13 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f14 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private e f15;

    public interface e {
        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        boolean m24(hd hdVar, MediaPlayer mediaPlayer, int i, int i2);
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            this.f15.m24(this, mediaPlayer, i, i2);
            int i3 = f13 + 79;
            f14 = i3 % 128;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            kb.m280(m23(new int[]{80066108, 207298318, -1549697645, 1463085415, 1600108361, 1088065656, -859895970, -1615364345, 381713224, -1800873089, 1548957156, -1093168547}, 23 - TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0)).intern(), m23(new int[]{-681051340, 1754331367, -448412854, -337925248, 1062563970, 1504136524, 1569156958, -594432613, 1990793783, 2125621103, 134399651, 2066719541, -550159074, 727555531}, 28 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), th, false);
        }
        if ((ﻛ() != null ? '$' : (char) 4) == 4) {
            return false;
        }
        int i5 = f13 + 63;
        f14 = i5 % 128;
        if (!(i5 % 2 == 0)) {
            return ((MediaPlayer.OnInfoListener) ﻛ()).onInfo(mediaPlayer, i, i2);
        }
        boolean zOnInfo = ((MediaPlayer.OnInfoListener) ﻛ()).onInfo(mediaPlayer, i, i2);
        int i6 = 75 / 0;
        return zOnInfo;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m23(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f12.clone();
            d.ﻛ = 0;
            while (true) {
                int i2 = d.ﻛ;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    char c = (char) (i3 >> 16);
                    cArr[0] = c;
                    char c2 = (char) i3;
                    cArr[1] = c2;
                    char c3 = (char) (iArr[i2 + 1] >> 16);
                    cArr[2] = c3;
                    char c4 = (char) iArr[i2 + 1];
                    cArr[3] = c4;
                    d.ﾒ = (c << 16) + c2;
                    d.ｋ = (c3 << 16) + c4;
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
                    int i9 = d.ﻛ;
                    int i10 = d.ﾒ;
                    cArr[0] = (char) (i10 >>> 16);
                    cArr[1] = (char) i10;
                    int i11 = d.ｋ;
                    cArr[2] = (char) (i11 >>> 16);
                    cArr[3] = (char) i11;
                    d.ﾒ(iArr2);
                    int i12 = d.ﻛ;
                    cArr2[i12 << 1] = cArr[0];
                    cArr2[(i12 << 1) + 1] = cArr[1];
                    cArr2[(i12 << 1) + 2] = cArr[2];
                    cArr2[(i12 << 1) + 3] = cArr[3];
                    d.ﻛ = i12 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    public hd(MediaPlayer.OnInfoListener onInfoListener, e eVar) {
        super(onInfoListener);
        this.f15 = eVar;
    }
}
