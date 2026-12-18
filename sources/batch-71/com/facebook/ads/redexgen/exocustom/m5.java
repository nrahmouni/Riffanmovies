package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.0x;
import com.facebook.ads.redexgen.X.0y;
import com.facebook.ads.redexgen.X.3T;
import com.facebook.ads.redexgen.X.Am;
import com.facebook.ads.redexgen.X.Ds;
import com.facebook.ads.redexgen.X.E9;
import com.facebook.ads.redexgen.X.EA;
import com.facebook.ads.redexgen.X.EU;
import com.facebook.ads.redexgen.X.oH;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class m5 implements EA {
    public static String[] A0B = {"ziZaTeBfSFNnIBcgtlZExnB4uOVj2q5B", "5IZt5NWgPCitKNTqtiA", "aLHVXVzU6ljMUMq9dZgrDfQ8JzHl8MF", "mvLcqO7QF6VGSUKAdCZC8bhhp8aLucng", "FQUZNhR4lN6thgMMBkcdaTgoY6ZzypcM", "72R8UBsha86AOqtb805OpiOBiH7oe8El", "AjNBccUrYW9zDFgtuo7TyJwkSvkBJU7y", "GkSBWsvGG5dBFRJxqtw9GV4lDtiTWOM"};
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;
    public final 3T A08;

    @MetaExoPlayerCustomization("This is no longer set in the constructor")
    public final EU A09;
    public final int A0A;

    public m5() {
        this(10000, 25000, 25000, 0.75f);
    }

    public m5(int i, int i2, int i3, float f) {
        this(null, -1, i, i2, i3, 1279, 719, f, 0.75f, 2000L, 3T.A00);
    }

    public m5(EU eu) {
        this(eu, -1, 10000, 25000, 25000, 1279, 719, 0.75f, 0.75f, 2000L, 3T.A00);
    }

    public m5(@MetaExoPlayerCustomization("No longer set through factory") EU eu, @MetaExoPlayerCustomization("Non standard variable; used in oculus") int i, @MetaExoPlayerCustomization("Removed from upstream") int i2, int i3, int i4, int i5, int i6, float f, float f2, long j, 3T r12) {
        this.A09 = eu;
        this.A0A = i;
        this.A05 = i2;
        this.A02 = i3;
        this.A06 = i4;
        this.A04 = i5;
        this.A03 = i6;
        this.A00 = f;
        this.A01 = f2;
        this.A07 = j;
        this.A08 = r12;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection$AdaptationCheckpoint> */
    private final 0y A00(oH oHVar, int[] iArr, int i, EU eu, Am<Ds> am) {
        return new 0y(oHVar, iArr, i, eu, this.A0A, this.A05, this.A02, this.A06, this.A04, this.A03, this.A00, this.A01, this.A07, am, this.A08);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection$AdaptationCheckpoint>> */
    public final InterfaceC0340lj[] A5T(E9[] e9Arr, EU eu, mL mLVar, Timeline timeline) {
        InterfaceC0340lj interfaceC0340ljA00;
        Am amA01 = 0y.A01(e9Arr);
        InterfaceC0340lj[] interfaceC0340ljArr = new InterfaceC0340lj[e9Arr.length];
        for (int i = 0; i < e9Arr.length; i++) {
            E9 e9 = e9Arr[i];
            if (e9 != null && e9.A02.length != 0) {
                int length = e9.A02.length;
                if (A0B[3].length() != 32) {
                    throw new RuntimeException();
                }
                A0B[1] = "4JDRhnBkti3";
                if (length == 1) {
                    interfaceC0340ljA00 = new 0x(e9.A01, e9.A02[0], e9.A00);
                } else {
                    interfaceC0340ljA00 = A00(e9.A01, e9.A02, e9.A00, eu, (Am) amA01.get(i));
                }
                interfaceC0340ljArr[i] = interfaceC0340ljA00;
            }
        }
        return interfaceC0340ljArr;
    }
}
