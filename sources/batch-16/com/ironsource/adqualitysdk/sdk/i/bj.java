package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazon.aps.ads.Aps;
import com.amazon.aps.ads.ApsAd;
import com.amazon.aps.ads.ApsAdController;
import com.amazon.aps.ads.ApsAdRequest;
import com.amazon.aps.ads.ApsAdView;
import com.amazon.aps.ads.activity.ApsAdActivity;
import com.amazon.aps.ads.activity.ApsInterstitialActivity;
import com.amazon.aps.ads.listeners.ApsAdListener;
import com.amazon.aps.ads.listeners.ApsAdRequestListener;
import com.amazon.aps.ads.model.ApsAdFormat;
import com.amazon.aps.ads.model.ApsAdType;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.AdType;
import com.amazon.device.ads.DTBActivity;
import com.amazon.device.ads.DTBAdActivity;
import com.amazon.device.ads.DTBAdBannerListener;
import com.amazon.device.ads.DTBAdBaseBannerListener;
import com.amazon.device.ads.DTBAdBaseInterstitialListener;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdExpandedListener;
import com.amazon.device.ads.DTBAdInterstitial;
import com.amazon.device.ads.DTBAdInterstitialListener;
import com.amazon.device.ads.DTBAdListener;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.DTBAdViewSupportClient;
import com.amazon.device.ads.DTBFetchFactory;
import com.amazon.device.ads.DTBFetchManager;
import com.amazon.device.ads.DTBInterstitialActivity;
import com.amazon.device.ads.DTBRenderer;
import com.ironsource.adqualitysdk.sdk.R;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bj extends bg {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f223 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f224 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f225;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f226;

    public class a extends HashMap<String, DTBFetchManager> implements hg<HashMap<String, DTBFetchManager>> {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f250 = 1;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static long f251 = 8917010822505236717L;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f252;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private ch f254;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private HashMap<String, DTBFetchManager> m265() {
            int i = f250;
            int i2 = i + 69;
            f252 = i2 % 128;
            int i3 = i2 % 2;
            int i4 = i + 55;
            f252 = i4 % 128;
            if ((i4 % 2 != 0 ? 'M' : '%') == '%') {
                return this;
            }
            int i5 = 33 / 0;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final /* synthetic */ Object m266() {
            int i = f250 + 45;
            f252 = i % 128;
            int i2 = i % 2;
            HashMap<String, DTBFetchManager> mapM265 = m265();
            int i3 = f250 + 115;
            f252 = i3 % 128;
            int i4 = i3 % 2;
            return mapM265;
        }

        public a(HashMap<String, DTBFetchManager> map, ch chVar) {
            super(map);
            this.f254 = chVar;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private DTBFetchManager m263(String str, DTBFetchManager dTBFetchManager) {
            int i = f252 + 71;
            f250 = i % 128;
            int i2 = i % 2;
            bj.this.m169(this, this.f254, m264("ࢩ쥴謵䷌ྼ솘艀䐞ۈ\ud8b9骁孃ᴖ\udfe1醩厅ᑵ협ꣴ檲Ⲥ\ued5d꼃憨⎥\ue59dꙋ", 49612 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), str, dTBFetchManager);
            DTBFetchManager dTBFetchManager2 = (DTBFetchManager) super.put(str, dTBFetchManager);
            int i3 = f252 + 79;
            f250 = i3 % 128;
            if ((i3 % 2 == 0 ? ']' : (char) 19) == 19) {
                return dTBFetchManager2;
            }
            int i4 = 5 / 0;
            return dTBFetchManager2;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m264(String str, int i) {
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
                        cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f251);
                        g.ｋ++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            }
            return str2;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public /* synthetic */ Object put(Object obj, Object obj2) {
            int i = f250 + 57;
            f252 = i % 128;
            int i2 = i % 2;
            DTBFetchManager dTBFetchManagerM263 = m263((String) obj, (DTBFetchManager) obj2);
            int i3 = f250 + 7;
            f252 = i3 % 128;
            int i4 = i3 % 2;
            return dTBFetchManagerM263;
        }
    }

    public class d extends ThreadPoolExecutor implements hg<ThreadPoolExecutor> {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char[] f255 = {'2', 'l', 't', 'l', 'd', 'n', 'n', 'I', 'I', 'd', 'f', 'o', 't', 'k', '\\', 'b', 'p', 'q', 't', 'l', 'd', 'n', '^', 'C', 'K'};

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f256 = 1;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f257;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private ch f259;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(ThreadPoolExecutor threadPoolExecutor, ch chVar) {
            int corePoolSize = threadPoolExecutor.getCorePoolSize();
            int maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            super(corePoolSize, maximumPoolSize, threadPoolExecutor.getKeepAliveTime(timeUnit), timeUnit, threadPoolExecutor.getQueue());
            this.f259 = chVar;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private ThreadPoolExecutor m267() {
            int i = f257;
            int i2 = i + 13;
            f256 = i2 % 128;
            if ((i2 % 2 == 0 ? ' ' : 'C') == ' ') {
                int i3 = 69 / 0;
            }
            int i4 = i + 99;
            f256 = i4 % 128;
            if (i4 % 2 != 0) {
                return this;
            }
            int i5 = 83 / 0;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m268(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
            String str2;
            Object bytes = str;
            if (str != null) {
                bytes = str.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            synchronized (h.ﾒ) {
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = iArr[2];
                int i4 = iArr[3];
                char[] cArr = new char[i2];
                System.arraycopy(f255, i, cArr, 0, i2);
                if (bArr != null) {
                    char[] cArr2 = new char[i2];
                    h.ﾇ = 0;
                    char c = 0;
                    while (true) {
                        int i5 = h.ﾇ;
                        if (i5 >= i2) {
                            break;
                        }
                        if (bArr[i5] == 1) {
                            cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                        } else {
                            cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                        }
                        c = cArr2[i5];
                        h.ﾇ = i5 + 1;
                    }
                    cArr = cArr2;
                }
                if (i4 > 0) {
                    char[] cArr3 = new char[i2];
                    System.arraycopy(cArr, 0, cArr3, 0, i2);
                    int i6 = i2 - i4;
                    System.arraycopy(cArr3, 0, cArr, i6, i4);
                    System.arraycopy(cArr3, i4, cArr, 0, i6);
                }
                if (z) {
                    char[] cArr4 = new char[i2];
                    h.ﾇ = 0;
                    while (true) {
                        int i7 = h.ﾇ;
                        if (i7 >= i2) {
                            break;
                        }
                        cArr4[i7] = cArr[(i2 - i7) - 1];
                        h.ﾇ = i7 + 1;
                    }
                    cArr = cArr4;
                }
                if (i3 > 0) {
                    h.ﾇ = 0;
                    while (true) {
                        int i8 = h.ﾇ;
                        if (i8 >= i2) {
                            break;
                        }
                        cArr[i8] = (char) (cArr[i8] - iArr[2]);
                        h.ﾇ = i8 + 1;
                    }
                }
                str2 = new String(cArr);
            }
            return str2;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            int i = f257 + 31;
            f256 = i % 128;
            if ((i % 2 == 0 ? (char) 27 : 'a') != 27) {
                bj.this.m169(this, this.f259, m268(true, new int[]{0, 25, 0, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000").intern(), runnable);
            } else {
                bj bjVar = bj.this;
                ch chVar = this.f259;
                String strIntern = m268(false, new int[]{0, 25, 0, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000").intern();
                Object[] objArr = new Object[0];
                objArr[0] = runnable;
                bjVar.m169(this, chVar, strIntern, objArr);
            }
            super.execute(runnable);
            int i2 = f257 + 115;
            f256 = i2 % 128;
            int i3 = i2 % 2;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final /* synthetic */ Object m269() {
            int i = f257 + 65;
            f256 = i % 128;
            int i2 = i % 2;
            ThreadPoolExecutor threadPoolExecutorM267 = m267();
            int i3 = f256 + 61;
            f257 = i3 % 128;
            if ((i3 % 2 != 0 ? 'M' : '\'') == '\'') {
                return threadPoolExecutorM267;
            }
            throw null;
        }
    }

    static {
        char[] cArr = new char[1191];
        ByteBuffer.wrap("KqØ<màò¬\u0006 «n8\u008dM\u008eÑJfå\u008b¬\u001fR¬\u0019¿S,?\u0099Ò\u0006¬òQ_\u0016Ì×¹\u0099%(\u0092â\u007f¼ëXX\u0011ÅÉ÷\u0012dKÑ\u0086NÌº\u0011\u0017O\u0084\u0089ñßmwÚ³7õÕ~F;óâlè\u0098X5\u001d¦ÊÓ\u0098O:øâ\u0015é\u0081Z2\u0014¯ÞØ\u008at9áè\u0012ê\u008e^;\u0012TÚÁÎ}\u001fîÆ\u001b\u0087·} \u0014]ÚÎ\u0088z.\u0097ú\u0000¾¼D\u008b\u000b\u0018R\u00ad\u009f2ÝÆ\u0005kVø\u009c\u008dÂ\u0011t¦ªKüß\u0018lJñ\u009b\u0086Ý*I¿¼LâÐ\u0004eR\n\u0092\u009fÆ#p\u0000\u0007\u0093B&\u009b¹\u0091M!àds³\u0006á\u009aC-\u009bÀ\u0090T#çmz§\ró¡@4\u0091Ç\u0093['îk\u0081£\u0014·¨f;¿Îþb\fõ`\u0088£\u001bý¯SB\u0099ÕÇi-üy\u008f¿\"þ¶LI¨ÜÑp\u000f\u0003e\u0096£)÷½SP\u0091Ì}_$êéu£\u0081y,\u0015¿ìÊ²V\u0018áÞ\f\u008a\u0098n+,\u0000c\u0093&&ÿ¹õMEà\u0000s×\u0006\u0085\u009a'-ÿÀôTGç\tzÃ\r\u0097¡$4õÇ÷[Cî\u000f\u0081Ç\u0014Ó¨\u0002;ÛÎ\u009ab`õ\u000e\u0088ò\u001b\u009f¯1BçÕ¡iIü\u001d\u008fË\u0095Ö\u0006\u008f³B,\bØÒu¶æJ\u0093\u0019\u000f¿¸qU;ÁÅr\u0097ïS\u0098\u00054´¡n\u0012.\u0081w4º«ð_*òKa³\u0014ô\u0088F?\u009eÒÂ\u0000D\u0093\u001d&Ð¹\u009aM@à?sÓ\u0006\u008e\u009a=-ôÀ©TW\u0000D\u0093\u001d&Ð¹\u009aM@à?sÓ\u0006\u008c\u009a8-þÀ´TPç\t\u0000D\u0093\u001d&Ð¹\u009aM@à;sß\u0006\u009a\u009a?\u0000c\u0093&&ÿ¹õMEà\u0000s×\u0006\u0085\u009a'-ÿÀôTGç\tzÃ\r\u0097¡$4õÇ÷[Cî\u000f\u0081Ç\u0014Ó¨\u0002;ÛÎ\u009ab`õ\u000e\u0088å\u001b\u0095¯ Bùdñ÷¨BeÝ/)õ\u0084\u008b\u0017jb0þ\u0098u\næSS\u009eÌÔ8\u000e\u0095u\u0006\u0091sÔïqX\u008cµá!\u001d\u0092R\u000f\u0094xÂÔ}A\u009d²û.\u0005\u009b@ô\u0094aÇ\u0000D\u0093\u001d&Ð¹\u009dMAà\u0019sÕ\u0006\u0097\u009a\u000e-ðÀ¹TWç\u0003zÇ\r\u0087=ã®º\u001bw\u0084:pæÝ¾Nr;0§¢\u0010Wý\u0013iåÚ¬Gw0+\u0000D\u0093\u001d&Ð¹\u0089MAà\u0003sÒ\u0006\u009a\u009a:-ôÀ¨\u0000D\u0093\u001d&Ð¹\u009aM@à/s×\u0006\u0091\u009a&-ôÀ¨Toç\u0005zÆ\r\u008a¡\"4þÇ¼[Pì±\u007fèÊ%Uo¡µ\fÚ\u009f\"êyvØÁ&,N¸¸\u000b÷\u0096%áyMþØ\f+_·£\u0002ûm/ømDÁ\u0000D\u0093\u001d&Ð¹\u009aM@à/s×\u0006\u008c\u009a--ØÀ´TWç\tzÇ\r\u008d¡34ùÇ\u00ad[Kî\n\u0081Ø\u0014±¨/;üÎ¬bDõ\u0004\u0088Ö\u001b\u008e\u0000D\u0093\u001d&Ð¹\u009aM@à.s×\u0006\u0093\u009a$-óÀ»T@ç\u0007\u0000D\u0093\u001d&Ð¹\u009aM@à(sÎ\u0006\u008f\u009a)-ÿÀ¾TFç\bzù\r\u0097¡44äÇ¼[Lî\u000e\u0081Æ\u0000D\u0093\u001d&Ð¹\u009aM@à$sØ\u0006\u008b\u009a--ãÀ©TWç\u0005zÁ\r\u0097¡&4üÇ\u0095[Kî\u0018\u0081À\u0014\u0098¨(;êÎªLâß»jvõ<\u0001æ¬\u0087?yJ*Ö\u009aaR\u008c\u0012\u0018à«¸]¾Îá{5äP\u0010 ½æ.;[pÇÐp3\u009dQ\tººî'\u0012PuüÝº9)f\u009cº\u0003Î÷,ZcÉ®¼æ J\u0097\u008ezäî+]sÀ®·ú\u001bI\u008e\u0098\u009c²\u000fÊº\u0012%aÑ¹|êï \u009a~\u0006È±\u0016\\@È¤{öæ'\u0091a=õ¨\u0000[^Ç¸rî\u001d.\u0088z4Ì\u0000c\u0093&&ÿ¹õMEà\u0000s×\u0006\u0085\u009a'-ÿÀôTBç\u001czÆ\rÐ¡&4ôÇª[\fî\n\u0081×\u0014\u0089¨/;ùÎ±bUõ\u0013\u0088\u009d\u001b½¯5BýÕ\u009eiNü\u001d\u008f×\"\u0089¶7IùÜ¿pk\u0003\u0001\u0096Ð)\u0096½\u0002Pïã¡ww\n\u0011\u009dÙ0\u008dÄ;\u0011\\\u0082$7ü¨\u0087\\]ñ1bÈ\u0017\u0096\u008b<<úÑ®EJö\b\u0000c\u0093&&ÿ¹õMEà\u0000s×\u0006\u0085\u009a'-ÿÀôTBç\u001czÆ\rÐ¡&4ôÇª[\fî\n\u0081×\u0014\u0089¨/;ùÎ±bUõ\u0013\u0088\u009d\u001b½¯5BýÕ\u0096iDü(\u008fÑ\"\u008f¶-IûÜ¿pk\u0003\u0011§\f4t\u0081¬\u001e×ê\rGvÔ\u0092¡×=rD%×]b\u0085\u008fÓ\u001c«©s6\bÂÒ{iè\u0011]ÉÂ²6h\u009b\u0006\bñ}¹á\u0014VË»\u009d/g\u009c(\u0001øv¤\u0000A\u00939&á¹\u009aM@à!sß\u0006\u008c\u009a<-ôÀ´TFç\u001e\u0018É\u008b±>i¡\u0012UÈø·k[\u001e\u0006\u0082µ5|Ø!Lßÿ¨bT\u0015\u0005¹»,}ß?CÏö\u0091\u000f_\u009c')ÿ¶\u0084B^ï5|Ç\t\u0093\u0095;\"îÏ°\u0000A\u00939&á¹\u009aM@à9sÏ\u0006\u008f\u009a-\u0000A\u00939&á¹\u009aM@à?sÓ\u0006\u008e\u009a=-ôÀ©TW\u0000g\u0093,&æ¹\u009aMTà\u001dsý\u0006\u009a\u009a1NºÝñh;÷@\u0003\u009c®Ä=\bHJÔÓc-\u008ed\u001a\u008a©Þ4\u001aCZïÓz#\u0089w\u0015\u008b ×Ï\u0007ZCæþ\u0000g\u0093,&æ¹\u009aM@à?sÓ\u0006\u008c\u009a8-þÀ´TPç\tz÷\r\u0097¡#4ÙÇ½\u0006<\u0095w ½¿ÁK\u001bædu\u0088\u0000×\u009cc+¥ÆïR\u000báR|\u00ad\u000b×§y2ªÁö]\u0010èF\u0087\u008a\u0012ï®y\u0083\u0095\u0010Þ¥\u0014:hÎ²cÍð!\u0085~\u0019Ê®\fCF×¢dûù\u000e\u008ea\"Å·\u0010DNØ£mê\u0002/\u0097`+Ú¸(MXá¿e\u0087öÌC\u0006Üz( \u0085ß\u00163clÿØH\u001e¥T1°\u0082é\u001f\u0007h{ÄÉQ\u0014¢\\>°\u008bâä:qzÍë^\u000e«H\u0000g\u0093,&æ¹\u009aM@à?sÓ\u0006\u008c\u009a8-þÀ´TPç\tzç\r\u009b¡)4ôÇ¼[Pî\u0002\u0081Ú\u0014\u009a¨\u0004;úÎ¶bEõ\u0006\u0088Ö\u0000g\u0093,&æ¹\u009fMAà\u000bs×\u0006\u008a\u009a$-åÀ\u008cTJç\bzÐ\r\u0091¡\u00064ôÇª[pî\u000e\u0081Å\u0014\u0088¨#;üÎ¬bbõ\u001f\u0088À\u001b\u0088¯*BãÕ\u0087iAü\u001b\u008fÓ\"\u0096¶7\u0000g\u0093,&æ¹\u009aM@à?sÓ\u0006\u008c\u009a8-þÀ´TPç\tzô\r\u009a¡4\"ã±¨\u0004b\u009b\u001eoÄÂ»QW$\b¸¼\u000fzâ0vÔÅ\u008dXa/\b\u0083ª\u0016wå8yöÌ\u0080£Y6\u0017\u008a¶\u0000g\u0093,&æ¹\u009aM@à>sß\u0006\u0085\u009a--ÂÀ¶TLç\u0018zà\r«¡\u000e4Ô\u0000g\u0093,&æ¹\u009aM@à>sß\u0006\u0085\u009a--ÐÀ¾Twç\u0015zÅ\r\u009b\u0000g\u0093,&æ¹\u009aM@à>sß\u0006\u0085\u009a--ÁÀ¯TAç?zÐ\r\u008a¡34ùÇ·[Eî\u0018\u000fn\u009c=)Ô¶¸Bpï\u0003|Ë\t\u009d\u0095\u0006\"øÏ©[Aè\u0019uÁ\u0002\u008d®);ãÈ·TDá\u0000\u008eò\u001b\u009e\u0000c\u0093;&÷¹ºMPà\bsâ\u0006½\u009a\u000e-ôÀ®T@ç\u0004zó\r\u009f¡$4äÇ¶[Pî\u0012\u0081ù\u0014\u009c¨(;îÎ¿bDõ\u0018\u0088þ\u001b\u009d¯5\u0000c\u0093;&÷¹ºMPà\bsâ\u0006½\u009a\r-éÀ¿T@ç\u0019zÁ\r\u0091¡54ÃÇ¼[Pî\u001d\u0081Ý\u0014\u009e¨#\u0000g\u0093,&æ¹\u009aMTà\u001es÷\u0006\u009b\u009a\u001a-ôÀ«TVç\tzÆ\r\u008a\u008b®\u0018å\u00ad/2PÆ\u0084kÀø6\u008dX\u0011ç¦7\u0000g\u0093,&æ¹\u008bMVà\u0004sÕ\u0006\u009a\u009a\u0018-þÀ³TMç\u0018ÚFI\rüÇc©\u0097i:#©ãÜ\u008b@\u001c÷Ù\u001a\u009f,Y¿\u0012\nØ\u0095¤ajÌ _É*¥¶0\u0001Àì\u0096xpË3Vÿ\u001a=\u0089v<¼£ÀW\u001aú{i\u0083\u001cÄ\u0080v7®ÚòSäÀ¯ueê\u0019\u001eÃ³¸ \\U\u0019É¼".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1191);
        f223 = cArr;
        f225 = 7391298023995904841L;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static DTBFetchFactory m217() {
        DTBFetchFactory dTBFetchFactory;
        int i = f226 + 9;
        f224 = i % 128;
        if ((i % 2 == 0 ? (char) 19 : (char) 27) != 19) {
            dTBFetchFactory = DTBFetchFactory.getInstance();
        } else {
            dTBFetchFactory = DTBFetchFactory.getInstance();
            int i2 = 43 / 0;
        }
        int i3 = f226 + 83;
        f224 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 27 : (char) 2) == 27) {
            return dTBFetchFactory;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static String m220() {
        int i = f224 + 23;
        f226 = i % 128;
        if (!(i % 2 != 0)) {
            return AdRegistration.getAppKey();
        }
        int i2 = 2 / 0;
        return AdRegistration.getAppKey();
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static List<DTBAdSize> m224(DTBAdResponse dTBAdResponse) {
        int i = f226 + 97;
        f224 = i % 128;
        int i2 = i % 2;
        List<DTBAdSize> dTBAds = dTBAdResponse.getDTBAds();
        int i3 = f226 + 51;
        f224 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return dTBAds;
        }
        int i4 = 67 / 0;
        return dTBAds;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ DTBAdView m226(ApsAd apsAd) {
        int i = f226 + 41;
        f224 = i % 128;
        if (i % 2 == 0) {
            m219(apsAd);
            throw null;
        }
        DTBAdView dTBAdViewM219 = m219(apsAd);
        int i2 = f224 + 51;
        f226 = i2 % 128;
        if (i2 % 2 == 0) {
            return dTBAdViewM219;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static String m230(DTBAdResponse dTBAdResponse) {
        int i = f224 + 45;
        f226 = i % 128;
        int i2 = i % 2;
        String bidId = dTBAdResponse.getBidId();
        int i3 = f224 + 95;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return bidId;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ String m234() {
        int i = f226 + 7;
        f224 = i % 128;
        if ((i % 2 == 0 ? 'F' : (char) 29) == 29) {
            return m220();
        }
        int i2 = 2 / 0;
        return m220();
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static /* synthetic */ ApsAdRequest m236(ApsAd apsAd) {
        int i = f224 + 95;
        f226 = i % 128;
        int i2 = i % 2;
        ApsAdRequest apsAdRequestM216 = m216(apsAd);
        int i3 = f226 + 101;
        f224 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return apsAdRequestM216;
        }
        int i4 = 4 / 0;
        return apsAdRequestM216;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static /* synthetic */ List m240(DTBAdResponse dTBAdResponse) {
        int i = f226 + 71;
        f224 = i % 128;
        int i2 = i % 2;
        List<DTBAdSize> listM224 = m224(dTBAdResponse);
        int i3 = f224 + R.styleable.AppCompatTheme_windowMinWidthMinor;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return listM224;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ AdType m241(DTBAdSize dTBAdSize) {
        int i = f226 + 107;
        f224 = i % 128;
        int i2 = i % 2;
        AdType adTypeM233 = m233(dTBAdSize);
        int i3 = f224 + 97;
        f226 = i3 % 128;
        if (i3 % 2 == 0) {
            return adTypeM233;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m245(ApsAd apsAd) {
        int i = f224 + 25;
        f226 = i % 128;
        boolean z = i % 2 == 0;
        String strM239 = m239(apsAd);
        if (!z) {
            int i2 = 71 / 0;
        }
        return strM239;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ ApsAdFormat m249(ApsAd apsAd) {
        int i = f226 + 87;
        f224 = i % 128;
        char c = i % 2 == 0 ? '2' : 'E';
        ApsAdFormat apsAdFormatM222 = m222(apsAd);
        if (c != 'E') {
            int i2 = 14 / 0;
        }
        return apsAdFormatM222;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Bundle m253(DTBAdResponse dTBAdResponse) {
        int i = f226 + 9;
        f224 = i % 128;
        char c = i % 2 == 0 ? '\f' : (char) 0;
        Bundle bundleM225 = m225(dTBAdResponse);
        if (c == '\f') {
            int i2 = 54 / 0;
        }
        int i3 = f224 + 89;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return bundleM225;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ ApsAdRequest m257(ApsAd apsAd) {
        int i = f224 + 107;
        f226 = i % 128;
        int i2 = i % 2;
        ApsAdRequest apsAdRequestM232 = m232(apsAd);
        int i3 = f224 + 63;
        f226 = i3 % 128;
        if (i3 % 2 == 0) {
            return apsAdRequestM232;
        }
        int i4 = 65 / 0;
        return apsAdRequestM232;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static Map<String, String> m218(DTBAdResponse dTBAdResponse) {
        int i = f226 + 23;
        f224 = i % 128;
        if ((i % 2 == 0 ? 'M' : 'b') != 'b') {
            dTBAdResponse.getDefaultVideoAdsRequestCustomParams();
            throw null;
        }
        Map<String, String> defaultVideoAdsRequestCustomParams = dTBAdResponse.getDefaultVideoAdsRequestCustomParams();
        int i2 = f224 + 47;
        f226 = i2 % 128;
        int i3 = i2 % 2;
        return defaultVideoAdsRequestCustomParams;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static HashMap<String, Object> m221(DTBAdResponse dTBAdResponse) {
        int i = f226 + R.styleable.AppCompatTheme_windowMinWidthMinor;
        f224 = i % 128;
        int i2 = i % 2;
        HashMap<String, Object> renderingMap = dTBAdResponse.getRenderingMap();
        int i3 = f224 + 39;
        f226 = i3 % 128;
        if ((i3 % 2 != 0 ? '%' : 'X') != '%') {
            return renderingMap;
        }
        int i4 = 5 / 0;
        return renderingMap;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static ApsAdFormat m222(ApsAd apsAd) {
        int i = f226 + 63;
        f224 = i % 128;
        if (!(i % 2 != 0)) {
            apsAd.getApsAdFormat();
            throw null;
        }
        ApsAdFormat apsAdFormat = apsAd.getApsAdFormat();
        int i2 = f226 + 73;
        f224 = i2 % 128;
        int i3 = i2 % 2;
        return apsAdFormat;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static String m223(ApsAd apsAd) {
        int i = f224 + 115;
        f226 = i % 128;
        int i2 = i % 2;
        String slotUuid = apsAd.getSlotUuid();
        int i3 = f224 + 17;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return slotUuid;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static Bundle m225(DTBAdResponse dTBAdResponse) {
        int i = f226 + 85;
        f224 = i % 128;
        char c = i % 2 == 0 ? (char) 5 : (char) 15;
        Bundle renderingBundle = dTBAdResponse.getRenderingBundle();
        if (c == 5) {
            int i2 = 99 / 0;
        }
        int i3 = f224 + 29;
        f226 = i3 % 128;
        if ((i3 % 2 != 0 ? '`' : 'a') != '`') {
            return renderingBundle;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ DTBFetchFactory m227() {
        int i = f226 + 105;
        f224 = i % 128;
        if (i % 2 != 0) {
            return m217();
        }
        m217();
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static boolean m231(DTBAdSize dTBAdSize) {
        int i = f226 + 41;
        f224 = i % 128;
        if ((i % 2 == 0 ? (char) 5 : 'H') != 'H') {
            dTBAdSize.isInterstitialAd();
            throw null;
        }
        boolean zIsInterstitialAd = dTBAdSize.isInterstitialAd();
        int i2 = f224 + 29;
        f226 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 1 : '$') == '$') {
            return zIsInterstitialAd;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static String m235(DTBAdResponse dTBAdResponse) {
        int i = f226 + 33;
        f224 = i % 128;
        if (i % 2 == 0) {
            dTBAdResponse.getCrid();
            throw null;
        }
        String crid = dTBAdResponse.getCrid();
        int i2 = f226 + 11;
        f224 = i2 % 128;
        int i3 = i2 % 2;
        return crid;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static String m237(DTBAdResponse dTBAdResponse) {
        int i = f226 + 61;
        f224 = i % 128;
        int i2 = i % 2;
        String impressionUrl = dTBAdResponse.getImpressionUrl();
        int i3 = f224 + 121;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return impressionUrl;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static String m239(ApsAd apsAd) {
        int i = f226 + 35;
        f224 = i % 128;
        int i2 = i % 2;
        String bidInfo = apsAd.getBidInfo();
        int i3 = f224 + 79;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return bidInfo;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m243(ApsAd apsAd) {
        int i = f224 + 63;
        f226 = i % 128;
        if (i % 2 != 0) {
            m223(apsAd);
            throw null;
        }
        String strM223 = m223(apsAd);
        int i2 = f224 + 51;
        f226 = i2 % 128;
        int i3 = i2 % 2;
        return strM223;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m246(DTBAdResponse dTBAdResponse) {
        int i = f226 + 23;
        f224 = i % 128;
        if (!(i % 2 == 0)) {
            return m230(dTBAdResponse);
        }
        m230(dTBAdResponse);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ HashMap m251(DTBAdResponse dTBAdResponse) {
        int i = f224 + 73;
        f226 = i % 128;
        int i2 = i % 2;
        HashMap<String, Object> mapM221 = m221(dTBAdResponse);
        int i3 = f226 + 25;
        f224 = i3 % 128;
        if ((i3 % 2 == 0 ? '@' : (char) 31) != '@') {
            return mapM221;
        }
        int i4 = 74 / 0;
        return mapM221;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m255(ApsAd apsAd) {
        int i = f224 + 55;
        f226 = i % 128;
        int i2 = i % 2;
        String strM229 = m229(apsAd);
        int i3 = f224 + 7;
        f226 = i3 % 128;
        if ((i3 % 2 != 0 ? 'K' : (char) 4) != 'K') {
            return strM229;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ a m258(bj bjVar, HashMap map, ch chVar) {
        int i = f226 + 13;
        f224 = i % 128;
        if (i % 2 != 0) {
            return bjVar.m242((HashMap<String, DTBFetchManager>) map, chVar);
        }
        bjVar.m242((HashMap<String, DTBFetchManager>) map, chVar);
        throw null;
    }

    public bj(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static ApsAdRequest m216(ApsAd apsAd) {
        int i = f224 + 37;
        f226 = i % 128;
        char c = i % 2 != 0 ? '@' : '\b';
        ApsAdRequest adLoader = apsAd.getAdLoader();
        if (c == '@') {
            int i2 = 91 / 0;
        }
        return adLoader;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static DTBAdView m219(ApsAd apsAd) {
        int i = f224 + 53;
        f226 = i % 128;
        int i2 = i % 2;
        DTBAdView adView = apsAd.getAdView();
        int i3 = f224 + 35;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return adView;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ Map m228(DTBAdResponse dTBAdResponse) {
        int i = f226 + 97;
        f224 = i % 128;
        boolean z = i % 2 == 0;
        Map<String, String> mapM218 = m218(dTBAdResponse);
        if (z) {
            int i2 = 54 / 0;
        }
        int i3 = f224 + 69;
        f226 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return mapM218;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static String m229(ApsAd apsAd) {
        int i = f226 + 73;
        f224 = i % 128;
        if (!(i % 2 == 0)) {
            return apsAd.getPricePoint();
        }
        apsAd.getPricePoint();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static AdType m233(DTBAdSize dTBAdSize) {
        int i = f226 + 37;
        f224 = i % 128;
        int i2 = i % 2;
        AdType dTBAdType = dTBAdSize.getDTBAdType();
        int i3 = f224 + 7;
        f226 = i3 % 128;
        if ((i3 % 2 != 0 ? '\b' : '\\') != '\b') {
            return dTBAdType;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static JSONObject m238(DTBAdSize dTBAdSize) {
        int i = f224 + 11;
        f226 = i % 128;
        int i2 = i % 2;
        JSONObject pubSettings = dTBAdSize.getPubSettings();
        int i3 = f226 + 29;
        f224 = i3 % 128;
        int i4 = i3 % 2;
        return pubSettings;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m244(DTBAdResponse dTBAdResponse) {
        int i = f226 + 3;
        f224 = i % 128;
        if ((i % 2 == 0 ? '#' : 'L') == '#') {
            m235(dTBAdResponse);
            throw null;
        }
        String strM235 = m235(dTBAdResponse);
        int i2 = f224 + 9;
        f226 = i2 % 128;
        int i3 = i2 % 2;
        return strM235;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m247(DTBAdResponse dTBAdResponse, DTBAdSize dTBAdSize) {
        int i = f224 + 19;
        f226 = i % 128;
        int i2 = i % 2;
        String strM250 = m250(dTBAdResponse, dTBAdSize);
        int i3 = f224 + 103;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return strM250;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ boolean m252(DTBAdSize dTBAdSize) {
        int i = f224 + 37;
        f226 = i % 128;
        if (i % 2 != 0) {
            m231(dTBAdSize);
            throw null;
        }
        boolean zM231 = m231(dTBAdSize);
        int i2 = f224 + 69;
        f226 = i2 % 128;
        int i3 = i2 % 2;
        return zM231;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m256(DTBAdSize dTBAdSize) {
        int i = f226 + 107;
        f224 = i % 128;
        if (i % 2 != 0) {
            return m262(dTBAdSize);
        }
        m262(dTBAdSize);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ d m259(bj bjVar, ThreadPoolExecutor threadPoolExecutor, ch chVar) {
        int i = f224 + 91;
        f226 = i % 128;
        int i2 = i % 2;
        d dVarM260 = bjVar.m260(threadPoolExecutor, chVar);
        int i3 = f224 + 107;
        f226 = i3 % 128;
        if (i3 % 2 == 0) {
            return dVarM260;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static ApsAdRequest m232(ApsAd apsAd) {
        int i = f224 + 67;
        f226 = i % 128;
        boolean z = i % 2 != 0;
        ApsAdRequest apsAdRequest = apsAd.getApsAdRequest();
        if (z) {
            int i2 = 24 / 0;
        }
        return apsAdRequest;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private a m242(HashMap<String, DTBFetchManager> map, ch chVar) {
        a aVar = new a(map, chVar);
        int i = f224 + 113;
        f226 = i % 128;
        int i2 = i % 2;
        return aVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ JSONObject m248(DTBAdSize dTBAdSize) {
        int i = f226 + 99;
        f224 = i % 128;
        boolean z = i % 2 == 0;
        JSONObject jSONObjectM238 = m238(dTBAdSize);
        if (z) {
            int i2 = 96 / 0;
        }
        return jSONObjectM238;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ String m261(DTBAdResponse dTBAdResponse) {
        int i = f224 + 101;
        f226 = i % 128;
        char c = i % 2 != 0 ? 'N' : '>';
        String strM237 = m237(dTBAdResponse);
        if (c != '>') {
            int i2 = 96 / 0;
        }
        int i3 = f226 + 59;
        f224 = i3 % 128;
        int i4 = i3 % 2;
        return strM237;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final Class mo103(String str) {
        byte b = 17;
        switch (str.hashCode()) {
            case -2137858584:
                b = (str.equals(m254(11 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 204, (char) (4714 - TextUtils.getOffsetBefore("", 0))).intern()) ? (char) 28 : (char) 5) == 28 ? (byte) 8 : (byte) -1;
                break;
            case -2133119933:
                b = !str.equals(m254(15 - View.MeasureSpec.getSize(0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 673, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 31528)).intern()) ? (byte) -1 : (byte) 34;
                break;
            case -1987686071:
                b = !str.equals(m254(TextUtils.indexOf((CharSequence) "", '0') + 14, View.MeasureSpec.getMode(0) + 482, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 19622)).intern()) ? (byte) -1 : (byte) 24;
                break;
            case -1885106463:
                b = (str.equals(m254((ViewConfiguration.getTouchSlop() >> 8) + 11, 27 - KeyEvent.keyCodeFromString(""), (char) (Color.green(0) + 63318)).intern()) ? 'c' : (char) 20) == 20 ? (byte) -1 : (byte) 1;
                break;
            case -1879113962:
                b = !str.equals(m254(9 - (ViewConfiguration.getScrollBarSize() >> 8), 280 - ExpandableListView.getPackedPositionGroup(0L), (char) (25781 - (ViewConfiguration.getLongPressTimeout() >> 16))).intern()) ? (byte) -1 : (byte) 13;
                break;
            case -1879025222:
                b = !str.equals(m254(8 - TextUtils.indexOf((CharSequence) "", '0', 0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 241, (char) View.MeasureSpec.getMode(0)).intern()) ? (byte) -1 : (byte) 11;
                break;
            case -1554728876:
                if (!str.equals(m254(TextUtils.lastIndexOf("", '0', 0, 0) + 46, 94 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (View.getDefaultSize(0, 0) + 100)).intern())) {
                    b = -1;
                } else {
                    int i = f224 + 99;
                    f226 = i % 128;
                    int i2 = i % 2;
                    b = 4;
                }
                break;
            case -1464660218:
                b = !str.equals(m254(28 - Process.getGidForName(""), KeyEvent.normalizeMetaState(0) + 394, (char) ((-1) - Process.getGidForName(""))).intern()) ? (byte) -1 : (byte) 20;
                break;
            case -1358954558:
                b = !str.equals(m254(AndroidCharacter.getMirror('0') - '!', (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 312, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1)).intern()) ? (byte) -1 : (byte) 15;
                break;
            case -1293925587:
                if ((str.equals(m254(23 - Color.green(0), TextUtils.indexOf("", "", 0, 0) + 71, (char) (35663 - Gravity.getAbsoluteGravity(0, 0))).intern()) ? '1' : ':') == '1') {
                    int i3 = f224 + 55;
                    f226 = i3 % 128;
                    int i4 = i3 % 2;
                    b = 3;
                } else {
                    b = -1;
                }
                break;
            case -1291566264:
                if (!str.equals(m254(11 - MotionEvent.axisFromString(""), 741 - View.resolveSize(0, 0), (char) (Color.rgb(0, 0, 0) + 16777216)).intern())) {
                    b = -1;
                } else {
                    int i5 = f224 + 69;
                    f226 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 39;
                }
                break;
            case -1092884085:
                b = !str.equals(m254((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 152, (char) TextUtils.getOffsetBefore("", 0)).intern()) ? (byte) -1 : (byte) 6;
                break;
            case -1090060454:
                b = !(str.equals(m254(11 - TextUtils.lastIndexOf("", '0', 0), TextUtils.lastIndexOf("", '0', 0, 0) + 216, (char) View.MeasureSpec.getSize(0)).intern()) ? false : true) ? (byte) 9 : (byte) -1;
                break;
            case -832298225:
                b = !str.equals(m254('@' - AndroidCharacter.getMirror('0'), MotionEvent.axisFromString("") + 496, (char) (Color.green(0) + 24042)).intern()) ? (byte) -1 : (byte) 25;
                break;
            case -791598050:
                b = !str.equals(m254(11 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), View.getDefaultSize(0, 0) + 721, (char) (3869 - TextUtils.indexOf((CharSequence) "", '0'))).intern()) ? (byte) -1 : (byte) 37;
                break;
            case -723985259:
                if (!str.equals(m254((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 10, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 342, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b = -1;
                }
                break;
            case -696695160:
                b = !str.equals(m254(Gravity.getAbsoluteGravity(0, 0) + 33, 39 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (Color.argb(0, 0, 0, 0) + 54557)).intern()) ? (byte) -1 : (byte) 2;
                break;
            case -694845532:
                b = !str.equals(m254(((byte) KeyEvent.getModifierMetaStateMask()) + 14, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 138, (char) (TextUtils.getTrimmedLength("") + 52281)).intern()) ? (byte) -1 : (byte) 5;
                break;
            case -466918522:
                if (!str.equals(m254(23 - TextUtils.indexOf("", ""), 371 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (View.resolveSizeAndState(0, 0, 0) + 60661)).intern())) {
                    b = -1;
                } else {
                    int i7 = f226 + R.styleable.AppCompatTheme_windowMinWidthMinor;
                    f224 = i7 % 128;
                    b = i7 % 2 != 0 ? (byte) 19 : (byte) 125;
                }
                break;
            case -341719851:
                b = str.equals(m254(ExpandableListView.getPackedPositionGroup(0L) + 19, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 352, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + (-1))).intern()) ? (byte) 18 : (byte) -1;
                break;
            case -300800492:
                if (str.equals(m254(17 - ExpandableListView.getPackedPositionType(0L), 511 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 47726)).intern())) {
                    int i8 = f224 + 93;
                    f226 = i8 % 128;
                    int i9 = i8 % 2;
                    b = 26;
                } else {
                    b = -1;
                }
                break;
            case -197992833:
                b = !str.equals(m254(22 - TextUtils.indexOf((CharSequence) "", '0', 0), 528 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 40178)).intern()) ? (byte) -1 : (byte) 27;
                break;
            case -27446238:
                b = (str.equals(m254((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 21, (ViewConfiguration.getFadingEdgeLength() >> 16) + 436, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern()) ? '@' : 'T') == 'T' ? (byte) -1 : (byte) 22;
                break;
            case 66052:
                if (!str.equals(m254((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3, 665 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (View.resolveSize(0, 0) + 17508)).intern())) {
                    b = -1;
                } else {
                    int i10 = f224 + 111;
                    f226 = i10 % 128;
                    b = i10 % 2 == 0 ? (byte) 32 : (byte) 119;
                }
                break;
            case 63478087:
                b = !str.equals(m254((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 4, 668 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (Drawable.resolveOpacity(0, 0) + 36754)).intern()) ? (byte) -1 : (byte) 33;
                break;
            case 355568411:
                b = (str.equals(m254(12 - TextUtils.lastIndexOf("", '0'), 689 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1)).intern()) ? '(' : (char) 21) == '(' ? (byte) 35 : (byte) -1;
                break;
            case 568188517:
                if (!str.equals(m254((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 16, View.resolveSize(0, 0) + 326, (char) (View.combineMeasuredStates(0, 0) + 15783)).intern())) {
                    b = -1;
                } else {
                    int i11 = f224 + 99;
                    f226 = i11 % 128;
                    int i12 = i11 % 2;
                    b = 16;
                }
                break;
            case 620798166:
                b = !str.equals(m254((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 12, (KeyEvent.getMaxKeyCode() >> 16) + 227, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0))).intern()) ? (byte) -1 : (byte) 10;
                break;
            case 788901082:
                if (!str.equals(m254(13 - TextUtils.indexOf("", "", 0), 423 - View.combineMeasuredStates(0, 0), (char) TextUtils.getTrimmedLength("")).intern())) {
                    b = -1;
                } else {
                    int i13 = f224 + 107;
                    f226 = i13 % 128;
                    int i14 = i13 % 2;
                    b = 21;
                }
                break;
            case 1036908700:
                b = !str.equals(m254(14 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 13, (char) (48914 - (ViewConfiguration.getKeyRepeatTimeout() >> 16))).intern()) ? (byte) -1 : (byte) 0;
                break;
            case 1251356764:
                b = !str.equals(m254(KeyEvent.keyCodeFromString("") + 41, 615 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) View.resolveSizeAndState(0, 0, 0)).intern()) ? (byte) -1 : (byte) 30;
                break;
            case 1306698049:
                b = !str.equals(m254(ExpandableListView.getPackedPositionGroup(0L) + 17, 187 - KeyEvent.keyCodeFromString(""), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 38290)).intern()) ? (byte) -1 : (byte) 7;
                break;
            case 1328085269:
                b = !str.equals(m254(TextUtils.lastIndexOf("", '0', 0) + 26, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 456, (char) (ViewConfiguration.getLongPressTimeout() >> 16)).intern()) ? (byte) -1 : (byte) 23;
                break;
            case 1340383521:
                b = !str.equals(m254(9 - Color.red(0), 732 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) View.MeasureSpec.getMode(0)).intern()) ? (byte) -1 : (byte) 38;
                break;
            case 1340427404:
                b = !str.equals(m254(Color.argb(0, 0, 0, 0) + 9, 655 - TextUtils.lastIndexOf("", '0'), (char) (ExpandableListView.getPackedPositionType(0L) + 42829)).intern()) ? (byte) -1 : (byte) 31;
                break;
            case 1600627740:
                b = !str.equals(m254((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20, 701 - Color.argb(0, 0, 0, 0), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 6279)).intern()) ? (byte) -1 : (byte) 36;
                break;
            case 1648408950:
                if ((str.equals(m254(13 - TextUtils.getOffsetBefore("", 0), 601 - Process.getGidForName(""), (char) (Color.blue(0) + 4381)).intern()) ? (char) 28 : '6') == 28) {
                    int i15 = f226 + 79;
                    f224 = i15 % 128;
                    b = i15 % 2 != 0 ? (byte) 29 : (byte) 99;
                } else {
                    b = -1;
                }
                break;
            case 1713728997:
                b = !str.equals(m254(51 - View.combineMeasuredStates(0, 0), (ViewConfiguration.getJumpTapTimeout() >> 16) + 551, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern()) ? (byte) -1 : (byte) 28;
                break;
            case 2019413793:
                b = !str.equals(m254(31 - ExpandableListView.getPackedPositionGroup(0L), 249 - ExpandableListView.getPackedPositionGroup(0L), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern()) ? (byte) -1 : (byte) 12;
                break;
            case 2144664800:
                if ((str.equals(m254(22 - Color.alpha(0), 289 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 30029)).intern()) ? 'C' : 'P') == 'C') {
                    int i16 = f226 + 13;
                    f224 = i16 % 128;
                    b = i16 % 2 != 0 ? (byte) 14 : (byte) 103;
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
                return AdRegistration.class;
            case 1:
            case 2:
                return DTBActivity.class;
            case 3:
            case 4:
                return DTBInterstitialActivity.class;
            case 5:
            case 6:
                return DTBAdActivity.class;
            case 7:
                return DTBAdInterstitial.class;
            case 8:
                return DTBAdLoader.class;
            case 9:
                return DTBAdRequest.class;
            case 10:
                return DTBAdResponse.class;
            case 11:
            case 12:
                return DTBAdView.class;
            case 13:
                return DTBAdSize.class;
            case 14:
                return DTBAdViewSupportClient.class;
            case 15:
                return DTBFetchFactory.class;
            case 16:
                return DTBFetchManager.class;
            case 17:
                return DTBRenderer.class;
            case 18:
                return DTBAdBannerListener.class;
            case 19:
                return DTBAdBaseBannerListener.class;
            case 20:
                return DTBAdBaseInterstitialListener.class;
            case 21:
                return DTBAdCallback.class;
            case 22:
                return DTBAdExpandedListener.class;
            case 23:
                return DTBAdInterstitialListener.class;
            case 24:
                return DTBAdListener.class;
            case 25:
                return a.class;
            case 26:
                return d.class;
            case 27:
            case 28:
                return ApsInterstitialActivity.class;
            case 29:
            case 30:
                return ApsAdActivity.class;
            case 31:
                return ApsAdView.class;
            case 32:
                return Aps.class;
            case 33:
                return ApsAd.class;
            case 34:
                return ApsAdController.class;
            case 35:
                return ApsAdListener.class;
            case 36:
                return ApsAdRequestListener.class;
            case 37:
                return ApsAdFormat.class;
            case 38:
                return ApsAdType.class;
            case 39:
                return ApsAdRequest.class;
            default:
                return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    public final String mo172() {
        int i = f226 + 89;
        f224 = i % 128;
        if (!(i % 2 == 0)) {
            return AdRegistration.getVersion();
        }
        AdRegistration.getVersion();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m254(int i, int i2, char c) {
        String str;
        synchronized (com.ironsource.adqualitysdk.sdk.i.a.ﻛ) {
            char[] cArr = new char[i];
            com.ironsource.adqualitysdk.sdk.i.a.ｋ = 0;
            while (true) {
                int i3 = com.ironsource.adqualitysdk.sdk.i.a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f223[i2 + i3]) ^ (((long) i3) * f225)) ^ ((long) c));
                    com.ironsource.adqualitysdk.sdk.i.a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final Map<String, bg.b> mo102() {
        HashMap map = new HashMap();
        map.put(m254((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 10, 753 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m234();
            }
        });
        map.put(m254(23 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 762 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (20189 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m227();
            }
        });
        map.put(m254(18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 785, (char) (ViewConfiguration.getTouchSlop() >> 8)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.19
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m246((DTBAdResponse) list.get(0));
            }
        });
        map.put(m254(TextUtils.indexOf((CharSequence) "", '0', 0) + 24, 802 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) (TextUtils.getTrimmedLength("") + 1627)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.18
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m244((DTBAdResponse) list.get(0));
            }
        });
        map.put(m254(TextUtils.getTrimmedLength("") + 26, Color.argb(0, 0, 0, 0) + 826, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 33778)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.17
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m261((DTBAdResponse) list.get(0));
            }
        });
        map.put(m254(25 - (Process.myTid() >> 22), 852 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 26080)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.20
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m251((DTBAdResponse) list.get(0));
            }
        });
        map.put(m254(28 - Color.red(0), 877 - TextUtils.getCapsMode("", 0, 0), (char) ((-16777216) - Color.rgb(0, 0, 0))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.21
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m253((DTBAdResponse) list.get(0));
            }
        });
        map.put(m254(37 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 905, (char) ((-1) - ExpandableListView.getPackedPositionChild(0L))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.22
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m228((DTBAdResponse) list.get(0));
            }
        });
        map.put(m254(16 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 941 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.24
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m240((DTBAdResponse) list.get(0));
            }
        });
        map.put(m254(23 - (ViewConfiguration.getScrollBarSize() >> 8), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 959, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 8837)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m247((DTBAdResponse) list.get(0), (DTBAdSize) list.get(1));
            }
        });
        map.put(m254(((Process.getThreadPriority(0) + 20) >> 6) + 17, 981 - Gravity.getAbsoluteGravity(0, 0), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m256((DTBAdSize) list.get(0));
            }
        });
        map.put(m254((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 15, (ViewConfiguration.getPressedStateDuration() >> 16) + 998, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m241((DTBAdSize) list.get(0));
            }
        });
        map.put(m254(Color.blue(0) + 20, 1013 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m248((DTBAdSize) list.get(0));
            }
        });
        map.put(m254(21 - TextUtils.lastIndexOf("", '0', 0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 1034, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3847)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return Boolean.valueOf(bj.m252((DTBAdSize) list.get(0)));
            }
        });
        map.put(m254(29 - ExpandableListView.getPackedPositionChild(0L), Color.alpha(0) + 1055, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m258(bj.this, (HashMap) list.get(0), chVar);
            }
        });
        map.put(m254(23 - (Process.myPid() >> 22), TextUtils.getOffsetAfter("", 0) + 1085, (char) (AndroidCharacter.getMirror('0') - '0')).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m259(bj.this, (ThreadPoolExecutor) list.get(0), chVar);
            }
        });
        map.put(m254(KeyEvent.normalizeMetaState(0) + 15, View.combineMeasuredStates(0, 0) + 1108, (char) Color.argb(0, 0, 0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m257((ApsAd) list.get(0));
            }
        });
        map.put(m254(9 - ((byte) KeyEvent.getModifierMetaStateMask()), (ViewConfiguration.getTapTimeout() >> 16) + 1123, (char) (35785 - View.MeasureSpec.makeMeasureSpec(0, 0))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m245((ApsAd) list.get(0));
            }
        });
        map.put(m254(TextUtils.getOffsetAfter("", 0) + 13, 1132 - Process.getGidForName(""), (char) View.resolveSizeAndState(0, 0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.12
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m255((ApsAd) list.get(0));
            }
        });
        map.put(m254(TextUtils.indexOf((CharSequence) "", '0', 0) + 12, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1146, (char) (View.resolveSize(0, 0) + 55841)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.11
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m243((ApsAd) list.get(0));
            }
        });
        map.put(m254(TextUtils.getTrimmedLength("") + 14, (ViewConfiguration.getScrollBarSize() >> 8) + 1157, (char) (11325 - TextUtils.indexOf((CharSequence) "", '0', 0))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.14
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m249((ApsAd) list.get(0));
            }
        });
        map.put(m254(11 - TextUtils.getOffsetAfter("", 0), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1170, (char) (View.combineMeasuredStates(0, 0) + 6746)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.13
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m236((ApsAd) list.get(0));
            }
        });
        map.put(m254((ViewConfiguration.getJumpTapTimeout() >> 16) + 9, Color.blue(0) + 1182, (char) (21379 - KeyEvent.getDeadChar(0, 0))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bj.16
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bj.m226((ApsAd) list.get(0));
            }
        });
        int i = f224 + 109;
        f226 = i % 128;
        if (!(i % 2 != 0)) {
            return map;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾒ */
    public final String mo104() {
        Matcher matcher = Pattern.compile(m254(13 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), Color.alpha(0), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 19295)).intern()).matcher(mo172());
        if (matcher.matches() ? false : true) {
            int i = f224 + 3;
            f226 = i % 128;
            if (i % 2 == 0) {
                return null;
            }
            throw null;
        }
        int i2 = f226 + 85;
        f224 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return matcher.group(1);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m262(DTBAdSize dTBAdSize) {
        int i = f226 + 45;
        f224 = i % 128;
        int i2 = i % 2;
        String slotUUID = dTBAdSize.getSlotUUID();
        int i3 = f226 + 103;
        f224 = i3 % 128;
        if ((i3 % 2 == 0 ? 'M' : (char) 24) == 24) {
            return slotUUID;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private d m260(ThreadPoolExecutor threadPoolExecutor, ch chVar) {
        d dVar = new d(threadPoolExecutor, chVar);
        int i = f226 + 5;
        f224 = i % 128;
        if (!(i % 2 == 0)) {
            return dVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m250(DTBAdResponse dTBAdResponse, DTBAdSize dTBAdSize) {
        int i = f226 + R.styleable.AppCompatTheme_windowMinWidthMinor;
        f224 = i % 128;
        int i2 = i % 2;
        String pricePoints = dTBAdResponse.getPricePoints(dTBAdSize);
        int i3 = f224 + 35;
        f226 = i3 % 128;
        int i4 = i3 % 2;
        return pricePoints;
    }
}
