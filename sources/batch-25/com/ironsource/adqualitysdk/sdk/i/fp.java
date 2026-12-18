package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fp extends fq {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f833 = -157868112;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static byte[] f834 = {-31, -102, 76, -113, -34, -34, -34, -31, -69, -48, -48};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f835 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f836 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static short[] f837 = null;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f838 = -523179864;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f839 = 35;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private fq f840;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private fq f841;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ee f842;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m916(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f839;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f834;
                i5 = bArr != null ? (byte) (bArr[f838 + i2] + i4) : (short) (f837[f838 + i2] + i4);
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f838 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f833);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f834;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f837;
                        int i7 = k.ｋ;
                        k.ｋ = i7 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((short) (sArr[i7] + s)) ^ k.ﻐ));
                    }
                    sb.append(k.ﾇ);
                    k.ﻛ = k.ﾇ;
                    k.ﾒ++;
                }
            }
            string = sb.toString();
        }
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (r0.equals(r6.f842) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if ((r6.f842 != null) != true) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        r0 = r5.f841;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        r4 = '\b';
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        r4 = 'T';
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        if (r4 == 'T') goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
    
        if (r0.equals(r6.f841) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        if (r6.f841 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        r0 = r5.f840;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
    
        if (r0 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0067, code lost:
    
        r1 = com.ironsource.adqualitysdk.sdk.i.fp.f836 + 55;
        com.ironsource.adqualitysdk.sdk.i.fp.f835 = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
    
        return r0.equals(r6.f840);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
    
        if (r6.f840 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007e, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
    
        if (r6 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0081, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0082, code lost:
    
        r6 = com.ironsource.adqualitysdk.sdk.i.fp.f836 + 39;
        com.ironsource.adqualitysdk.sdk.i.fp.f835 = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008c, code lost:
    
        if ((r6 % 2) != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.fp.f835
            int r1 = r0 + 121
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f836 = r2
            int r1 = r1 % 2
            r1 = 1
            if (r5 != r6) goto L16
            int r0 = r0 + 33
            int r6 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f836 = r6
            int r0 = r0 % 2
            return r1
        L16:
            r2 = 0
            if (r6 == 0) goto L90
            int r0 = r0 + 37
            int r3 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f836 = r3
            int r0 = r0 % 2
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.fp> r0 = com.ironsource.adqualitysdk.sdk.i.fp.class
            java.lang.Class r3 = r6.getClass()
            r4 = 73
            if (r0 == r3) goto L2d
            r0 = r4
            goto L2f
        L2d:
            r0 = 31
        L2f:
            if (r0 == r4) goto L90
            com.ironsource.adqualitysdk.sdk.i.fp r6 = (com.ironsource.adqualitysdk.sdk.i.fp) r6
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r5.f842
            if (r0 == 0) goto L40
            com.ironsource.adqualitysdk.sdk.i.ee r3 = r6.f842
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L49
            goto L90
        L40:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r6.f842
            if (r0 == 0) goto L46
            r0 = r1
            goto L47
        L46:
            r0 = r2
        L47:
            if (r0 == r1) goto L90
        L49:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = r5.f841
            r3 = 84
            if (r0 == 0) goto L52
            r4 = 8
            goto L53
        L52:
            r4 = r3
        L53:
            if (r4 == r3) goto L5e
            com.ironsource.adqualitysdk.sdk.i.fq r3 = r6.f841
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L63
            goto L62
        L5e:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = r6.f841
            if (r0 == 0) goto L63
        L62:
            return r2
        L63:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = r5.f840
            if (r0 == 0) goto L78
            int r1 = com.ironsource.adqualitysdk.sdk.i.fp.f836
            int r1 = r1 + 55
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f835 = r2
            int r1 = r1 % 2
            com.ironsource.adqualitysdk.sdk.i.fq r6 = r6.f840
            boolean r6 = r0.equals(r6)
            return r6
        L78:
            com.ironsource.adqualitysdk.sdk.i.fq r6 = r6.f840
            if (r6 != 0) goto L7e
            r6 = r2
            goto L7f
        L7e:
            r6 = r1
        L7f:
            if (r6 == 0) goto L82
            return r2
        L82:
            int r6 = com.ironsource.adqualitysdk.sdk.i.fp.f836
            int r6 = r6 + 39
            int r0 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f835 = r0
            int r6 = r6 % 2
            if (r6 != 0) goto L8f
            return r2
        L8f:
            return r1
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fp.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        ee eeVar = this.f842;
        int iHashCode2 = 0;
        if (eeVar != null) {
            int i2 = f836 + 5;
            f835 = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = eeVar.hashCode();
            int i4 = f836 + 51;
            f835 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iHashCode = 0;
        }
        int i6 = iHashCode * 31;
        fq fqVar = this.f841;
        int iHashCode3 = (i6 + ((fqVar != null ? 'H' : '\r') != '\r' ? fqVar.hashCode() : 0)) * 31;
        fq fqVar2 = this.f840;
        if (fqVar2 == null) {
            i = f835 + 89;
        } else {
            int i7 = f835 + 85;
            f836 = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = fqVar2.hashCode();
            i = f835 + 53;
        }
        f836 = i % 128;
        int i9 = i % 2;
        return iHashCode3 + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m916((byte) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu), ((Process.getThreadPriority(0) + 20) >> 6) - 36, 523179864 - (ViewConfiguration.getScrollBarSize() >> 8), 157868217 - KeyEvent.normalizeMetaState(0)).intern());
        sb.append(this.f842);
        sb.append(m916((byte) View.MeasureSpec.getMode(0), (short) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 16), (-36) - (ViewConfiguration.getMinimumFlingVelocity() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 523179869, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 157868152).intern());
        if (this.f841 instanceof fk) {
            sb.append(m916((byte) (ViewConfiguration.getScrollBarSize() >> 8), (short) ((Process.myPid() >> 22) - 57), (-35) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), ExpandableListView.getPackedPositionChild(0L) + 523179870, 157868143 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern());
            int i = f835 + R$styleable.AppCompatTheme_windowMinWidthMinor;
            f836 = i % 128;
            int i2 = i % 2;
        } else {
            sb.append(m916((byte) (ViewConfiguration.getTouchSlop() >> 8), (short) ((ViewConfiguration.getTouchSlop() >> 8) - 29), View.resolveSizeAndState(0, 0, 0) - 36, TextUtils.indexOf("", "") + 523179870, 157868122 - View.resolveSizeAndState(0, 0, 0)).intern());
        }
        sb.append(this.f841);
        fq fqVar = this.f840;
        if (fqVar != null) {
            int i3 = f836;
            int i4 = i3 + R$styleable.AppCompatTheme_windowActionBar;
            f835 = i4 % 128;
            if (i4 % 2 == 0) {
                boolean z = fqVar instanceof fk;
                throw null;
            }
            if ((fqVar instanceof fk ? 'Y' : 'N') != 'Y') {
                sb.append(m916((byte) KeyEvent.keyCodeFromString(""), (short) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 30), (-16777252) - Color.rgb(0, 0, 0), 523179870 - TextUtils.getOffsetBefore("", 0), 157868122 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern());
            } else {
                int i5 = i3 + 93;
                f835 = i5 % 128;
                int i6 = i5 % 2;
                sb.append(m916((byte) TextUtils.getTrimmedLength(""), (short) (ExpandableListView.getPackedPositionChild(0L) - 56), (-36) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 523179869 - (ViewConfiguration.getJumpTapTimeout() >> 16), 157868144 - KeyEvent.normalizeMetaState(0)).intern());
            }
            sb.append(m916((byte) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), (short) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 55), (-35) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 523179871 - TextUtils.indexOf("", "", 0, 0), 157868212 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern());
            if (this.f840 instanceof fk) {
                sb.append(m916((byte) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (short) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) - 57), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 36, 523179869 - View.getDefaultSize(0, 0), 157868144 - View.combineMeasuredStates(0, 0)).intern());
            } else {
                sb.append(m916((byte) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (short) ((-29) - (ViewConfiguration.getWindowTouchSlop() >> 8)), Color.blue(0) - 36, 523179871 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), TextUtils.getOffsetBefore("", 0) + 157868122).intern());
            }
            sb.append(this.f840);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if ((r3.f842.m873(r4, r5).m836() ? 6 : 23) != 23) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return r3.f841.mo908(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        r0 = r3.f840;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r0 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        return r0.mo908(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        r4 = new com.ironsource.adqualitysdk.sdk.i.du(java.lang.Boolean.FALSE);
        r5 = com.ironsource.adqualitysdk.sdk.i.fp.f836 + 89;
        com.ironsource.adqualitysdk.sdk.i.fp.f835 = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r3.f842.m873(r4, r5).m836() != false) goto L17;
     */
    @Override // com.ironsource.adqualitysdk.sdk.i.fq
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.ironsource.adqualitysdk.sdk.i.du mo908(com.ironsource.adqualitysdk.sdk.i.dr r4, com.ironsource.adqualitysdk.sdk.i.cp r5) {
        /*
            r3 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.fp.f835
            int r0 = r0 + 19
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f836 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto Lf
            r0 = r1
            goto L10
        Lf:
            r0 = 1
        L10:
            if (r0 == 0) goto L1f
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r3.f842
            com.ironsource.adqualitysdk.sdk.i.du r0 = r0.m873(r4, r5)
            boolean r0 = r0.m836()
            if (r0 == 0) goto L3c
            goto L35
        L1f:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r3.f842
            com.ironsource.adqualitysdk.sdk.i.du r0 = r0.m873(r4, r5)
            boolean r0 = r0.m836()
            r2 = 34
            int r2 = r2 / r1
            r1 = 23
            if (r0 == 0) goto L32
            r0 = 6
            goto L33
        L32:
            r0 = r1
        L33:
            if (r0 == r1) goto L3c
        L35:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = r3.f841
            com.ironsource.adqualitysdk.sdk.i.du r4 = r0.mo908(r4, r5)
            return r4
        L3c:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = r3.f840
            if (r0 == 0) goto L45
            com.ironsource.adqualitysdk.sdk.i.du r4 = r0.mo908(r4, r5)
            return r4
        L45:
            com.ironsource.adqualitysdk.sdk.i.du r4 = new com.ironsource.adqualitysdk.sdk.i.du
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.<init>(r5)
            int r5 = com.ironsource.adqualitysdk.sdk.i.fp.f836
            int r5 = r5 + 89
            int r0 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.fp.f835 = r0
            int r5 = r5 % 2
            return r4
        L57:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fp.mo908(com.ironsource.adqualitysdk.sdk.i.dr, com.ironsource.adqualitysdk.sdk.i.cp):com.ironsource.adqualitysdk.sdk.i.du");
    }

    public fp(ee eeVar, fq fqVar, fq fqVar2) {
        this.f842 = eeVar;
        this.f841 = fqVar;
        this.f840 = fqVar2;
    }
}
