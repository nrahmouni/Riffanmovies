package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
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
import com.chartboost.sdk.CBImpressionActivity;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostActivity;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.InPlay.CBInPlay;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.Networking.requests.models.MediationModel;
import com.chartboost.sdk.ads.Ad;
import com.chartboost.sdk.ads.Interstitial;
import com.chartboost.sdk.ads.Rewarded;
import com.chartboost.sdk.callbacks.AdCallback;
import com.chartboost.sdk.callbacks.DismissibleAdCallback;
import com.chartboost.sdk.callbacks.InterstitialCallback;
import com.chartboost.sdk.callbacks.RewardedCallback;
import com.chartboost.sdk.callbacks.StartCallback;
import com.ironsource.adqualitysdk.sdk.R;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bk extends bg {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f261 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f263 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f262 = {'C', 48608, 31601, 14570, 63060, 46026, 29023, 11991, 60467, 43452, 26385, 9403, 57876, 40833, 23814, 6801, 55540, 38513, 45370, 3225, 51720, 35219, 18221, 691, 49190, 40878, 23882, 6341, 9619, 38938, 24201, 7462, 54176, 38420, 21633, 2833, 39499, 10178, 57685, 41717, 27724, 10697, 60249, 46276, 30241, 13231, 64822, 63166, 19230, 36231, 52738, 178, 17711, 34730, 55332, 6877, 24438, 37324, 53839, 5366, 26999, 20652, 60674, 11145, 26627, 42685, 58162, 8617, 32291, 48339, 63859, 14272, 29761, 45802, 53092, 3562, 19055, 34839, 50819, 796, 16804, 40509, 56508, 6445, 22439, 37977, 53956, 28493, 3317, 45436, 30703, 13379, 64230, 49004, 32227, 8829, 57477, 42263, 27529, 10240, 61082, 37691, 20897, 5679, 54357, 39623, 24423, 7629, 49762, 33015, 17776, 3047, 51202, 36487, 'c', 48615, 31613, 14518, 63043, 46016, 29009, 11978, 60468, 43434, 26431, 9399, 57875, 40860, 23902, 6795, 55524, 38499, 21438, 4468, 52933, 35919, 18897, 1883, 50361, 33382, 16275, 64794, 47785, 30725, 13696, 62218, 45413, 28411, 11363, 59889, 42831, 25798, 8817, 57307, 40244, 23201, 6182, 54705, 37652, 20625, 38484, 11259, 60793, 44768, 24655, 9670, 59225, 47308, 31273, 16316, 61740, 45737, 21516, 59827, 12089, 27815, 41484, 59282, 9483, 31362, 10622, 38081, 21067, 4565, 57214, 39648, 22649, 2032, 50479, 32901, 19984, 3480, 52014, 46757, 29759, 13247, 35022, 13639, 62420, 45176, 32477, 15191, 63960, 42566, 25790, 8492, 61362, 44091, 27323, 5900, 54680, 37378, 20556, 7910, 56169, 39420, 18011, 1228, 49481, 36812, 1652, 48126, 32119, 16072, 61531, 46554, 30545, 10463, 59953, 44980, 24876, 8888, 58375, 39359, 23302, 7303, 57078, 36988, 21986, 6015, 51414, 'g', 48621, 31588, 14555, 63048, 46025, 28994, 11980, 60450, 43431, 26431, 9387, 57876, 40894, 23880, 6823, 55476, 38487, 21408, 4444, 52933, 35908, 18901, 1887, 50337, 33340, 16309, 'c', 48634, 31605, 14585, 63060, 46029, 29028, 12026, 60419, 43424, 26417, 9386, 57876, 40842, 23839, 6807, 55539, 38524, 21460, 4477, 52940, 35917, 18903, 1881, 50356, 33325, 'i', 48635, 31559, 14589, 63042, 46078, 29017, 11997, 60471, 43405, 26430, 9401, 57858, 40836, 23829, 6812, 23829, 57503, 9750, 26027, 43810, 61098, 11276, 29611, 45407, 62687};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f260 = 6250170775138319752L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f264 = 4025454710350715304L;

    public class e extends ChartboostDelegate implements hg<ChartboostDelegate> {

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f274 = 0;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f275 = 1;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static long f276;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char[] f277;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private ch f279;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private ChartboostDelegate f280;

        static {
            char[] cArr = new char[1261];
            ByteBuffer.wrap("\u0012¸ý\u009cÌ\u0084ß¤®³¹Ò\u0088Î\u009býjðu\bD)W;&#1]\u0000N\u0013{â\u007fÍaÝÛ¬\u0095¿¿\u008e¯\u0099ÄhÎ{÷JÞU\u0018$\u001f7*\u0006-\u0011Jà^óRÂz\u00adq½\u0093\u008c\u0095\u009f£nµyÛH×[õ*ì5\u0012\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾n\u00adD\u009cT\u008b?z5i\fX3Gï6æ%Ô\u0014ß\u0003£ò¨á©Ð\u0081¿\u008a¯h\u009en\u008dX|Nk Z,I\u000e8\u0017'é`å\u008fÁ¾Ù\u00adùÜîË\u008fú\u0093é \u0018\u00ad\u0007U6t%fT~C\u0000r\u0013a&\u0090\"¿<¯\u0086ÞßÍãüùë¯\u001a\u009e\t\u00ad8¹'EVzEltac\u0001\u0092\u0005\u00815°=ß1ÏßþÓíì\u001cðø_\u0017{&c5CDTS5b)q\u001a\u0080\u0017\u009fï®Î½ÜÌÄÛºê©ù\u009c\b\u0098'\u00867<FeUYdCs\u0010\u0082$\u0091\u001d \u0007¿ÎÎæÝôìÀû¿\n©\u0019µ(\u009dG\u0096WtfruD\u0084R\u0093<¢0±\u0012À\u000bßõ\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\u000ez0i\u001bX\u001aGï6æ%×\u0014ú\u0003¬ò¥á\u0085Ð\u009d¿\u008d¯y\u009eu\u008d_|Sk(Z4\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\tz5i\u0007X\u0004Gã6Ü%Ê\u0014Ç\u0003§ò£á\u0093Ð\u009b¿\u0097¯y\u009eu\u008dJ|V\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\tz5i\u0001X\u0014Gí6Ü%Ê\u0014Ç\u0003§ò£á\u0093Ð\u009b¿\u0097¯y\u009eu\u008dJ|VìC\u0003g2\u007f!_PHG)v5e\u0006\u0094\u000b\u008bóºÒ©ÀØØÏ¦þµí\u0080\u001c\u00843\u009a# RyAEp_g\u000e\u00960\u0085\u001b´\u0007«êÚôÉÝøúï¬\u001e¥\r\u0085<\u009dS\u008dCyrua_\u0090S\u0087(¶4\u008f\u009a`¾Q¦B\u00863\u0091$ð\u0015ì\u0006ß÷Òè*Ù\u000bÊ\u0019»\u0001¬\u007f\u009dl\u008eY\u007f]PC@ù1 \"\u009c\u0013\u0086\u0004ÐõïæÜ×ÞÈ3¹)ª\t\u009b\u000f\u008cR}fnM_S0U §\u0011±\u0002\u009bó\u0097äùÕàÆÒ\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾n\u00adD\u009cT\u008b?z5i\fX%Gã6ä%Ñ\u0014Ö\u0003±ò¥á\u00adÐ\u0080¿\u008c¯h\u009e]\u008d[|Jk:°À_änü}Ü\fË\u001bª*¶9\u0085È\u0088×pæQõC\u0084[\u0093%¢6±\u0003@\u0007o\u0019\u007f£\u000eú\u001dÆ,Ü;\u008aÊ»Ù\u0088è\u009c÷`\u0086[\u0095H¤B³$B\u0013Q\u0013`\u001c\u000f\u000e9\u008aÖ®ç¶ô\u0096\u0085\u0081\u0092à£ü°ÏAÂ^:o\u001b|\t\r\u0011\u001ao+|8IÉMæSöé\u0087§\u0094\u008d¥\u009d²öCüPÅaú~&\u000f/\u001c\u001d-\u0016:jËaØdéI\u0086E\u0096¡§\u0094´\u0092E\u0083Ró\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\fz8i\u0001X\u001bGÒ6ú%è\u0014Ü\u0003£òµá\u00adÐ\u0080¿\u008c¯h\u009e]\u008d[|Jk:\u0088àgÄVÜEü4ë#\u008a\u0012\u0096\u0001¥ð¨ïPÞqÍc¼{«\u0005\u009a\u0016\u0089#x'W9G\u00836Ú%æ\u0014ü\u0003\u00adò\u0093á¸Ð¹ÏL¾E\u00adt\u009c]\u008b\u000ez\u0000i&X\r7-'Þ\u0016Ì\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\tz5i\u0007X\u0004Gã6Ø%Ë\u0014Á\u0003§ò\u0090á\u0090Ð\u009f¿\u008d\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\tz5i\u0001X\u0014Gí6Ø%Ë\u0014Á\u0003§ò\u0090á\u0090Ð\u009f¿\u008d\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\u000ez0i\u001bX\u0007Gê6ô%Ý\u0014þ\u0003\u00adò£á\u0085Ð®¿\u008e¯}\u009eo\u009e§q\u0083@\u009bS»\"¬5Í\u0004Ñ\u0017âæïù\u0017È6Û$ª<½B\u008cQ\u009fdn`A~QÄ \u009d3¡\u0002»\u0015èäÜ÷åÆÿÙ6¨\u001e»\u0012\u008a2\u009dElZ\u007fvNo!Y1\u0085\u0000\u0091\u0013¬âµ\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\u001az8i\u001dX\u0004Gã6Ö%È\u0014Ú\u0003¡òºá¦Ð\u0080¿\u008c¯N\u009es\u008dE|\\k Z*I\n8\u0017'ñ\u0016ý\u0005ÌôÜ\u0000dïfÞzÍ}¼]«>\u009a)\u0089\fx;gëVÿEÆ4ß#\u0085\u0012½\u0001\u0093ð³ß\u0090Ï`¾{\u00adE\u009cI\u008b'z8i\u001cX\u001eGé6ûU]ºy\u008ba\u0098AéVþ7Ï+Ü\u0018-\u00152í\u0003Ì\u0010ÞaÆv¸G«T\u009e¥\u009a\u008a\u0084\u009a>ëpøZÉJÞ!/+<\u0012\r-\u0012ñcøpÊAÁV½§¶´¬\u0085\u0094ê\u0097úrËpØQ)A>3\u000f\u0010\u001c\u0010m\frþCå\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\tz8i\u000bX\u001fGã6Ç%Á\u0014Ä\u0003£ò£á\u0084Ð\u008a¿\u009a¯[\u009eu\u008dO|_k&\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\fz8i\u0001X\u001bGÒ6ú%è\u0014Ü\u0003£òµá²Ð\u008a¿\u0089¯l\u009en\u008dO|_k-Z\u000eI\u000e8\u0012'à\u0016û\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\u000ez0i\u001bX\u001aGï6æ%×\u0014á\u0003§ò¦á\u0081Ð\u009d¿\u009a¯h\u009ex\u008d}|Sk-Z=I\bÒX=|\fd\u001fDnSy2H.[\u001dª\u0010µè\u0084É\u0097ÛæÃñ½À®Ó\u009b\"\u009f\r\u0081\u001d;lb\u007f^NDY\u0012¨.»\u001c\u008a\u001f\u0095øäÜ÷ÚÆßÑ¸ ¸3\u009f\u0002\u0091m\u0081}@Ln_T®D¹=\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\tz5i\u0001X\u0014Gí6Ç%Á\u0014Ä\u0003£ò£á\u0084Ð\u008a¿\u009a¯[\u009eu\u008dO|_k&\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\tz6i\u0005X\u0007Gê6ð%Ð\u0014Ö\u0003\u0090ò´á\u0097Ð\u008e¿\u008c¯i\u009ey\u008dO|lk Z<I\u00028\u0019\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\u000ez0i\u001bX\u0007Gê6ô%Ý\u0014á\u0003§ò¦á\u0081Ð\u009d¿\u009a¯h\u009ex\u008d}|Sk-Z=I\bìv\u0003R2J!jP}G\u001cv\u0000e3\u0094>\u008bÆºç©õØíÏ\u0093þ\u0080íµ\u001c±3¯#\u0015R_Appbg\u0013\u0096(\u00854´1«ÃÚÌÉðøÿï¡\u001e\u008d\r±<¿S¤\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\tz8i\u000bX\u001fGã6Ü%Ê\u0014ã\u0003®ò°á\u0099\u0000CïgÞ\u007fÍ_¼H«)\u009a5\u0089\u0006x\u000bgóVÒEÀ4Ø#¦\u0012µ\u0001\u0080ð\u0084ß\u009aÏ ¾y\u00adE\u009c_\u008b\fz8i\u0001X\u001bGÒ6ú%è\u0014Ü\u0003£òµá©Ð\u0081¿®¯a\u009e}\u008dR\t\ræ)×1Ä\u0011µ\u0006¢g\u0093{\u0080HqEn½_\u009cL\u008e=\u0096*è\u001bû\bÎùÊÖÔÆn·7¤\u000b\u0095\u0011\u0082Msy`OQMN¡?º,\u0086\u001d\u0094\nöûú".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1261);
            f277 = cArr;
            f276 = 2331273901551709967L;
        }

        public e(ChartboostDelegate chartboostDelegate, ch chVar) {
            this.f280 = chartboostDelegate;
            this.f279 = chVar;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private ChartboostDelegate m290() {
            int i = f275 + 123;
            f274 = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
            return this.f280;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m291(int i, int i2, char c) {
            String str;
            synchronized (a.ﻛ) {
                char[] cArr = new char[i];
                a.ｋ = 0;
                while (true) {
                    int i3 = a.ｋ;
                    if (i3 < i) {
                        cArr[i3] = (char) ((((long) f277[i2 + i3]) ^ (((long) i3) * f276)) ^ ((long) c));
                        a.ｋ = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            }
            return str;
        }

        public void didCacheInPlay(String str) {
            int i = f275 + 103;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 34, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1157, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? 'P' : ']') != ']') {
                int i3 = f274 + 91;
                f275 = i3 % 128;
                boolean z = i3 % 2 != 0;
                chartboostDelegate.didCacheInPlay(str);
                if (z) {
                    return;
                }
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void didCacheInterstitial(String str) {
            int i = f274 + 89;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(TextUtils.indexOf((CharSequence) "", '0', 0) + 40, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 88, (char) ((Process.myTid() >> 22) + 24742)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? '@' : (char) 7) != '@') {
                return;
            }
            int i3 = f274 + 1;
            f275 = i3 % 128;
            int i4 = i3 % 2;
            chartboostDelegate.didCacheInterstitial(str);
            int i5 = f274 + 95;
            f275 = i5 % 128;
            int i6 = i5 % 2;
        }

        public void didCacheMoreApps(String str) {
            int i = f275 + 91;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(Color.blue(0) + 35, KeyEvent.getDeadChar(0, 0) + 413, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 45187)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (chartboostDelegate != null) {
                int i3 = f275 + 21;
                f274 = i3 % 128;
                boolean z = i3 % 2 != 0;
                chartboostDelegate.didCacheMoreApps(str);
                if (z) {
                    int i4 = 36 / 0;
                }
                int i5 = f275 + 109;
                f274 = i5 % 128;
                int i6 = i5 % 2;
            }
        }

        public void didCacheRewardedVideo(String str) {
            bk.this.m169(this, this.f279, m291(40 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 831 - Color.argb(0, 0, 0, 0), (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? '2' : 'T') != '2') {
                return;
            }
            int i = f275 + 117;
            f274 = i % 128;
            int i2 = i % 2;
            chartboostDelegate.didCacheRewardedVideo(str);
            int i3 = f274 + 85;
            f275 = i3 % 128;
            int i4 = i3 % 2;
        }

        public void didClickInterstitial(String str) {
            int i = f275 + 33;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(TextUtils.indexOf((CharSequence) "", '0', 0) + 40, TextUtils.getOffsetAfter("", 0) + 251, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate == null)) {
                int i3 = f275 + 101;
                f274 = i3 % 128;
                boolean z = i3 % 2 != 0;
                chartboostDelegate.didClickInterstitial(str);
                if (!z) {
                    return;
                }
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void didClickMoreApps(String str) {
            int i = f275 + 31;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291((ViewConfiguration.getPressedStateDuration() >> 16) + 35, 600 - KeyEvent.getDeadChar(0, 0), (char) TextUtils.getOffsetBefore("", 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? (char) 25 : (char) 21) == 25) {
                int i3 = f274 + 113;
                f275 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didClickMoreApps(str);
            }
            int i5 = f275 + 71;
            f274 = i5 % 128;
            int i6 = i5 % 2;
        }

        public void didClickRewardedVideo(String str) {
            int i = f275 + 75;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(40 - Gravity.getAbsoluteGravity(0, 0), ExpandableListView.getPackedPositionType(0L) + 998, (char) Drawable.resolveOpacity(0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (chartboostDelegate != null) {
                int i3 = f274 + 3;
                f275 = i3 % 128;
                boolean z = i3 % 2 != 0;
                chartboostDelegate.didClickRewardedVideo(str);
                if (!z) {
                    throw null;
                }
            }
            int i4 = f274 + 7;
            f275 = i4 % 128;
            if ((i4 % 2 == 0 ? '?' : 'D') == 'D') {
            } else {
                throw null;
            }
        }

        public void didCloseInterstitial(String str) {
            int i = f275 + 67;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(38 - ExpandableListView.getPackedPositionChild(0L), MotionEvent.axisFromString("") + 213, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseInterstitial(str);
                int i3 = f275 + 19;
                f274 = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        public void didCloseMoreApps(String str) {
            int i = f275 + 53;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(35 - Drawable.resolveOpacity(0, 0), View.resolveSize(0, 0) + 565, (char) ((-16777216) - Color.rgb(0, 0, 0))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCloseMoreApps(str);
                int i3 = f275 + 77;
                f274 = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        public void didCloseRewardedVideo(String str) {
            int i = f274 + 3;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(AndroidCharacter.getMirror('0') - '\b', 957 - MotionEvent.axisFromString(""), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 53787)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate == null)) {
                int i3 = f275 + 81;
                f274 = i3 % 128;
                boolean z = i3 % 2 != 0;
                chartboostDelegate.didCloseRewardedVideo(str);
                if (z) {
                    throw null;
                }
            }
            int i4 = f274 + 91;
            f275 = i4 % 128;
            int i5 = i4 % 2;
        }

        public void didCompleteInterstitial(String str) {
            int i = f274 + 63;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(42 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 331 - View.combineMeasuredStates(0, 0), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 36825)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate != null)) {
                return;
            }
            chartboostDelegate.didCompleteInterstitial(str);
            int i3 = f274 + 99;
            f275 = i3 % 128;
            int i4 = i3 % 2;
        }

        public void didCompleteRewardedVideo(String str, int i) {
            int i2 = f274 + 3;
            f275 = i2 % 128;
            int i3 = i2 % 2;
            bk.this.m169(this, this.f279, m291(View.getDefaultSize(0, 0) + 43, TextUtils.indexOf("", "", 0) + 1038, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern(), str, Integer.valueOf(i));
            ChartboostDelegate chartboostDelegate = this.f280;
            if (chartboostDelegate != null) {
                chartboostDelegate.didCompleteRewardedVideo(str, i);
            }
            int i4 = f275 + 105;
            f274 = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            int i5 = 79 / 0;
        }

        public void didDismissInterstitial(String str) {
            int i = f275 + 117;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 40, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 171, (char) (Process.myPid() >> 22)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? (char) 17 : (char) 24) != 17) {
                return;
            }
            int i3 = f274 + 11;
            f275 = i3 % 128;
            boolean z = i3 % 2 != 0;
            chartboostDelegate.didDismissInterstitial(str);
            if (z) {
                return;
            }
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }

        public void didDismissMoreApps(String str) {
            int i = f274 + 105;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(37 - ExpandableListView.getPackedPositionGroup(0L), ExpandableListView.getPackedPositionChild(0L) + 529, (char) (34980 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate == null)) {
                int i3 = f275 + 19;
                f274 = i3 % 128;
                boolean z = i3 % 2 == 0;
                chartboostDelegate.didDismissMoreApps(str);
                if (z) {
                    return;
                }
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void didDismissRewardedVideo(String str) {
            int i = f274 + 79;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(42 - (ViewConfiguration.getScrollBarSize() >> 8), 916 - Color.alpha(0), (char) (Process.myPid() >> 22)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (chartboostDelegate != null) {
                int i3 = f275 + 5;
                f274 = i3 % 128;
                boolean z = i3 % 2 != 0;
                chartboostDelegate.didDismissRewardedVideo(str);
                if (!z) {
                    return;
                }
                int i4 = 65 / 0;
            }
        }

        public void didDisplayInterstitial(String str) {
            int i = f275 + 93;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(40 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 291 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 60416)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate == null)) {
                int i3 = f275 + 113;
                f274 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didDisplayInterstitial(str);
            }
        }

        public void didDisplayMoreApps(String str) {
            int i = f274 + 63;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291((ViewConfiguration.getKeyRepeatDelay() >> 16) + 37, (ViewConfiguration.getScrollBarSize() >> 8) + 635, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? 'C' : '0') != '0') {
                int i3 = f274 + 73;
                f275 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didDisplayMoreApps(str);
            }
        }

        public void didDisplayRewardedVideo(String str) {
            int i = f274 + 33;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(42 - (ViewConfiguration.getLongPressTimeout() >> 16), KeyEvent.normalizeMetaState(0) + 1081, (char) View.getDefaultSize(0, 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? (char) 19 : '5') == 19) {
                chartboostDelegate.didDisplayRewardedVideo(str);
            }
            int i3 = f274 + 19;
            f275 = i3 % 128;
            int i4 = i3 % 2;
        }

        public void didFailToLoadInPlay(String str, CBError.CBImpressionError cBImpressionError) {
            int i = f275 + 3;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(Color.red(0) + 38, View.getDefaultSize(0, 0) + 1191, (char) ExpandableListView.getPackedPositionType(0L)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? 'R' : '`') != 'R') {
                return;
            }
            chartboostDelegate.didFailToLoadInPlay(str, cBImpressionError);
            int i3 = f275 + 77;
            f274 = i3 % 128;
            int i4 = i3 % 2;
        }

        public void didFailToLoadInterstitial(String str, CBError.CBImpressionError cBImpressionError) {
            int i = f275 + R.styleable.AppCompatTheme_windowMinWidthMinor;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(44 - KeyEvent.normalizeMetaState(0), TextUtils.indexOf("", "", 0) + 127, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 63516)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (chartboostDelegate != null) {
                int i3 = f274 + 47;
                f275 = i3 % 128;
                char c = i3 % 2 == 0 ? 'N' : (char) 19;
                chartboostDelegate.didFailToLoadInterstitial(str, cBImpressionError);
                if (c != 19) {
                    int i4 = 18 / 0;
                }
            }
        }

        public void didFailToLoadMoreApps(String str, CBError.CBImpressionError cBImpressionError) {
            bk.this.m169(this, this.f279, m291((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 39, 487 - TextUtils.indexOf((CharSequence) "", '0'), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate == null)) {
                int i = f274 + 123;
                f275 = i % 128;
                boolean z = i % 2 == 0;
                chartboostDelegate.didFailToLoadMoreApps(str, cBImpressionError);
                if (z) {
                    throw null;
                }
            }
            int i2 = f275 + 95;
            f274 = i2 % 128;
            int i3 = i2 % 2;
        }

        public void didFailToLoadRewardedVideo(String str, CBError.CBImpressionError cBImpressionError) {
            int i = f275 + 75;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291((KeyEvent.getMaxKeyCode() >> 16) + 45, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 872, (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1)).intern(), str, cBImpressionError);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? 'E' : '/') != '/') {
                int i3 = f275 + 9;
                f274 = i3 % 128;
                int i4 = i3 % 2;
                chartboostDelegate.didFailToLoadRewardedVideo(str, cBImpressionError);
            }
            int i5 = f275 + 5;
            f274 = i5 % 128;
            int i6 = i5 % 2;
        }

        public void didFailToRecordClick(String str, CBError.CBClickError cBClickError) {
            bk.this.m169(this, this.f279, m291(View.MeasureSpec.getSize(0) + 39, (ViewConfiguration.getTouchSlop() >> 8) + 672, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 40676)).intern(), str, cBClickError);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? (char) 26 : 'U') != 'U') {
                int i = f274 + 67;
                f275 = i % 128;
                char c = i % 2 == 0 ? 'L' : 'P';
                chartboostDelegate.didFailToRecordClick(str, cBClickError);
                if (c != 'P') {
                    int i2 = 24 / 0;
                }
            }
            int i3 = f275 + 67;
            f274 = i3 % 128;
            int i4 = i3 % 2;
        }

        public void didInitialize() {
            int i = f274 + 27;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(((byte) KeyEvent.getModifierMetaStateMask()) + 33, Color.alpha(0) + 1229, (char) (View.resolveSizeAndState(0, 0, 0) + 2382)).intern(), new Object[0]);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? '^' : (char) 27) != 27) {
                chartboostDelegate.didInitialize();
                int i3 = f274 + 77;
                f275 = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        public void didPauseClickForConfirmation(Activity activity) {
            int i = f275 + 65;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(Color.green(0) + 47, View.MeasureSpec.getMode(0) + 711, (char) View.combineMeasuredStates(0, 0)).intern(), activity);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate == null)) {
                int i3 = f275 + 65;
                f274 = i3 % 128;
                int i4 = i3 % 2;
                try {
                    chartboostDelegate.getClass().getDeclaredMethod(m291(MotionEvent.axisFromString("") + 29, 757 - TextUtils.indexOf((CharSequence) "", '0'), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), Activity.class).invoke(this.f280, activity);
                    return;
                } catch (Throwable unused) {
                }
            }
            int i5 = f274 + 3;
            f275 = i5 % 128;
            if ((i5 % 2 == 0 ? ' ' : ']') != ' ') {
            } else {
                throw null;
            }
        }

        public boolean shouldDisplayInterstitial(String str) {
            int i = f275 + 121;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(43 - TextUtils.lastIndexOf("", '0', 0), 44 - TextUtils.indexOf("", "", 0), (char) TextUtils.indexOf("", "", 0)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate != null)) {
                return false;
            }
            boolean zShouldDisplayInterstitial = chartboostDelegate.shouldDisplayInterstitial(str);
            int i3 = f274 + 103;
            f275 = i3 % 128;
            if ((i3 % 2 == 0 ? (char) 26 : '?') != 26) {
                return zShouldDisplayInterstitial;
            }
            throw null;
        }

        public boolean shouldDisplayMoreApps(String str) {
            int i = f275 + 15;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 39, 447 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (14794 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (!(chartboostDelegate != null)) {
                return false;
            }
            int i3 = f275 + 111;
            f274 = i3 % 128;
            int i4 = i3 % 2;
            return chartboostDelegate.shouldDisplayMoreApps(str);
        }

        public boolean shouldDisplayRewardedVideo(String str) {
            bk.this.m169(this, this.f279, m291(45 - View.MeasureSpec.getMode(0), Color.rgb(0, 0, 0) + 16778002, (char) (21790 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? (char) 31 : 'G') != 'G') {
                int i = f275 + 81;
                f274 = i % 128;
                int i2 = i % 2;
                return chartboostDelegate.shouldDisplayRewardedVideo(str);
            }
            int i3 = f274 + 93;
            f275 = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public boolean shouldRequestInterstitial(String str) {
            bk.this.m169(this, this.f279, m291(44 - (ViewConfiguration.getScrollDefaultDelay() >> 16), View.resolveSize(0, 0), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4859)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if (chartboostDelegate != null) {
                int i = f275 + 107;
                f274 = i % 128;
                int i2 = i % 2;
                return chartboostDelegate.shouldRequestInterstitial(str);
            }
            int i3 = f275 + 79;
            f274 = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            throw null;
        }

        public boolean shouldRequestMoreApps(String str) {
            int i = f275 + 63;
            f274 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291(41 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), ExpandableListView.getPackedPositionType(0L) + 373, (char) ((-1) - ExpandableListView.getPackedPositionChild(0L))).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? '\b' : (char) 2) != '\b') {
                return false;
            }
            int i3 = f274 + 61;
            f275 = i3 % 128;
            if (!(i3 % 2 == 0)) {
                return chartboostDelegate.shouldRequestMoreApps(str);
            }
            chartboostDelegate.shouldRequestMoreApps(str);
            throw null;
        }

        public void willDisplayVideo(String str) {
            int i = f274 + 61;
            f275 = i % 128;
            int i2 = i % 2;
            bk.this.m169(this, this.f279, m291((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35, 1124 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (Drawable.resolveOpacity(0, 0) + 60469)).intern(), str);
            ChartboostDelegate chartboostDelegate = this.f280;
            if ((chartboostDelegate != null ? '_' : ':') == '_') {
                chartboostDelegate.willDisplayVideo(str);
            }
            int i3 = f275 + 103;
            f274 = i3 % 128;
            int i4 = i3 % 2;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final /* synthetic */ Object m292() {
            int i = f275 + 41;
            f274 = i % 128;
            int i2 = i % 2;
            ChartboostDelegate chartboostDelegateM290 = m290();
            int i3 = f275 + 19;
            f274 = i3 % 128;
            if (i3 % 2 == 0) {
                return chartboostDelegateM290;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m277(CBInPlay cBInPlay) {
        int i = f261 + 67;
        f263 = i % 128;
        int i2 = i % 2;
        String strM281 = m281(cBInPlay);
        int i3 = f261 + 13;
        f263 = i3 % 128;
        if ((i3 % 2 == 0 ? '+' : (char) 6) != '+') {
            return strM281;
        }
        int i4 = 97 / 0;
        return strM281;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m282(ChartboostDelegate chartboostDelegate) {
        int i = f261 + 123;
        f263 = i % 128;
        int i2 = i % 2;
        m285(chartboostDelegate);
        int i3 = f263 + 57;
        f261 = i3 % 128;
        if ((i3 % 2 != 0 ? '[' : ',') == ',') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ e m283(bk bkVar, ChartboostDelegate chartboostDelegate, ch chVar) {
        int i = f263 + 45;
        f261 = i % 128;
        int i2 = i % 2;
        e eVarM280 = bkVar.m280(chartboostDelegate, chVar);
        int i3 = f263 + 59;
        f261 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return eVarM280;
        }
        int i4 = 83 / 0;
        return eVarM280;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m287(CBInPlay cBInPlay) {
        int i = f261 + 33;
        f263 = i % 128;
        if (!(i % 2 == 0)) {
            return m289(cBInPlay);
        }
        m289(cBInPlay);
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾒ */
    public final String mo104() {
        int i = f263 + 49;
        f261 = i % 128;
        try {
            if (!(i % 2 != 0)) {
                return Chartboost.getSDKVersion();
            }
            Chartboost.getSDKVersion();
            throw null;
        } catch (Error unused) {
            return m288("馞鸛隣轑蟬", 1997 - AndroidCharacter.getMirror('0')).intern();
        }
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static boolean m270() {
        int i = f261 + 13;
        f263 = i % 128;
        if ((i % 2 == 0 ? 'M' : (char) 5) != 'M') {
            return m272() instanceof e;
        }
        int i2 = 81 / 0;
        return m272() instanceof e;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static boolean m271() {
        int i = f263 + 59;
        f261 = i % 128;
        int i2 = i % 2;
        boolean zIsWebViewEnabled = Chartboost.isWebViewEnabled();
        int i3 = f263 + 45;
        f261 = i3 % 128;
        if ((i3 % 2 != 0 ? '\b' : 'M') != '\b') {
            return zIsWebViewEnabled;
        }
        int i4 = 2 / 0;
        return zIsWebViewEnabled;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static Object m272() {
        int i = f263 + 121;
        f261 = i % 128;
        if (i % 2 != 0) {
            Chartboost.getDelegate();
            throw null;
        }
        com.chartboost.sdk.a delegate = Chartboost.getDelegate();
        int i2 = f263 + 47;
        f261 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 11 : 'T') == 'T') {
            return delegate;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static Object m273() {
        int i = f261 + 25;
        f263 = i % 128;
        int i2 = i % 2;
        com.chartboost.sdk.impl.a aVar = com.chartboost.sdk.g.d;
        int i3 = f263 + 123;
        f261 = i3 % 128;
        int i4 = i3 % 2;
        return aVar;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static /* synthetic */ boolean m274() {
        int i = f261 + 41;
        f263 = i % 128;
        int i2 = i % 2;
        boolean zM271 = m271();
        int i3 = f263 + 77;
        f261 = i3 % 128;
        int i4 = i3 % 2;
        return zM271;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ Object m275() {
        int i = f263 + 87;
        f261 = i % 128;
        int i2 = i % 2;
        Object objM272 = m272();
        int i3 = f263 + 19;
        f261 = i3 % 128;
        int i4 = i3 % 2;
        return objM272;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ Object m276() {
        int i = f261 + R.styleable.AppCompatTheme_windowMinWidthMinor;
        f263 = i % 128;
        if ((i % 2 == 0 ? (char) 29 : '4') != 29) {
            return m273();
        }
        m273();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ boolean m279(bk bkVar) {
        int i = f263 + 111;
        f261 = i % 128;
        int i2 = i % 2;
        boolean zM270 = m270();
        int i3 = f261 + 99;
        f263 = i3 % 128;
        int i4 = i3 % 2;
        return zM270;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m286(bk bkVar, ch chVar) {
        int i = f261 + 65;
        f263 = i % 128;
        boolean z = i % 2 != 0;
        bkVar.m278(chVar);
        if (!z) {
            int i2 = 17 / 0;
        }
        int i3 = f261 + 81;
        f263 = i3 % 128;
        if ((i3 % 2 == 0 ? 'a' : '\f') != '\f') {
            int i4 = 83 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m288(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f264);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final Map<String, bg.b> mo102() {
        HashMap map = new HashMap();
        map.put(m288("駛쑘⋶腃\uef9e䨅ꢳᛗ略폲㸛鲻בּ", (ViewConfiguration.getTouchSlop() >> 8) + 23957).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                bk.m286(bk.this, chVar);
                return null;
            }
        });
        map.put(m284(Color.rgb(0, 0, 0) + 16777237, TextUtils.indexOf("", "", 0, 0) + 220, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1554)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bk.m275();
            }
        });
        map.put(m284((ViewConfiguration.getTouchSlop() >> 8) + 27, Color.argb(0, 0, 0, 0) + 241, (char) KeyEvent.getDeadChar(0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bk.m276();
            }
        });
        map.put(m284(ExpandableListView.getPackedPositionType(0L) + 26, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 268, (char) View.resolveSize(0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bk.m283(bk.this, (ChartboostDelegate) list.get(0), chVar);
            }
        });
        map.put(m288("駛Ṭ隞༈蝄㿬된ⲻ꓂嵮햍䨰쉐竁\uf303殫\ue3dd顾ႛ褯ř", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 34721).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                bk.m282((ChartboostDelegate) list.get(0));
                return null;
            }
        });
        map.put(m284(16 - ExpandableListView.getPackedPositionType(0L), 294 - Color.green(0), (char) Gravity.getAbsoluteGravity(0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return Boolean.valueOf(bk.m274());
            }
        });
        map.put(m288("駏췺ㆲ敁줛㳘悃푝㡹氨폠", 21559 - ExpandableListView.getPackedPositionType(0L)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bk.m277((CBInPlay) list.get(0));
            }
        });
        map.put(m284(10 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 310 - Color.green(0), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 23922)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bk.m287((CBInPlay) list.get(0));
            }
        });
        map.put(m288("駁\ue970碪쯋孀ꪚ㷆赠Თ濊ｲ五", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 28843).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bk.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return Boolean.valueOf(bk.m279(bk.this));
            }
        });
        int i = f263 + 61;
        f261 = i % 128;
        int i2 = i % 2;
        return map;
    }

    public bk(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m278(ch chVar) {
        int i = f263 + 63;
        f261 = i % 128;
        int i2 = i % 2;
        m285(m280((ChartboostDelegate) m272(), chVar));
        int i3 = f263 + 27;
        f261 = i3 % 128;
        if ((i3 % 2 != 0 ? '\n' : '\t') != '\n') {
        } else {
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x0368 */
    /* JADX WARN: Code duplicated, block: B:84:0x02ab */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final Class mo103(String str) {
        byte b = 1;
        switch (str.hashCode()) {
            case -1602236458:
                if ((str.equals(m284(AndroidCharacter.getMirror('0') + 65515, 60 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (20728 - (Process.myPid() >> 22))).intern()) ? 'R' : 'F') == 'R') {
                    int i = f263 + 33;
                    f261 = i % 128;
                    int i2 = i % 2;
                    b = 6;
                } else {
                    b = -1;
                }
                break;
            case -1251618628:
                if (!str.equals(m284(23 - Process.getGidForName(""), 196 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (34957 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))).intern())) {
                    b = -1;
                } else {
                    int i3 = f261 + 113;
                    f263 = i3 % 128;
                    int i4 = i3 % 2;
                    b = 17;
                }
                break;
            case -921117961:
                if (!str.equals(m288("駫㑫싣酆\u2fdc著裋❜\uf5d3聈廍\ued4d믥噆\ue4d2덎䇎᱐\uaace祂", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 44417).intern())) {
                    b = -1;
                }
                break;
            case -869710636:
                if ((str.equals(m284(18 - ExpandableListView.getPackedPositionType(0L), 1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern()) ? 'A' : '[') == '[') {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -513187163:
                if (!str.equals(m284(Gravity.getAbsoluteGravity(0, 0) + 10, TextUtils.getOffsetBefore("", 0) + 18, (char) (45432 - TextUtils.indexOf((CharSequence) "", '0'))).intern())) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -416101408:
                if (str.equals(m284((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 25, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 88, (char) (View.getDefaultSize(0, 0) + 3254)).intern())) {
                    int i5 = f263 + 107;
                    f261 = i5 % 128;
                    b = i5 % 2 == 0 ? (byte) 7 : (byte) 27;
                } else {
                    b = -1;
                }
                break;
            case -371244199:
                if (!str.equals(m284(11 - Drawable.resolveOpacity(0, 0), Color.rgb(0, 0, 0) + 16777252, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 39432)).intern())) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case -352872024:
                if (!str.equals(m288("駩ꕉ\ue0e1ⱆ毐띝\uf2d4㹪緣륮", Color.green(0) + 15493).intern())) {
                    b = -1;
                } else {
                    int i6 = f261 + 65;
                    f263 = i6 % 128;
                    b = i6 % 2 != 0 ? (byte) 12 : (byte) 70;
                }
                break;
            case -305846637:
                if ((str.equals(m284(15 - Process.getGidForName(""), 180 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (10540 - (ViewConfiguration.getKeyRepeatDelay() >> 16))).intern()) ? (byte) 1 : (byte) 0) == 0) {
                    b = -1;
                } else {
                    b = 15;
                }
                break;
            case -221039695:
                if (!str.equals(m288("駡匫ఆ金뉮潺塒ᖺ캴뮔璋⇫\u1af7ퟀ脲稧㜚\ue074\udd61陔", 51949 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                    b = -1;
                } else {
                    int i7 = f263 + 9;
                    f261 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 14;
                }
                break;
            case -174936018:
                if (!str.equals(m284(Gravity.getAbsoluteGravity(0, 0) + 8, 172 - TextUtils.indexOf("", "", 0, 0), (char) (View.MeasureSpec.getMode(0) + 21598)).intern())) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case 2115:
                if (!str.equals(m288("駩敹", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 64693).intern())) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case 296803428:
                if (!str.equals(m288("駬\ue950磹졶宅ꬎ㪽訶ᵂ泝ﱧ俒\udf00⺶븧ƻ郔\ue06b珻쌈劗", Color.rgb(0, 0, 0) + 16806033).intern())) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case 544981520:
                if (!str.equals(m288("駋솒⥯酹\uf89f\u2069蠷\uf389孴茷\uea95剠먧\ue58d䴠딠Ნ䑦걼ទ罥Ꜵຑ瘥\ude13㦧慃줲ゔ须쀻⮐鍻הּ⊍詙\uf21d嶂蕂\ued32咖뱜\ue42e侖", (ViewConfiguration.getFadingEdgeLength() >> 16) + 22613).intern())) {
                    b = -1;
                } else {
                    int i9 = f261 + 57;
                    f263 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 18;
                }
                break;
            case 604162924:
                if (!str.equals(m284(45 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 114 - (Process.myTid() >> 22), (char) TextUtils.getTrimmedLength("")).intern())) {
                    b = -1;
                } else {
                    int i11 = f261 + 29;
                    f263 = i11 % 128;
                    b = (i11 % 2 == 0 ? (char) 14 : '(') == 14 ? (byte) 30 : (byte) 8;
                }
                break;
            case 650412337:
                if (!str.equals(m284(AndroidCharacter.getMirror('0') - '\"', (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 46, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 63218)).intern())) {
                    b = -1;
                } else {
                    int i12 = f261 + 57;
                    f263 = i12 % 128;
                    int i13 = i12 % 2;
                    b = 5;
                }
                break;
            case 753858215:
                if ((str.equals(m288("駻䞫┧ʿ\ue000솸꼃貅橼䯥⥯ᛖ\uf457", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 56952).intern()) ? ' ' : '4') == '4') {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case 769047372:
                if (!str.equals(m284(12 - (Process.myPid() >> 22), 159 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (ImageFormat.getBitsPerPixel(0) + 38430)).intern())) {
                    b = -1;
                } else {
                    int i14 = f263 + 79;
                    f261 = i14 % 128;
                    b = (i14 % 2 == 0 ? (byte) 0 : (byte) 1) == 0 ? (byte) 10 : (byte) 45;
                }
                break;
            case 1443881784:
                if (!str.equals(m284(8 - KeyEvent.getDeadChar(0, 0), 27 - ExpandableListView.getPackedPositionChild(0L), (char) (9680 - View.getDefaultSize(0, 0))).intern())) {
                    b = -1;
                } else {
                    int i15 = f263 + 45;
                    f261 = i15 % 128;
                    if (i15 % 2 == 0) {
                        b = 3;
                    } else {
                        b = 2;
                    }
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return ChartboostActivity.class;
            case 1:
                return CBImpressionActivity.class;
            case 2:
                return Chartboost.class;
            case 3:
                return CBInPlay.class;
            case 4:
                return Chartboost.CBMediation.class;
            case 5:
                return MediationModel.class;
            case 6:
                return e.class;
            case 7:
            case 8:
                return com.chartboost.sdk.legacy.CBImpressionActivity.class;
            case 9:
                return Ad.class;
            case 10:
                return Interstitial.class;
            case 11:
                return Rewarded.class;
            case 12:
                return AdCallback.class;
            case 13:
                return DismissibleAdCallback.class;
            case 14:
                return InterstitialCallback.class;
            case 15:
                return RewardedCallback.class;
            case 16:
                return StartCallback.class;
            case 17:
            case 18:
                return com.chartboost.sdk.view.CBImpressionActivity.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m289(CBInPlay cBInPlay) {
        int i = f263 + 45;
        f261 = i % 128;
        int i2 = i % 2;
        String appName = cBInPlay.getAppName();
        int i3 = f263 + 93;
        f261 = i3 % 128;
        if (i3 % 2 == 0) {
            return appName;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private e m280(ChartboostDelegate chartboostDelegate, ch chVar) {
        e eVar = new e(chartboostDelegate, chVar);
        int i = f263 + 59;
        f261 = i % 128;
        if ((i % 2 != 0 ? (char) 31 : 'J') != 31) {
            return eVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m281(CBInPlay cBInPlay) {
        int i = f261 + 115;
        f263 = i % 128;
        int i2 = i % 2;
        String location = cBInPlay.getLocation();
        int i3 = f261 + 117;
        f263 = i3 % 128;
        int i4 = i3 % 2;
        return location;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m285(ChartboostDelegate chartboostDelegate) {
        int i = f263 + 47;
        f261 = i % 128;
        int i2 = i % 2;
        Chartboost.setDelegate(chartboostDelegate);
        int i3 = f263 + 53;
        f261 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m284(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f262[i2 + i3]) ^ (((long) i3) * f260)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }
}
