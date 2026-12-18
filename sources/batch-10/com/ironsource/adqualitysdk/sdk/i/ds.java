package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ds {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f320 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f321 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char[] f322;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static long f323;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Map<ee, ee> f324;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Map<fq, fq> f325;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f326;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private int f327 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f328;

    public interface e<T> {
        /* JADX INFO: renamed from: ﾇ */
        T mo306(List<dy> list);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0093 */
    /* JADX WARN: Code duplicated, block: B:54:0x0144 */
    /* JADX WARN: Code duplicated, block: B:57:0x0163 */
    /* JADX WARN: Code duplicated, block: B:62:0x0194 */
    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private ee m265(List<dy> list) {
        byte b;
        byte b2;
        try {
            dy dyVarM264 = m264(list);
            dm dmVar = dm.ﾇ(this.f326, dyVarM264.ﻛ());
            if (dyVarM264.ﭸ()) {
                String str = dyVarM264.ﾒ();
                String str2 = m264(list).ﾒ();
                int iHashCode = str2.hashCode();
                if (iHashCode == 40) {
                    if ((str2.equals(m297(Drawable.resolveOpacity(0, 0) + 1, (ViewConfiguration.getWindowTouchSlop() >> 8) + 110, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)))).intern()) ? ';' : 'D') != 'D') {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                } else if (iHashCode == 61 && str2.equals(m297((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, 789 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (54635 - (ViewConfiguration.getLongPressTimeout() >> 16))).intern())) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
                if (b2 == 0) {
                    return m281(new dx((el) m281(new el(str, dmVar)), m304(list), dmVar));
                }
                if (b2 == 1) {
                    return m281(new eb(str, m285(list, m297(1 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 151 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (57091 - (ViewConfiguration.getMaximumFlingVelocity() >> 16))).intern()), dmVar));
                }
                this.f327--;
                return m281(new el(str, dmVar));
            }
            if (dyVarM264.ﾇ()) {
                return m295(dyVarM264);
            }
            if (dyVarM264.ﱟ()) {
                return m281(new dz(dyVarM264.ﾒ(), dmVar));
            }
            if (dyVarM264.ﮉ()) {
                return m290(dyVarM264, list);
            }
            if (!dyVarM264.ﱡ()) {
                StringBuilder sb = new StringBuilder();
                sb.append(m297(17 - (Process.myTid() >> 22), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 831, (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 34816)).intern());
                sb.append(dyVarM264);
                m288(sb.toString());
                return null;
            }
            int i = f320 + 119;
            f321 = i % 128;
            if (i % 2 == 0) {
                dyVarM264.ﾒ().hashCode();
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            String str3 = dyVarM264.ﾒ();
            int iHashCode2 = str3.hashCode();
            if (iHashCode2 != 33) {
                if (iHashCode2 == 40) {
                    if (!(str3.equals(m297(-TextUtils.lastIndexOf("", '0', 0, 0), 110 - TextUtils.getTrimmedLength(""), (char) KeyEvent.keyCodeFromString("")).intern()))) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                } else if (iHashCode2 != 45) {
                    if (iHashCode2 != 91) {
                        if (iHashCode2 == 123 && str3.equals(m297(View.MeasureSpec.getMode(0) + 1, ExpandableListView.getPackedPositionGroup(0L), (char) ExpandableListView.getPackedPositionGroup(0L)).intern())) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                    } else if (str3.equals(m297((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 788, (char) (24787 - TextUtils.getTrimmedLength(""))).intern())) {
                        int i2 = f320 + 99;
                        f321 = i2 % 128;
                        if (i2 % 2 == 0) {
                            b = 0;
                        } else {
                            b = 1;
                        }
                    } else {
                        b = -1;
                    }
                } else if (str3.equals(m297(TextUtils.indexOf("", "", 0) + 1, 781 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (12675 - ((Process.getThreadPriority(0) + 20) >> 6))).intern())) {
                    b = 4;
                } else {
                    b = -1;
                }
            } else if (str3.equals(m297(View.MeasureSpec.getMode(0) + 1, 791 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 25771)).intern())) {
                int i3 = f321 + 37;
                f320 = i3 % 128;
                if ((i3 % 2 != 0 ? (char) 18 : (char) 17) != 17) {
                    b = 2;
                } else {
                    b = 3;
                }
            } else {
                b = -1;
            }
            if (b == 0) {
                ee eeVarM281 = m281(new ei(m304(list), dmVar));
                m303(list, m297((ViewConfiguration.getScrollBarSize() >> 8) + 1, 152 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (57091 - (Process.myTid() >> 22))).intern(), eeVarM281, m297((ViewConfiguration.getKeyRepeatDelay() >> 16) + 19, View.MeasureSpec.makeMeasureSpec(0, 0) + 792, (char) (16661 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).intern());
                return eeVarM281;
            }
            if (b == 1) {
                return m281(new dv(m285(list, m297(1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 812 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 10415)).intern()), dmVar));
            }
            if (b == 2) {
                return m281(new ec(m269(list), dmVar));
            }
            if (b == 3) {
                return m281(new fc(m267(list), dmVar));
            }
            if (b == 4) {
                return m281(new eu(m281(new fg(0, dmVar)), m265(list), dmVar));
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m297(ExpandableListView.getPackedPositionChild(0L) + 21, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 812, (char) (KeyEvent.keyCodeFromString("") + 47819)).intern());
            sb2.append(dyVarM264.ﾒ());
            m288(sb2.toString());
            return null;
        } catch (Exception e2) {
            m302(m297(16 - (ViewConfiguration.getTouchSlop() >> 8), 849 - (ViewConfiguration.getTouchSlop() >> 8), (char) (5909 - AndroidCharacter.getMirror('0'))).intern(), e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private fq m275(List<dy> list) {
        m289(list, m297(1 - Color.green(0), 110 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (TextUtils.lastIndexOf("", '0', 0) + 1)).intern(), m297((ViewConfiguration.getDoubleTapTimeout() >> 16) + 43, 310 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern());
        ee eeVarM304 = m304(list);
        m289(list, m297(1 - (KeyEvent.getMaxKeyCode() >> 16), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 150, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 57091)).intern(), m297(47 - TextUtils.indexOf("", ""), 353 - (KeyEvent.getMaxKeyCode() >> 16), (char) (TextUtils.indexOf("", "", 0) + 11368)).intern());
        fq fqVarM299 = m299(new fu(eeVarM304, m300(list)));
        int i = f320 + 77;
        f321 = i % 128;
        if (i % 2 != 0) {
            return fqVarM299;
        }
        int i2 = 72 / 0;
        return fqVarM299;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private fq m278(List<dy> list) {
        m289(list, m297(1 - View.resolveSize(0, 0), (-1) - TextUtils.lastIndexOf("", '0'), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1)).intern(), m297(Color.red(0) + 44, 401 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 38819)).intern());
        fk fkVarM274 = m274(list);
        m289(list, m297(5 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 444, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), m297((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 53, 449 - (Process.myTid() >> 22), (char) ((-1) - Process.getGidForName(""))).intern());
        m289(list, m297(1 - KeyEvent.getDeadChar(0, 0), 111 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), m297(41 - View.getDefaultSize(0, 0), ((byte) KeyEvent.getModifierMetaStateMask()) + 503, (char) (48436 - (ViewConfiguration.getTapTimeout() >> 16))).intern());
        dy dyVarM264 = m264(list);
        m287(dyVarM264, dy.e.ﻛ, fkVarM274, m297(27 - (ViewConfiguration.getFadingEdgeLength() >> 16), 543 - View.MeasureSpec.getSize(0), (char) (TextUtils.indexOf("", "") + 20739)).intern());
        el elVar = (el) m281(new el(dyVarM264.ﾒ(), dm.ﾇ(this.f326, dyVarM264.ﻛ())));
        m289(list, m297(-TextUtils.indexOf((CharSequence) "", '0', 0), 151 - Drawable.resolveOpacity(0, 0), (char) (Drawable.resolveOpacity(0, 0) + 57091)).intern(), m297(39 - View.combineMeasuredStates(0, 0), 570 - ExpandableListView.getPackedPositionGroup(0L), (char) (TextUtils.indexOf((CharSequence) "", '0') + 49123)).intern());
        m289(list, m297(1 - TextUtils.getOffsetAfter("", 0), ViewConfiguration.getMaximumFlingVelocity() >> 16, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0))).intern(), m297(TextUtils.getOffsetBefore("", 0) + 46, 610 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (2036 - TextUtils.lastIndexOf("", '0', 0))).intern());
        fq fqVarM299 = m299(new fv(fkVarM274, m274(list), elVar));
        int i = f320 + 47;
        f321 = i % 128;
        if ((i % 2 == 0 ? '(' : '&') == '&') {
            return fqVarM299;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ ee m280(ds dsVar, List list) {
        int i = f321 + 9;
        f320 = i % 128;
        if (!(i % 2 == 0)) {
            dsVar.m265(list);
            throw null;
        }
        ee eeVarM265 = dsVar.m265(list);
        int i2 = f321 + 57;
        f320 = i2 % 128;
        int i3 = i2 % 2;
        return eeVarM265;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private fq m284(List<dy> list) {
        m289(list, m297(AndroidCharacter.getMirror('0') - '/', (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 110, (char) TextUtils.indexOf("", "")).intern(), m297((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 40, TextUtils.getOffsetAfter("", 0) + 111, (char) (52479 - TextUtils.getCapsMode("", 0, 0))).intern());
        ee eeVarM304 = m304(list);
        m303(list, m297(1 - TextUtils.getTrimmedLength(""), 151 - KeyEvent.getDeadChar(0, 0), (char) (57090 - TextUtils.indexOf((CharSequence) "", '0'))).intern(), eeVarM304, m297(TextUtils.lastIndexOf("", '0', 0) + 45, TextUtils.indexOf("", "", 0, 0) + 152, (char) (TextUtils.lastIndexOf("", '0') + 50358)).intern());
        fq fqVarM300 = m300(list);
        fq fqVarM301 = null;
        if (m262(list)) {
            int i = f321 + 19;
            f320 = i % 128;
            if ((i % 2 != 0 ? 'B' : 'N') == 'N' ? m263(list).ﻐ(m297(View.resolveSizeAndState(0, 0, 0) + 4, 195 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (20275 - (ViewConfiguration.getScrollDefaultDelay() >> 16))).intern()) : m263(list).ﻐ(m297(5 % View.resolveSizeAndState(0, 1, 1), 31964 << (ExpandableListView.getPackedPositionForChild(1, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(1, 0) == 0L ? 0 : -1)), (char) ((ViewConfiguration.getScrollDefaultDelay() % 0) + 12869)).intern())) {
                this.f327++;
                fqVarM301 = m300(list);
                int i2 = f321 + 121;
                f320 = i2 % 128;
                int i3 = i2 % 2;
            }
        }
        return m299(new fp(eeVarM304, fqVarM300, fqVarM301));
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m293(ds dsVar, String str) {
        int i = f320 + 27;
        f321 = i % 128;
        boolean z = i % 2 != 0;
        dsVar.m288(str);
        if (!z) {
            throw null;
        }
        int i2 = f321 + 81;
        f320 = i2 % 128;
        if (i2 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Pair m294(ds dsVar, List list) {
        int i = f320 + 29;
        f321 = i % 128;
        int i2 = i % 2;
        Pair<String, ee> pairM266 = dsVar.m266(list);
        int i3 = f320 + 67;
        f321 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        return pairM266;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m298() {
        char[] cArr = new char[1307];
        ByteBuffer.wrap("\u0000{\u0000m\"«Eèh\u0002\u008bW®bÐôóÀ\u0016\u001f9Z\\u~ú¡ÛÄ\u001eç+\ng,\u008cOÊr\\\u0095(¸}ÚÆýÕ ¢C3fq\u0088\u0081«ÊÎçñ#\u0014J6\u0096Yà|ý\u009f(ÂKä\u008c\u0007£*ùM\u0007p^\u0092\u008a\u0000;\u0000i\"¨\u0000f\"¡EîB>`ï\u0007¼*OÉ\u0014\u009eV¼\u008fÛÌö;\u0015n0L\u0000b\"¼Eùh\u000b\u008bS\u0000c\"¡Eòh\u001e\u008bQ®hÐ¡óÇ\na(©Oðã\u0096ÁO¦\u000e¾´\u009c~û6ÖÀ5\u0088\u0010±njM[¨\u008e\u0087ÜâòÀ#\u001f\u0010zÛY½´®\u0092Wñ\u0013Ì\u0085+ü\u0006§d\u001fC\u001e\u009e/ýèØ³6P\u0015\u000ep4Oáª\u0089\u0000(Ì\u0096îW\u0089C¤æG³b\u0098\u001c_?8Úâõ¤\u0090\u009d²Qmw\bú+ÓÆ\u0082àj\u0083=¾çY\u0095t\u0085\u0016|1kì\u001b\u008fÀª\u008dD\u007fg*\u0002\u0000=ÌØ¿ú-\u0095]°\bS\u0083\u000e´('Ë\u001eæC\u0081ºß*ÄÜæ\u001d\u0081\t¬¬OùjÒ\u0014\u00157rÒ¨ýî\u0098×º\u001be=\u0000 #\u009eÎÉè1\u008br¶½Q\u0096|Â\u001e=9!äD\u0087\u008d¢ÄL,oc\nY5ÃÐóò\"\u009dU¸R[\u0087\u0006ì $Ã\u0017îD\u0089÷´¢VcqP\u001c\bOVm\u0091\nÜ'<\u0000f\"¡EîhJ\u008bK®rÐµóÖ\u0016\u00159S\\i~´¡ÜÄVç7\nz,\u008fOÛr\u0010\u0095.¸8Ú\u0084ýÑ ¢C6fq\u0088\u0080«ÖÎçñ!\u0014A6\u0096Yà|ì\u009f%Â\nä\u0099\u0007æ*³MJp\u0017\u0094Æ¶\u0001ÑNüê\u001fû:ÉD\u001agf\u0082¹\u00adêÈÅê\u00155fPös\u0097\u009eÚ¸/Û{æ°\u0001\u008e,\u0098N#iz´F×ÐòÉ\u001c%?nZ@eÖ\u0080£¢iÍGÇÂå\u0013\u0082E¯®LúiÅ\u0017\u00184cÑýþö\u009bÙ¹\u0007fw\u0003¾ \u009aÍÌë$\u0088lµ¿RÇ\u007fÆ\u001d#:vçZ\u0084\u0091¡×Oalr\tK6\u009fÓ©ñ(\u009e\u0004»WX\u0099\u0005§\u0000w\"¦Eõh\u0006\u008b]®&Ð§óÖ\u0016\u00119J\\i~·¡ÍÄ\u0018ç0\n2,\u0093OÆr\u0013\u0095?¸tÚ\u0082ý\u0094 àC5f>\u0088\u008a«ÕÎäñ:\u0014K6\u0085Y¥|ê\u009f|ÂHä\u0081\u0007æ*õMBp\u0017\u0092Öµë,\u001f\u000eÎi\u009dDn§5\u0082NüÏß¾:y\u0015\"p\u0001Rß\u008d¥èpËX&Z\u0000ëc©^z¹F\u0094\u0019öúÑµ\f\u0085oVJV¤÷\u0087ºâ\u008fÝK8 \u001aþu\u0088P\u0084³QîbÈù+À\u0006\u008fac\\<¾ó\u0099\u0084ôÕ×(2wmK\u0097×µ\u001fÒFÿé\u001cè9ÑG\u0016du\u0081¶®ðËÊé\u00176\u007fSõp\u008a\u009dÄ»0Øyåÿ\u0002\u008b/ÞMejt·NÔ\u009eñÍ\u001f <lYEf\u0091\u0083§¡yÎ\nëC\b\u008cUàs?\u0090\u0000½\u0017Úæçè\u0005 \"HO\u0010\u0000c\"¯Eèh\t\u008bP\u0000t\"¼EåhJ\u008bK®rÐµóÖ\u0016\u00159S\\i~´¡ÜÄVç7\nz,\u008fOÛr\u0010\u0095.¸8Ú\u0084ýÑ ¢C6fq\u0088\u0080«ÖÎçñ!\u0014A6\u0096Yà|ì\u009f%Â\nä\u0099\u0007æ*÷M\u0003pD\u0092\u009dµ¤Øºû\u001b\u001eBAec¦\u0086Å©\u0003ÌYïd\u0011¬½W\u009f\u009bøÜÕ=6d\u0013\u0012m\u008bNó«=\u0084}áWÃ\u009c\u001cøybZ\u0003·N\u0091»òïÏ$(\u001a\u0005\fg°@å\u009d\u0096þ\u0002ÛE5´\u0016âsÓL\u0015©u\u008b¢äÔÁØ\"\u0011\u007f>Y\u00adºÒ\u0097\u0087ð~Í#Qns¤\u0014ì9\u001aÚRÿk\u0081°¢\u0081G\u0010h\\\r{/ºðÃ\u0095U¶1[p}\u0091\u001eÄ#\u001eÄ+éw\u008b\u0080¬\u0097qï\u001227pÙ\u008a¿\u0081\u009dMú\n×ë4²\u0011ÄoFL!©à\u0086½ã\u0083Á\u0018\u001e9{üXÉµ\u0085\u0093nð(Í¾*Ê\u0007\u009fe$B0\u009f\u000füÞÙ\u00907a\u0014/q\u000fNÐ«æ\u0089ræ[ÃL ß}è[=¸\r\u0095Q\u0007\u0096%ZB\u001doü\u008c¥©Ó×Rô#\u0011ä>¿[\u009cyB¦8ÃíàÅ\rÇ+xH.uú\u0092Ë¿ÍÝqú$'WDÆa\u0084\u008ft¬?É\u0012öÖ\u0013¿1c^\u0015{S\u0098ÀÅ±ã~\u0000Z-\u0005Jòwå\u0095,²Bß\u0012üº\u0019ê\u0000r\"«Eèh\u001f\u008bJ®hÐôóÑ\u0016\u00049_\\x~¿¡ÅÄ\u0013ç*\nf,ÀOÝr\u0014\u0095%¸mÚ\u008aýÐ ¢C5fp\u0088\u0088«\u009aÎÿñ?\u0014P6\u009aYà|©\u009fgÂ\rA\u001dcÃ\u0004\u0086)tÊ,ïY\u0091Ø²©Wnx5\u001d\u0016?Èà²\u0085g¦OKMmì\u000e¹3lÔ@ù\u000b\u009bý¼ëa\u0098\u0002A'\u0005É³ê²\u008f\u009e°]U3w\u00ad\u0018\u0098=ÊÞ\u0004îÓÌ\u0011«B\u0086®eá@Ø>\u0011\u001dwøà×ý²È\u0090\u000bOl*£\t\u0099äÇÂ>¡j\u009cì{\u0089VÀ49\u0013qÎ^\u00ad\u0084\u0088\u008ef9Ed \\\u001fÆúãØ+·\u0004\u0092VqÌ,½\nséQ\u0000}\u0000&\"è\u0000|\"²\u0000/\"á\u0000!\"óI]D?R\u0001pÎo\u0002MÏ\u0018Ü1®\u0000+\"å\u0000-\"ã\u0000*ý³\u0000%Ãô`\u0088ÕVd\u008aAxc²\u0004ú)\fÊDï}\u0091¦²\u0097W\u0006xG\u001dv?¼àÔ\u0085\r¦6K'mÒ\u000e\u00923N(óº\u009e\u0098kÿ2ÒÙ1\u0083\u0014¨j|I\u001d¬Þ\u0083\u0091æçÄ~\u001b\u0013~Ø]ý°¸\u0096_õ\nÈÅ/¡\u0088Uª Íùà\u0012\u0003H&cX·{Ö\u009e\u0015±ZÔ,ö®)ÇL\u001do!\u0082|¤À\u0016¦4JS\f~è\u009dµ¸\u0097Æ\u0011å\"\u0000í/¸J\u008chO·9ÒúñÎ\u001c\u0099\u0000E\"¶Eìh\u000f\u008b[®rÐ±óÆ\u0016P9W\\h~¿¡ÆÄ\u0002ç-\nt,\u0089OËr\u000e\u0095j¸zÚ\u0093ýÀ ¢C7fq\u0088\u0098«\u009a\u0000r\"«Eúh\u0006\u008b]®eÐ óË\u0016\u001f9P\\,~¹¡ÄÄ\u0017ç7\na,ÀOÀr\u001d\u0095'¸}Ú\u0095ý\u0094 ñC8fq\u0088\u0099«ÖÎìñv\u0014F6\u0097Yà|è\u009f3ÂFä\u0094\u0007©*ãM\u0007pT\u0092Þµ®ØãûH\u001e_Ajc¤\u0086Ï©\rÌ]ï~\u0011±4ÉW\u001azb\u009d7¿öâ\u0082\u0005T(fK?mÃÅ\u008cçD\u0080\u0001\u00adæN¤k\u008b\u0015B6-Óûüá\u0099\u0080»Md8\u0001ü\"×Ï\u0089é?\u008a3·æP\u0095}\u0084\u001fu8$å\u000e\u0086Ê£\u0085M3n2\u000b\u001e4ÝÑ³ó-\u009c\u0018¹,Z\u0084\u0000n\"»Eðh\u0006Ã^á\u0096\u0086Á«\"Hg\u0000s\"»Eìh\u000f\u008bJ®&Ð§óÊ\u0016\u001f9K\\`~¾¡\u0088Ä\u0014ç!\n2,\u0086OÁr\u0010\u0095&¸wÚ\u0091ýÑ æCpf|\u0088\u0095«\u009aÎéñv\u0014I6\u0097Y´|æ\u009f3ÂNäØ\u0007¯*úM\u0014p_\u0092\u009dµ\u00adØîû\u0001\u001eYAj\u0000E\"¶Eìh\u000f\u008b[®rÐ±óÆ\u0016P9m\\x~¨¡ÁÄ\u0018ç#\n2,\u0082OÛr\b\u0095j¸\u007fÚ\u0089ýÀ ¢©\u0001ÚÄø\u0013\u009f]²ªQ¶tÃ\n\u001f)uÌþãã\u0086Ê¤\u001b{s\u001e´=\u008eÐ\u009cö,\u0095e¨òO\u0082bÙ\u0000$'vúC\u0099\u0089¼ÕR&q4\u0014D+\u0081Îªì=\u0083N¦VE\u0093\u0018è>#Ý\rð\u001a\u0097\u00adªøH$o\u0007\u0002F!æÄ¿\u009b\u0090¹[\u001f6C4aÿ\u0006·+FÈ@í-\u0093ä°\u0095U]z\n\u001f0=¢â\u0095\u0087@¤xIjoÏ\f\u009f1PÖzû`\u0099\u0099\u0000'ñrÓ\u0087´Þ\u00995zo_D!\u0090\u0002ñç2È}\u00ad\u000b\u008f\u0098Pá55\u0016CûZÝ¡¾©\u0083/d\u0002IT+¤\fýÑÖ\u0000E\"¶Eÿh\u000f\u008bH®rÐ½óÍ\u0016\u001e9\u001e\\{~²¡ÁÄ\u001aç!\n2,\u0087OËr\b\u0095>¸qÚ\u0088ýÓ ¢C>f{\u0088\u0094«ÎÎ¨ñ\"\u0014K6\u0099Y¥|à\u009fb½\u0091ÚØ÷(\u0014o1UO\u009alê\u00899¦9Ã\\á\u0095>æ[=x\u0006\u0095\u0015³·Ðìí>\n\u0006'VE¯bô¿\u0085Ü\u0016ùM\u0017ë4óQÊn\t\u008bw©õÆ\u0093ãÆ\u0000\u0010]h{±\u0097\u0013µ\u009cÒÉÿ-\u001cn9GGÇLmn\u009e\tÄ$'ÇsâZ\u009c\u0099¿îZx\u0000 \"¬Eéh\u001e\u008b\u0018®tÐ±óÁ\u0016\u00159W\\z~¿¡ÌÄV\u0000 \"ãE¼\u0000P\"¯Eîh\u0019\u008b]®tÐû=\u0001\u001fþx¿UH¶\u0000\u00939íâÎÓ+G\u0004\u000ea4Cç\u009c\u009cùCÚ57'\u0011Är\u009aO\r¨o\u0085&ç\u0097À\u0080\u001d¡~s[ µÏ\u0096\u0098".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1307);
        f322 = cArr;
        f323 = -7701051313826553138L;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static fq m299(fq fqVar) {
        int i = f321 + 51;
        f320 = i % 128;
        int i2 = i % 2;
        fq fqVar2 = f325.get(fqVar);
        if ((fqVar2 == null ? 'U' : (char) 4) != 4) {
            int i3 = f320 + 75;
            f321 = i3 % 128;
            if ((i3 % 2 == 0 ? 'A' : (char) 22) == 'A') {
                f325.put(fqVar, fqVar);
                throw null;
            }
            f325.put(fqVar, fqVar);
        } else {
            fqVar = fqVar2;
        }
        int i4 = f321 + 99;
        f320 = i4 % 128;
        int i5 = i4 % 2;
        return fqVar;
    }

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    private boolean m262(List<dy> list) {
        if (this.f327 < list.size()) {
            int i = f320 + 83;
            f321 = i % 128;
            if (i % 2 != 0) {
                return true;
            }
            throw null;
        }
        int i2 = f320 + 99;
        f321 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return false;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0029, code lost:
    
        if ((m262(r7)) != true) goto L33;
     */
    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ironsource.adqualitysdk.sdk.i.dy m263(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r7) {
        /*
            r6 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.ds.f321
            int r0 = r0 + 93
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ds.f320 = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = r2
        L11:
            r3 = 0
            if (r0 == 0) goto L1f
            boolean r0 = r6.m262(r7)     // Catch: java.lang.Exception -> L50
            if (r0 == 0) goto L1b
            goto L1c
        L1b:
            r1 = r2
        L1c:
            if (r1 == 0) goto L2c
            goto L75
        L1f:
            boolean r0 = r6.m262(r7)     // Catch: java.lang.Exception -> L50
            r4 = 30
            int r4 = r4 / r1
            if (r0 == 0) goto L29
            r1 = r2
        L29:
            if (r1 == r2) goto L2c
            goto L75
        L2c:
            int r0 = com.ironsource.adqualitysdk.sdk.i.ds.f321
            int r0 = r0 + 7
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ds.f320 = r1
            int r0 = r0 % 2
            int r0 = r6.f327     // Catch: java.lang.Exception -> L50
            java.lang.Object r7 = r7.get(r0)     // Catch: java.lang.Exception -> L50
            com.ironsource.adqualitysdk.sdk.i.dy r7 = (com.ironsource.adqualitysdk.sdk.i.dy) r7     // Catch: java.lang.Exception -> L50
            int r0 = com.ironsource.adqualitysdk.sdk.i.ds.f321
            int r0 = r0 + 107
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ds.f320 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L4b
            return r7
        L4b:
            throw r3     // Catch: java.lang.Throwable -> L4c
        L4c:
            r7 = move-exception
            throw r7
        L4e:
            r7 = move-exception
            throw r7
        L50:
            r7 = move-exception
            java.lang.String r0 = ""
            int r1 = android.os.Process.getGidForName(r0)
            int r1 = r1 + 38
            r2 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r0, r2)
            int r4 = 1201 - r4
            r5 = 40744(0x9f28, float:5.7095E-41)
            int r0 = android.text.TextUtils.lastIndexOf(r0, r2)
            int r0 = r0 + r5
            char r0 = (char) r0
            java.lang.String r0 = m297(r1, r4, r0)
            java.lang.String r0 = r0.intern()
            r6.m302(r0, r7)
        L75:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m263(java.util.List):com.ironsource.adqualitysdk.sdk.i.dy");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        if (m262(r10) != false) goto L20;
     */
    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ironsource.adqualitysdk.sdk.i.dy m264(java.util.List<com.ironsource.adqualitysdk.sdk.i.dy> r10) {
        /*
            r9 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.ds.f321
            int r0 = r0 + 63
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ds.f320 = r1
            int r0 = r0 % 2
            r1 = 98
            if (r0 == 0) goto L10
            r0 = r1
            goto L12
        L10:
            r0 = 81
        L12:
            r2 = 0
            r3 = 1
            r4 = 0
            if (r0 == r1) goto L25
            boolean r0 = r9.m262(r10)     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L1f
            r0 = r3
            goto L20
        L1f:
            r0 = r4
        L20:
            if (r0 == r3) goto L2e
            goto L3b
        L23:
            r10 = move-exception
            goto L66
        L25:
            boolean r0 = r9.m262(r10)     // Catch: java.lang.Exception -> L23
            r1 = 50
            int r1 = r1 / r4
            if (r0 == 0) goto L3b
        L2e:
            int r0 = r9.f327     // Catch: java.lang.Exception -> L23
            int r1 = r0 + 1
            r9.f327 = r1     // Catch: java.lang.Exception -> L23
            java.lang.Object r10 = r10.get(r0)     // Catch: java.lang.Exception -> L23
            com.ironsource.adqualitysdk.sdk.i.dy r10 = (com.ironsource.adqualitysdk.sdk.i.dy) r10     // Catch: java.lang.Exception -> L23
            return r10
        L3b:
            r10 = 16777240(0x1000018, float:2.3509954E-38)
            int r0 = android.graphics.Color.rgb(r4, r4, r4)     // Catch: java.lang.Exception -> L23
            int r0 = r0 + r10
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L23
            r7 = 0
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r10 = 1145 - r10
            r1 = 61735(0xf127, float:8.6509E-41)
            int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch: java.lang.Exception -> L23
            int r5 = r5 >> 16
            int r1 = r1 - r5
            char r1 = (char) r1     // Catch: java.lang.Exception -> L23
            java.lang.String r10 = m297(r0, r10, r1)     // Catch: java.lang.Exception -> L23
            java.lang.String r10 = r10.intern()     // Catch: java.lang.Exception -> L23
            r9.m302(r10, r2)     // Catch: java.lang.Exception -> L23
            goto L8b
        L64:
            r10 = move-exception
            throw r10
        L66:
            r0 = 0
            float r1 = android.graphics.PointF.length(r0, r0)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            int r1 = 34 - r1
            int r5 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r5 = r5 >> 16
            int r5 = 1168 - r5
            float r6 = android.media.AudioTrack.getMaxVolume()
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            int r0 = r0 + (-1)
            char r0 = (char) r0
            java.lang.String r0 = m297(r1, r5, r0)
            java.lang.String r0 = r0.intern()
            r9.m302(r0, r10)
        L8b:
            int r10 = com.ironsource.adqualitysdk.sdk.i.ds.f320
            int r10 = r10 + 3
            int r0 = r10 % 128
            com.ironsource.adqualitysdk.sdk.i.ds.f321 = r0
            int r10 = r10 % 2
            if (r10 != 0) goto L98
            r4 = r3
        L98:
            if (r4 == r3) goto L9b
            return r2
        L9b:
            throw r2     // Catch: java.lang.Throwable -> L9c
        L9c:
            r10 = move-exception
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ds.m264(java.util.List):com.ironsource.adqualitysdk.sdk.i.dy");
    }

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private Pair<String, ee> m266(List<dy> list) {
        int i = f321 + 19;
        f320 = i % 128;
        int i2 = i % 2;
        dy dyVarM264 = m264(list);
        if (!dyVarM264.ﻐ()) {
            StringBuilder sb = new StringBuilder();
            sb.append(m297(24 - TextUtils.getTrimmedLength(""), 1095 - AndroidCharacter.getMirror('0'), (char) ((Process.getThreadPriority(0) + 20) >> 6)).intern());
            sb.append(dyVarM264);
            m302(sb.toString(), null);
        }
        String str = dyVarM264.ﾒ();
        m303(list, m297((ViewConfiguration.getTapTimeout() >> 16) + 1, 1071 - KeyEvent.normalizeMetaState(0), (char) (KeyEvent.getDeadChar(0, 0) + 43323)).intern(), str, m297(48 - ExpandableListView.getPackedPositionGroup(0L), Color.green(0) + 1072, (char) (55982 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern());
        Pair<String, ee> pair = new Pair<>(str, m304(list));
        int i3 = f321 + 87;
        f320 = i3 % 128;
        int i4 = i3 % 2;
        return pair;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0073 */
    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private ee m267(List<dy> list) {
        int i = f320 + 25;
        f321 = i % 128;
        int i2 = i % 2;
        ee eeVarM265 = m265(list);
        while (m262(list)) {
            int i3 = f320 + 105;
            f321 = i3 % 128;
            int i4 = i3 % 2;
            String str = m264(list).ﾒ();
            byte b = -1;
            int iHashCode = str.hashCode();
            if (iHashCode == 46) {
                if (str.equals(m297(-MotionEvent.axisFromString(""), 788 - TextUtils.indexOf("", ""), (char) (50186 - AndroidCharacter.getMirror('0'))).intern())) {
                    b = 0;
                }
            } else if (iHashCode == 91) {
                if ((str.equals(m297((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, 788 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (View.resolveSize(0, 0) + 24787)).intern()) ? (char) 21 : (char) 16) == 21) {
                    int i5 = f321 + 85;
                    f320 = i5 % 128;
                    if (i5 % 2 != 0) {
                        b = 0;
                    } else {
                        b = 1;
                    }
                }
            }
            if (b == 0) {
                eeVarM265 = m291(eeVarM265, list);
            } else {
                if (b != 1) {
                    this.f327--;
                    return eeVarM265;
                }
                eeVarM265 = m283(eeVarM265, list);
            }
        }
        return eeVarM265;
    }

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private List<ee> m268(List<dy> list) {
        List<ee> listM286 = m286(list, m297(-TextUtils.lastIndexOf("", '0', 0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 774, (char) (ExpandableListView.getPackedPositionType(0L) + 17409)).intern(), new e<ee>() { // from class: com.ironsource.adqualitysdk.sdk.i.ds.5

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f338 = 1;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int[] f339 = {-713207209, 403412497, -135770848, -1055493810, -66274607, 40927945, 650387516, -1526373789, -1830171084, -1548328009, -1298250336, 1894290000, -873957090, 1939164739, -1939738749, 428919924, -1519831712, 1784452603};

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f340;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m309(int[] iArr, int i) {
                String str;
                synchronized (d.ﾇ) {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f339.clone();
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

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private ee m310(List<dy> list2) {
                ee eeVarM280 = ds.m280(ds.this, list2);
                if (!(eeVarM280 instanceof dz)) {
                    int i = f338 + 87;
                    f340 = i % 128;
                    int i2 = i % 2;
                    if ((eeVarM280 instanceof el ? 'K' : '\r') != 'K') {
                        ds dsVar = ds.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append(m309(new int[]{-1786278312, 1777611502, -1049640754, -627381821, -290230035, 1671156136, -835390686, 2073806926, 1082719200, -456463951, -1366067718, -502191781, 1563471463, 116013824, 536230759, 722997805}, View.resolveSize(0, 0) + 32).intern());
                        sb.append(eeVarM280);
                        ds.m293(dsVar, sb.toString());
                        return null;
                    }
                }
                int i3 = f338 + 15;
                f340 = i3 % 128;
                int i4 = i3 % 2;
                return eeVarM280;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ds.e
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ ee mo306(List list2) {
                int i = f338 + 27;
                f340 = i % 128;
                int i2 = i % 2;
                ee eeVarM310 = m310(list2);
                int i3 = f340 + 119;
                f338 = i3 % 128;
                int i4 = i3 % 2;
                return eeVarM310;
            }
        });
        int i = f321 + 89;
        f320 = i % 128;
        int i2 = i % 2;
        return listM286;
    }

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private Map<String, ee> m269(List<dy> list) {
        HashMap map = new HashMap();
        Iterator it = m286(list, m297((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1, (-16776452) - Color.rgb(0, 0, 0), (char) TextUtils.getOffsetBefore("", 0)).intern(), new e<Pair<String, ee>>() { // from class: com.ironsource.adqualitysdk.sdk.i.ds.2
            @Override // com.ironsource.adqualitysdk.sdk.i.ds.e
            /* JADX INFO: renamed from: ﾇ */
            public final /* bridge */ /* synthetic */ Pair<String, ee> mo306(List list2) {
                return ds.m294(ds.this, list2);
            }
        }).iterator();
        while (true) {
            if ((it.hasNext() ? 'J' : 'Q') == 'Q') {
                int i = f320 + 95;
                f321 = i % 128;
                if (i % 2 != 0) {
                    return map;
                }
                throw null;
            }
            int i2 = f321 + 15;
            f320 = i2 % 128;
            if ((i2 % 2 != 0 ? 'W' : ':') != ':') {
                Pair pair = (Pair) it.next();
                map.put(pair.first, pair.second);
                throw null;
            }
            Pair pair2 = (Pair) it.next();
            map.put(pair2.first, pair2.second);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0144 */
    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private ee m270(List<dy> list) {
        byte b;
        int i = f320 + 117;
        f321 = i % 128;
        if (i % 2 == 0) {
            m271(list);
            m262(list);
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        ee eeVarM271 = m271(list);
        if (!m262(list)) {
            return eeVarM271;
        }
        dm dmVar = dm.ﾇ(this.f326, eeVarM271.ﾒ());
        String str = m264(list).ﾒ();
        int iHashCode = str.hashCode();
        if (iHashCode == 60) {
            if ((str.equals(m297(-(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 773 - Gravity.getAbsoluteGravity(0, 0), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 18785)).intern()) ? 'A' : '\t') != 'A') {
                b = -1;
            } else {
                int i2 = f321 + 33;
                f320 = i2 % 128;
                int i3 = i2 % 2;
                b = 2;
            }
        } else if (iHashCode != 62) {
            if (iHashCode != 1084) {
                if (iHashCode != 1921) {
                    if (iHashCode == 1952) {
                        if (!str.equals(m297((ViewConfiguration.getJumpTapTimeout() >> 16) + 2, 769 - TextUtils.getCapsMode("", 0, 0), (char) (ExpandableListView.getPackedPositionType(0L) + 18)).intern())) {
                            b = -1;
                        } else {
                            b = 0;
                        }
                    } else if (iHashCode == 1983) {
                        if (!(str.equals(m297((ViewConfiguration.getScrollBarSize() >> 8) + 2, 776 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (KeyEvent.normalizeMetaState(0) + 28476)).intern()))) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                    } else {
                        b = -1;
                    }
                } else if (str.equals(m297(Color.red(0) + 2, (ViewConfiguration.getLongPressTimeout() >> 16) + 775, (char) (View.resolveSizeAndState(0, 0, 0) + 21053)).intern())) {
                    b = 4;
                } else {
                    b = -1;
                }
            } else if (str.equals(m297(Color.alpha(0) + 2, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 771, (char) Gravity.getAbsoluteGravity(0, 0)).intern())) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str.equals(m297(View.MeasureSpec.getSize(0) + 1, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 775, (char) (17409 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).intern())) {
            b = 3;
        } else {
            b = -1;
        }
        if (b == 0) {
            return m281(new es(eeVarM271, m270(list), dmVar));
        }
        if (b == 1) {
            return m281(new ez(eeVarM271, m270(list), dmVar));
        }
        if (b == 2) {
            return m281(new ev(eeVarM271, m270(list), dmVar));
        }
        if (b == 3) {
            return m281(new ep(eeVarM271, m270(list), dmVar));
        }
        if (b == 4) {
            return m281(new ew(eeVarM271, m270(list), dmVar));
        }
        if (b != 5) {
            this.f327--;
            return eeVarM271;
        }
        ee eeVarM281 = m281(new eq(eeVarM271, m270(list), dmVar));
        int i4 = f320 + 29;
        f321 = i4 % 128;
        if (i4 % 2 != 0) {
            return eeVarM281;
        }
        try {
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006b */
    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private ee m271(List<dy> list) {
        ee eeVarM273 = m273(list);
        if ((m262(list) ? ' ' : (char) 15) == 15) {
            return eeVarM273;
        }
        dm dmVar = dm.ﾇ(this.f326, eeVarM273.ﾒ());
        String str = m264(list).ﾒ();
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode == 43) {
            if ((str.equals(m297(1 - TextUtils.getCapsMode("", 0, 0), ExpandableListView.getPackedPositionChild(0L) + 780, (char) (6439 - AndroidCharacter.getMirror('0'))).intern()) ? 'L' : '#') != '#') {
                int i = f320 + 39;
                f321 = i % 128;
                if (i % 2 == 0) {
                    b = 1;
                } else {
                    b = 0;
                }
            }
        } else if (iHashCode == 45) {
            if ((str.equals(m297(1 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 780 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (12676 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern()) ? 'R' : '5') != '5') {
                int i2 = f321 + 47;
                f320 = i2 % 128;
                int i3 = i2 % 2;
                b = 1;
            }
        } else if (iHashCode == 1376) {
            if (!(str.equals(m297(2 - (ViewConfiguration.getJumpTapTimeout() >> 16), 781 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ('0' - AndroidCharacter.getMirror('0'))).intern()) ? false : true)) {
                int i4 = f320 + 115;
                f321 = i4 % 128;
                if (i4 % 2 == 0) {
                    b = 3;
                } else {
                    b = 2;
                }
            }
        } else if (iHashCode == 1440 && str.equals(m297(3 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 784 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (Process.myPid() >> 22)).intern())) {
            b = 3;
        }
        if (b == 0) {
            return m281(new fd(eeVarM273, m271(list), dmVar));
        }
        if (b == 1) {
            return m281(new eu(eeVarM273, m271(list), dmVar));
        }
        if (b != 2) {
            if (b == 3) {
                return m281(new er((el) eeVarM273, dmVar));
            }
            this.f327--;
            int i5 = f320 + 99;
            f321 = i5 % 128;
            int i6 = i5 % 2;
            return eeVarM273;
        }
        ee eeVarM281 = m281(new ey((el) eeVarM273, dmVar));
        int i7 = f320 + 43;
        f321 = i7 % 128;
        if (i7 % 2 != 0) {
            return eeVarM281;
        }
        try {
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private fk m274(List<dy> list) {
        ArrayList arrayList = new ArrayList();
        dy dyVarM263 = m263(list);
        while (true) {
            if (!(dyVarM263.ﻐ(m297(1 - View.resolveSizeAndState(0, 0, 0), 764 - (KeyEvent.getMaxKeyCode() >> 16), (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1)).intern()) ? false : true)) {
                this.f327++;
                return (fk) m299(new fk(arrayList));
            }
            int i = f320 + 9;
            f321 = i % 128;
            int i2 = i % 2;
            arrayList.add(m300(list));
            dyVarM263 = m263(list);
            int i3 = f320 + 107;
            f321 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private fq m276(List<dy> list) {
        fq fqVarM299;
        int i = f321 + 85;
        f320 = i % 128;
        int i2 = i % 2;
        if (m263(list).ﻐ(m297((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1, 43 - (ViewConfiguration.getTapTimeout() >> 16), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)))).intern())) {
            fqVarM299 = m299(new fo(null));
            int i3 = f320 + 11;
            f321 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            fqVarM299 = m299(new fo(m304(list)));
        }
        m303(list, m297((Process.myPid() >> 22) + 1, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 43, (char) Color.argb(0, 0, 0, 0)).intern(), fqVarM299, m297(36 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 655, (char) Color.alpha(0)).intern());
        return fqVarM299;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f */
    /* JADX WARN: Code duplicated, block: B:16:0x0035 */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static ee m281(ee eeVar) {
        ee eeVar2;
        int i = f321 + 11;
        f320 = i % 128;
        if (i % 2 != 0) {
            eeVar2 = f324.get(eeVar);
            int i2 = 10 / 0;
            if (eeVar2 == null) {
                f324.put(eeVar, eeVar);
            } else {
                eeVar = eeVar2;
            }
        } else {
            eeVar2 = f324.get(eeVar);
            if ((eeVar2 == null ? 'D' : 'F') != 'F') {
                f324.put(eeVar, eeVar);
            } else {
                eeVar = eeVar2;
            }
        }
        int i3 = f321 + 119;
        f320 = i3 % 128;
        if ((i3 % 2 != 0 ? 'Z' : 'J') == 'J') {
            return eeVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private fq m296(List<dy> list) {
        m289(list, m297(1 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (KeyEvent.getMaxKeyCode() >> 16) + 110, (char) (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), m297(41 - View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getEdgeSlop() >> 16) + 200, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'))).intern());
        ee eeVarM292 = m292(list, m297(1 - (ViewConfiguration.getTapTimeout() >> 16), 43 - Color.alpha(0), (char) (Process.getGidForName("") + 1)).intern());
        ee eeVarM304 = m304(list);
        m303(list, m297(TextUtils.indexOf("", "") + 1, 43 - TextUtils.indexOf("", "", 0, 0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), eeVarM304, m297(33 - (ViewConfiguration.getWindowTouchSlop() >> 8), 241 - (ViewConfiguration.getTapTimeout() >> 16), (char) (38048 - (ViewConfiguration.getFadingEdgeLength() >> 16))).intern());
        fq fqVarM299 = m299(new fr(eeVarM292, eeVarM304, m292(list, m297(TextUtils.getOffsetAfter("", 0) + 1, 151 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 57091)).intern()), m300(list)));
        int i = f320 + 119;
        f321 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        return fqVarM299;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final fk m305(List<dy> list) {
        int i = f320 + 31;
        f321 = i % 128;
        int i2 = i % 2;
        this.f327 = 0;
        m289(list, m297(View.resolveSizeAndState(0, 0, 0) + 1, '0' - AndroidCharacter.getMirror('0'), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), m297(Drawable.resolveOpacity(0, 0) + 42, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern());
        fk fkVarM274 = m274(list);
        int i3 = f320 + 73;
        f321 = i3 % 128;
        if ((i3 % 2 == 0 ? ',' : '(') == '(') {
            return fkVarM274;
        }
        throw null;
    }

    static {
        m298();
        f324 = new HashMap();
        f325 = new HashMap();
        int i = f320 + 61;
        f321 = i % 128;
        int i2 = i % 2;
    }

    public ds(String str, String str2) {
        this.f328 = str;
        this.f326 = str2;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private fq m272(List<dy> list) {
        boolean z = true;
        m289(list, m297(1 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 42, (char) Color.green(0)).intern(), m297(Color.argb(0, 0, 0, 0) + 38, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 726, (char) (61103 - TextUtils.lastIndexOf("", '0'))).intern());
        fq fqVarM299 = m299(new fj());
        int i = f320 + 73;
        f321 = i % 128;
        if (i % 2 != 0) {
            z = false;
        }
        if (!z) {
            return fqVarM299;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c3 */
    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private ee m273(List<dy> list) {
        boolean z;
        char c;
        ee eeVarM267 = m267(list);
        byte b = 0;
        if (m262(list)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            int i = f320 + 15;
            f321 = i % 128;
            int i2 = i % 2;
            dm dmVar = dm.ﾇ(this.f326, eeVarM267.ﾒ());
            String str = m264(list).ﾒ();
            int iHashCode = str.hashCode();
            if (iHashCode != 37) {
                if (iHashCode != 42) {
                    if (iHashCode == 47 && str.equals(m297(TextUtils.getOffsetBefore("", 0) + 1, 786 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 64925)).intern())) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                } else {
                    if (str.equals(m297(ExpandableListView.getPackedPositionGroup(0L) + 1, 785 - TextUtils.getOffsetBefore("", 0), (char) TextUtils.getTrimmedLength("")).intern())) {
                        c = '7';
                    } else {
                        c = 2;
                    }
                    if (c == 2) {
                        b = -1;
                    }
                }
            } else if (str.equals(m297((ViewConfiguration.getLongPressTimeout() >> 16) + 1, ((Process.getThreadPriority(0) + 20) >> 6) + 787, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern())) {
                int i3 = f320 + 23;
                f321 = i3 % 128;
                int i4 = i3 % 2;
                b = 2;
            } else {
                b = -1;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        this.f327--;
                        return eeVarM267;
                    }
                    return m281(new ex(eeVarM267, m273(list), dmVar));
                }
                return m281(new et(eeVarM267, m273(list), dmVar));
            }
            return m281(new fa(eeVarM267, m273(list), dmVar));
        }
        return eeVarM267;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private fq m277(List<dy> list) {
        boolean z;
        m289(list, m297((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 44, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), m297((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34, MotionEvent.axisFromString("") + 692, (char) (16767 - (ViewConfiguration.getTapTimeout() >> 16))).intern());
        fq fqVarM299 = m299(new fm());
        int i = f321 + 123;
        f320 = i % 128;
        if (i % 2 != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return fqVarM299;
        }
        int i2 = 22 / 0;
        return fqVarM299;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private fq m279(List<dy> list) {
        boolean z;
        fq fqVarM299 = m299(new ft(m286(list, m297(1 - (ViewConfiguration.getPressedStateDuration() >> 16), View.combineMeasuredStates(0, 0) + 43, (char) View.MeasureSpec.getSize(0)).intern(), new e<ee>() { // from class: com.ironsource.adqualitysdk.sdk.i.ds.3

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f331 = 1;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f332 = 0;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static boolean f333 = true;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f334 = 155;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static boolean f335 = true;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static char[] f336 = {224, 275, 267, 256, 254, 271, 255, 187, 273, 252, 269, 260, 253, 263, 272};

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private ee m307(List<dy> list2) {
                int i = f331 + 123;
                f332 = i % 128;
                if (i % 2 != 0) {
                    boolean z2 = ds.this.m304(list2) instanceof el;
                    throw null;
                }
                ee eeVarM304 = ds.this.m304(list2);
                if ((!(eeVarM304 instanceof el) ? (char) 2 : '\"') != '\"') {
                    if ((eeVarM304 instanceof dx ? (char) 6 : 'B') != 6) {
                        ds dsVar = ds.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append(m308(null, null, TextUtils.getOffsetAfter("", 0) + 127, "\u0088\u0087\u0084\u0089\u008c\u0084\u0085\u0084\u008b\u0088\u0086\u008f\u008d\u0088\u0084\u008e\u008d\u008a\u008c\u008b\u008a\u0089\u0088\u0087\u0084\u0086\u0085\u0084\u0083\u0082\u0081").intern());
                        sb.append(eeVarM304);
                        ds.m293(dsVar, sb.toString());
                        return null;
                    }
                }
                int i2 = f332 + 27;
                f331 = i2 % 128;
                int i3 = i2 % 2;
                return eeVarM304;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m308(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
                    char[] cArr2 = f336;
                    int i2 = f334;
                    if (f333) {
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
                    if (f335) {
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

            @Override // com.ironsource.adqualitysdk.sdk.i.ds.e
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ ee mo306(List list2) {
                int i = f332 + 89;
                f331 = i % 128;
                int i2 = i % 2;
                ee eeVarM307 = m307(list2);
                int i3 = f331 + 57;
                f332 = i3 % 128;
                if ((i3 % 2 != 0 ? 'Y' : (char) 3) != 'Y') {
                    return eeVarM307;
                }
                int i4 = 69 / 0;
                return eeVarM307;
            }
        })));
        int i = f320 + 23;
        f321 = i % 128;
        if (i % 2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return fqVarM299;
        }
        int i2 = 70 / 0;
        return fqVarM299;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ee m292(List<dy> list, String str) {
        int i = f321 + 23;
        f320 = i % 128;
        ee eeVarM304 = null;
        if (!(i % 2 != 0)) {
            if (!m263(list).ﻐ(str)) {
                eeVarM304 = m304(list);
                StringBuilder sb = new StringBuilder();
                sb.append(m297((ViewConfiguration.getLongPressTimeout() >> 16) + 36, KeyEvent.normalizeMetaState(0) + 274, (char) (51117 - KeyEvent.keyCodeFromString(""))).intern());
                sb.append(str);
                m303(list, str, eeVarM304, sb.toString());
            }
        } else {
            int i2 = 37 / 0;
            if (!m263(list).ﻐ(str)) {
                eeVarM304 = m304(list);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m297((ViewConfiguration.getLongPressTimeout() >> 16) + 36, KeyEvent.normalizeMetaState(0) + 274, (char) (51117 - KeyEvent.keyCodeFromString(""))).intern());
                sb2.append(str);
                m303(list, str, eeVarM304, sb2.toString());
            }
        }
        int i3 = f320 + 105;
        f321 = i3 % 128;
        int i4 = i3 % 2;
        return eeVarM304;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private fq m300(List<dy> list) {
        String str = m264(list).ﾒ();
        byte b = 6;
        switch (str.hashCode()) {
            case -934396624:
                if (!str.equals(m297(TextUtils.indexOf((CharSequence) "", '0') + 7, Process.getGidForName("") + 55, (char) (TextUtils.getOffsetBefore("", 0) + 40484)).intern())) {
                    b = -1;
                } else {
                    int i = f320 + 101;
                    f321 = i % 128;
                    int i2 = i % 2;
                    b = 4;
                }
                break;
            case -567202649:
                if (!str.equals(m297(8 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 65 - Gravity.getAbsoluteGravity(0, 0), (char) Color.green(0)).intern())) {
                    b = -1;
                }
                break;
            case 59:
                if ((str.equals(m297((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 43 - KeyEvent.normalizeMetaState(0), (char) (ViewConfiguration.getLongPressTimeout() >> 16)).intern()) ? (char) 20 : '@') == '@') {
                    b = -1;
                } else {
                    int i3 = f320 + 11;
                    f321 = i3 % 128;
                    int i4 = i3 % 2;
                    b = 0;
                }
                break;
            case 123:
                b = (str.equals(m297(View.MeasureSpec.makeMeasureSpec(0, 0) + 1, View.MeasureSpec.getMode(0), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + (-1))).intern()) ? 'I' : '8') == '8' ? (byte) -1 : (byte) 7;
                break;
            case 3357:
                if ((str.equals(m297(View.MeasureSpec.getMode(0) + 2, 44 - View.resolveSize(0, 0), (char) TextUtils.indexOf("", "")).intern()) ? (char) 15 : 'Y') == 15) {
                    int i5 = f321 + 11;
                    f320 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 1;
                } else {
                    b = -1;
                }
                break;
            case 101577:
                b = !str.equals(m297((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 46, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern()) ? (byte) -1 : (byte) 2;
                break;
            case 115131:
                b = !str.equals(m297(3 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), ((Process.getThreadPriority(0) + 20) >> 6) + 73, (char) (2581 - (ViewConfiguration.getDoubleTapTimeout() >> 16))).intern()) ? (byte) -1 : (byte) 8;
                break;
            case 116519:
                b = !str.equals(m297(3 - View.MeasureSpec.makeMeasureSpec(0, 0), 76 - View.resolveSizeAndState(0, 0, 0), (char) (58336 - (ViewConfiguration.getWindowTouchSlop() >> 8))).intern()) ? (byte) -1 : (byte) 9;
                break;
            case 94001407:
                if (!str.equals(m297(TextUtils.getOffsetBefore("", 0) + 5, 59 - TextUtils.lastIndexOf("", '0'), (char) ((-1) - MotionEvent.axisFromString(""))).intern())) {
                    b = -1;
                } else {
                    int i7 = f321 + 79;
                    f320 = i7 % 128;
                    if (i7 % 2 == 0) {
                        b = 5;
                    } else {
                        b = 4;
                    }
                }
                break;
            case 113101617:
                b = !str.equals(m297(Drawable.resolveOpacity(0, 0) + 5, KeyEvent.normalizeMetaState(0) + 49, (char) (View.getDefaultSize(0, 0) + 16969)).intern()) ? (byte) -1 : (byte) 3;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return m299(new fs(null));
            case 1:
                return m284(list);
            case 2:
                return m296(list);
            case 3:
                return m275(list);
            case 4:
                return m276(list);
            case 5:
                return m277(list);
            case 6:
                return m272(list);
            case 7:
                return m274(list);
            case 8:
                fq fqVarM278 = m278(list);
                int i8 = f321 + 5;
                f320 = i8 % 128;
                if (i8 % 2 == 0) {
                    return fqVarM278;
                }
                int i9 = 60 / 0;
                return fqVarM278;
            case 9:
                return m279(list);
            default:
                this.f327--;
                ee eeVarM304 = m304(list);
                m303(list, m297((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 43 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)))).intern(), eeVarM304, m297(30 - TextUtils.lastIndexOf("", '0'), 79 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (48857 - (ViewConfiguration.getMaximumFlingVelocity() >> 16))).intern());
                return m299(new fs(eeVarM304));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064 */
    /* JADX WARN: Code duplicated, block: B:21:0x006a */
    /* JADX WARN: Code duplicated, block: B:23:0x0080 */
    /* JADX WARN: Code duplicated, block: B:25:0x0086 */
    /* JADX WARN: Code duplicated, block: B:30:0x0038 */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ee m295(dy dyVar) {
        dm dmVar;
        int i = f320 + 75;
        f321 = i % 128;
        if (i % 2 == 0) {
            dmVar = dm.ﾇ(this.f326, dyVar.ﻛ());
            int i2 = 98 / 0;
            if (dyVar.ﮐ()) {
                try {
                    return m281(new fg(Integer.valueOf(Integer.parseInt(dyVar.ﾒ())), dmVar));
                } catch (Exception unused) {
                    try {
                        return m281(new fe(Long.valueOf(Long.parseLong(dyVar.ﾒ())), dmVar));
                    } catch (Exception unused2) {
                    }
                }
            } else {
                if (dyVar.ﻏ()) {
                    return m281(new fh(Double.valueOf(Double.parseDouble(dyVar.ﾒ())), dmVar));
                }
                if (dyVar.ﺙ()) {
                    ee eeVarM281 = m281(new fi(Boolean.valueOf(Boolean.parseBoolean(dyVar.ﾒ())), dmVar));
                    int i3 = f320 + 5;
                    f321 = i3 % 128;
                    int i4 = i3 % 2;
                    return eeVarM281;
                }
            }
        } else {
            dmVar = dm.ﾇ(this.f326, dyVar.ﻛ());
            if (dyVar.ﮐ()) {
                try {
                    return m281(new fg(Integer.valueOf(Integer.parseInt(dyVar.ﾒ())), dmVar));
                } catch (Exception unused3) {
                    try {
                        return m281(new fe(Long.valueOf(Long.parseLong(dyVar.ﾒ())), dmVar));
                    } catch (Exception unused4) {
                    }
                }
            } else {
                if (dyVar.ﻏ()) {
                    return m281(new fh(Double.valueOf(Double.parseDouble(dyVar.ﾒ())), dmVar));
                }
                if (dyVar.ﺙ()) {
                    ee eeVarM282 = m281(new fi(Boolean.valueOf(Boolean.parseBoolean(dyVar.ﾒ())), dmVar));
                    int i5 = f320 + 5;
                    f321 = i5 % 128;
                    int i6 = i5 % 2;
                    return eeVarM282;
                }
            }
        }
        return m281(new fl(dyVar.ﾒ(), dmVar));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062 */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 */
    /* JADX WARN: Code duplicated, block: B:24:0x008f */
    /* JADX WARN: Code duplicated, block: B:26:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf */
    /* JADX WARN: Code duplicated, block: B:29:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:33:0x00d5 */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final ee m304(List<dy> list) {
        dm dmVar;
        String str;
        ee eeVarM270 = m270(list);
        if (!m262(list)) {
            return eeVarM270;
        }
        int i = f320 + 35;
        f321 = i % 128;
        byte b = 0;
        if (i % 2 == 0) {
            dmVar = dm.ﾇ(this.f326, eeVarM270.ﾒ());
            str = m264(list).ﾒ();
            int iHashCode = str.hashCode();
            int i2 = 37 / 0;
            if (iHashCode == 1216) {
                if (str.equals(m297(TextUtils.indexOf("", "", 0) + 2, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 765, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern())) {
                    int i3 = f320 + 77;
                    f321 = i3 % 128;
                    int i4 = i3 % 2;
                }
                if (b == 0) {
                    return m281(new em(eeVarM270, m304(list), dmVar));
                }
                if (b != 1) {
                    this.f327--;
                    return eeVarM270;
                }
                return m281(new fb(eeVarM270, m304(list), dmVar));
            }
            if (iHashCode == 3968) {
                if (str.equals(m297(View.resolveSizeAndState(0, 0, 0) + 2, 766 - MotionEvent.axisFromString(""), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0))).intern())) {
                    int i5 = f321 + 63;
                    f320 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 1;
                }
            }
            if (b == 0) {
                return m281(new em(eeVarM270, m304(list), dmVar));
            }
            if (b != 1) {
                this.f327--;
                return eeVarM270;
            }
            return m281(new fb(eeVarM270, m304(list), dmVar));
        }
        dmVar = dm.ﾇ(this.f326, eeVarM270.ﾒ());
        str = m264(list).ﾒ();
        int iHashCode2 = str.hashCode();
        if (iHashCode2 == 1216) {
            if (str.equals(m297(TextUtils.indexOf("", "", 0) + 2, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 765, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern())) {
                int i7 = f320 + 77;
                f321 = i7 % 128;
                int i8 = i7 % 2;
            }
            if (b == 0) {
                return m281(new em(eeVarM270, m304(list), dmVar));
            }
            if (b != 1) {
                this.f327--;
                return eeVarM270;
            }
            return m281(new fb(eeVarM270, m304(list), dmVar));
        }
        if (iHashCode2 == 3968) {
            if (str.equals(m297(View.resolveSizeAndState(0, 0, 0) + 2, 766 - MotionEvent.axisFromString(""), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0))).intern())) {
                int i9 = f321 + 63;
                f320 = i9 % 128;
                int i10 = i9 % 2;
                b = 1;
            }
        }
        if (b == 0) {
            return m281(new em(eeVarM270, m304(list), dmVar));
        }
        if (b != 1) {
            this.f327--;
            return eeVarM270;
        }
        return m281(new fb(eeVarM270, m304(list), dmVar));
        b = -1;
        if (b == 0) {
            return m281(new em(eeVarM270, m304(list), dmVar));
        }
        if (b != 1) {
            this.f327--;
            return eeVarM270;
        }
        return m281(new fb(eeVarM270, m304(list), dmVar));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ee m283(ee eeVar, List<dy> list) {
        int i = f321 + 11;
        f320 = i % 128;
        int i2 = i % 2;
        ee eeVarM304 = m304(list);
        m303(list, m297((ViewConfiguration.getJumpTapTimeout() >> 16) + 1, 811 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (10414 - Gravity.getAbsoluteGravity(0, 0))).intern(), eeVarM304, m297(KeyEvent.getDeadChar(0, 0) + 35, 956 - View.MeasureSpec.getMode(0), (char) (50687 - View.MeasureSpec.getMode(0))).intern());
        dy dyVarM264 = m264(list);
        dm dmVar = dm.ﾇ(this.f326, dyVarM264.ﻛ());
        if (dyVarM264.ﻐ(m297(1 - Color.red(0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 790, (char) (54635 - (KeyEvent.getMaxKeyCode() >> 16))).intern())) {
            ee eeVarM281 = m281(new eg(eeVar, eeVarM304, m304(list), dmVar));
            int i3 = f321 + 35;
            f320 = i3 % 128;
            int i4 = i3 % 2;
            return eeVarM281;
        }
        this.f327--;
        return m281(new eh(eeVar, eeVarM304, dmVar));
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ee m291(ee eeVar, List<dy> list) {
        int i = f320 + 69;
        f321 = i % 128;
        List<ee> listM268 = null;
        if ((i % 2 == 0 ? (char) 4 : (char) 24) != 4) {
            dy dyVarM264 = m264(list);
            if (!dyVarM264.ﭸ()) {
                StringBuilder sb = new StringBuilder();
                sb.append(m297(View.MeasureSpec.makeMeasureSpec(0, 0) + 28, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 865, (char) View.MeasureSpec.getSize(0)).intern());
                sb.append(dyVarM264);
                m302(sb.toString(), null);
            }
            String str = dyVarM264.ﾒ();
            dy dyVarM265 = m264(list);
            if (!dyVarM265.ﻐ(m297(1 - TextUtils.getOffsetBefore("", 0), 773 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (TextUtils.getTrimmedLength("") + 18785)).intern())) {
                if (!dyVarM265.ﻐ(m297(1 - View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 110, (char) (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    this.f327--;
                    return m281(new ea(eeVar, str, dm.ﾇ(str, dyVarM265.ﻛ())));
                }
            } else {
                int i2 = f320 + 9;
                f321 = i2 % 128;
                int i3 = i2 % 2;
                listM268 = m268(list);
                m303(list, m297(1 - View.MeasureSpec.getSize(0), 110 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) ExpandableListView.getPackedPositionGroup(0L)).intern(), listM268, m297(Drawable.resolveOpacity(0, 0) + 63, 893 - View.MeasureSpec.getSize(0), (char) View.resolveSizeAndState(0, 0, 0)).intern());
            }
            return m281(new ed(eeVar, str, listM268, m285(list, m297(1 - (ViewConfiguration.getKeyRepeatDelay() >> 16), ExpandableListView.getPackedPositionType(0L) + 151, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 57091)).intern()), dm.ﾇ(str, dyVarM265.ﻛ())));
        }
        m264(list).ﭸ();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m282(String str, String str2, Object obj, String str3) {
        String string;
        int i = f321 + 89;
        f320 = i % 128;
        int i2 = i % 2;
        String string2 = "";
        if (obj != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(m297(Color.argb(0, 0, 0, 0) + 7, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1239, (char) (View.combineMeasuredStates(0, 0) + 38707)).intern());
            sb.append(obj);
            string = sb.toString();
        } else {
            string = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m297((ViewConfiguration.getEdgeSlop() >> 16) + 9, Color.red(0) + 1246, (char) (19495 - TextUtils.indexOf((CharSequence) "", '0', 0))).intern());
        sb2.append(str);
        sb2.append(string);
        sb2.append(m297(TextUtils.indexOf("", "", 0) + 14, (Process.myPid() >> 22) + 1255, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern());
        sb2.append(str2);
        if (str3 != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m297(3 - View.getDefaultSize(0, 0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1269, (char) View.getDefaultSize(0, 0)).intern());
            sb3.append(str3);
            string2 = sb3.toString();
        } else {
            int i3 = f321 + 93;
            f320 = i3 % 128;
            int i4 = i3 % 2;
        }
        sb2.append(string2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m297(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f322[i2 + i3]) ^ (((long) i3) * f323)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<ee> m285(List<dy> list, String str) {
        List<ee> listM286 = m286(list, str, new e<ee>() { // from class: com.ironsource.adqualitysdk.sdk.i.ds.1
            @Override // com.ironsource.adqualitysdk.sdk.i.ds.e
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ ee mo306(List list2) {
                return ds.this.m304((List<dy>) list2);
            }
        });
        int i = f321 + 103;
        f320 = i % 128;
        int i2 = i % 2;
        return listM286;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private <T> List<T> m286(List<dy> list, String str, e<T> eVar) {
        ArrayList arrayList = new ArrayList();
        if ((!m264(list).ﻐ(str) ? 'F' : 'J') != 'J') {
            int i = f320 + 69;
            f321 = i % 128;
            int i2 = i % 2;
            this.f327--;
            arrayList.add(eVar.mo306(list));
            dy dyVarM264 = m264(list);
            while (dyVarM264.ﻐ(m297(View.getDefaultSize(0, 0) + 1, ImageFormat.getBitsPerPixel(0) + 1121, (char) (7962 - Color.red(0))).intern())) {
                int i3 = f321 + 107;
                f320 = i3 % 128;
                if ((i3 % 2 != 0 ? '\"' : 'N') != '\"') {
                    arrayList.add(eVar.mo306(list));
                    dyVarM264 = m264(list);
                } else {
                    arrayList.add(eVar.mo306(list));
                    m264(list);
                    throw null;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m297(22 - (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.getCapsMode("", 0, 0) + 1121, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 17240)).intern());
            sb.append(str);
            sb.append(m297(1 - (ViewConfiguration.getJumpTapTimeout() >> 16), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1142, (char) TextUtils.indexOf("", "", 0, 0)).intern());
            m301(dyVarM264, str, arrayList, sb.toString());
            int i4 = f320 + 121;
            f321 = i4 % 128;
            int i5 = i4 % 2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m303(List<dy> list, String str, Object obj, String str2) {
        int i = f320 + 47;
        f321 = i % 128;
        int i2 = i % 2;
        m301(m264(list), str, obj, str2);
        int i3 = f321 + 101;
        f320 = i3 % 128;
        if ((i3 % 2 != 0 ? '0' : ')') == ')') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ee m290(dy dyVar, List<dy> list) {
        String str = dyVar.ﾒ();
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode == 3392903) {
            if (!(!str.equals(m297(4 - (ViewConfiguration.getScrollDefaultDelay() >> 16), TextUtils.indexOf("", "", 0) + 991, (char) View.combineMeasuredStates(0, 0)).intern()))) {
                int i = f320 + 99;
                f321 = i % 128;
                int i2 = i % 2;
                b = 0;
            }
        } else if (iHashCode == 109801339) {
            if (!(!str.equals(m297(Gravity.getAbsoluteGravity(0, 0) + 5, View.MeasureSpec.getMode(0) + 995, (char) (49964 - TextUtils.lastIndexOf("", '0', 0, 0))).intern()))) {
                int i3 = f320 + 3;
                f321 = i3 % 128;
                int i4 = i3 % 2;
                b = 1;
            }
        }
        if (b == 0) {
            return fn.ﻛ();
        }
        if (b != 1) {
            return null;
        }
        m303(list, m297((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (KeyEvent.getMaxKeyCode() >> 16) + 788, (char) (TextUtils.indexOf((CharSequence) "", '0') + 50139)).intern(), dyVar, m297(47 - View.getDefaultSize(0, 0), 1000 - (KeyEvent.getMaxKeyCode() >> 16), (char) TextUtils.indexOf("", "")).intern());
        return m291(m281(new el(m297((ViewConfiguration.getJumpTapTimeout() >> 16) + 5, 995 - ExpandableListView.getPackedPositionGroup(0L), (char) (49965 - TextUtils.getTrimmedLength(""))).intern(), dm.ﾇ(this.f326, dyVar.ﻛ()))), list);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m301(dy dyVar, String str, Object obj, String str2) {
        int i = f321 + 85;
        f320 = i % 128;
        int i2 = i % 2;
        if (!dyVar.ﻐ(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(m297((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1, 1143 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 1)).intern());
            sb.append(str);
            sb.append(m297(1 - View.MeasureSpec.makeMeasureSpec(0, 0), 1142 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) TextUtils.getCapsMode("", 0, 0)).intern());
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m297(1 - (ViewConfiguration.getLongPressTimeout() >> 16), 1143 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)))).intern());
            sb2.append(dyVar.ﾒ());
            sb2.append(m297(TextUtils.getOffsetBefore("", 0) + 1, TextUtils.indexOf("", "") + 1143, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1)).intern());
            m288(m282(string, sb2.toString(), obj, str2));
        }
        int i3 = f320 + 119;
        f321 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m302(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(m297((ViewConfiguration.getLongPressTimeout() >> 16) + 7, 1273 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) TextUtils.getTrimmedLength("")).intern());
        sb.append(this.f328);
        sb.append(m297((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 786, (char) (64924 - Color.alpha(0))).intern());
        sb.append(this.f326);
        cq.ﻐ(sb.toString(), str, th);
        throw new RuntimeException(m297(29 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (-16775937) - Color.rgb(0, 0, 0), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 15697)).intern(), th);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m289(List<dy> list, String str, String str2) {
        int i = f320 + 101;
        f321 = i % 128;
        int i2 = i % 2;
        m303(list, str, (Object) null, str2);
        int i3 = f320 + 41;
        f321 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m287(dy dyVar, dy.e eVar, Object obj, String str) {
        int i = f321 + 53;
        f320 = i % 128;
        int i2 = i % 2;
        if (!(dyVar.ｋ().equals(eVar))) {
            int i3 = f320 + 117;
            f321 = i3 % 128;
            boolean z = i3 % 2 == 0;
            m288(m282(eVar.toString(), dyVar.ｋ().toString(), obj, str));
            if (z) {
                int i4 = 16 / 0;
            }
            int i5 = f321 + 73;
            f320 = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m288(String str) {
        int i = f320 + 69;
        f321 = i % 128;
        boolean z = i % 2 != 0;
        m302(str, null);
        if (z) {
            return;
        }
        int i2 = 63 / 0;
    }
}
