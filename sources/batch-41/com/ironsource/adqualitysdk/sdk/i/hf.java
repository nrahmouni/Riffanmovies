package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.media.MediaPlayer;
import android.text.TextUtils;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hf extends gy<MediaPlayer.OnPreparedListener> implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f104 = 6693895711888939753L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f105 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f106 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private c f107;

    public interface c {
        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        void m58(hf hfVar, MediaPlayer mediaPlayer);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m57(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.ﾇ) {
            g.ﾒ = i;
            char[] cArr2 = new char[cArr.length];
            g.ｋ = 0;
            while (true) {
                int i2 = g.ｋ;
                if (i2 < cArr.length) {
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f104);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        int i = f105 + 59;
        f106 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        try {
            this.f107.m58(this, mediaPlayer);
        } catch (Throwable th) {
            kb.ﾇ(m57("骦鸺鏃钬衸质蛦뮰뽤뀨뗇꺟ꉆ꜄\u46994템쨖쿧삋쑎龜\uf2a5\uf673\ueb25\uecf3\ue1a9", ImageFormat.getBitsPerPixel(0) + 1214).intern(), m57("骬庨ዽ혟詗丶β쟢뭑罏㍃\uf4baꣁ気⁐\ue460\ud9bc鷤儚ᕒ줵芩䛥㨬\ufe53뉷瞷⯩\uef0fꍋ杷", 50227 - TextUtils.getTrimmedLength("")).intern(), th, false);
        }
        if (!(mo50() != null)) {
            return;
        }
        mo50().onPrepared(mediaPlayer);
        int i3 = f105 + 21;
        f106 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
    }

    public hf(MediaPlayer.OnPreparedListener onPreparedListener, c cVar) {
        super(onPreparedListener);
        this.f107 = cVar;
    }
}
