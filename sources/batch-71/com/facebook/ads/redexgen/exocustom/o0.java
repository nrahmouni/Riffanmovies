package com.facebook.ads.redexgen.exocustom;

import android.os.Bundle;
import com.facebook.ads.androidx.media3.common.text.Cue;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.3S;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class o0 implements 1S {
    public final long A00;

    @MetaExoPlayerCustomization("Oculus does not work well with Google Guava")
    public final List<o2> A01;
    public static final o0 A03 = new o0(MetaExoPlayerCustomizedCollections.A01(), 0L);
    public static final String A04 = 4a.A0h(0);
    public static final String A05 = 4a.A0h(1);
    public static final 1R<o0> A02 = new 1R() { // from class: com.facebook.ads.redexgen.X.o1
        public final 1S A6X(Bundle bundle) {
            return o0.A00(bundle);
        }
    };

    @MetaExoPlayerCustomization("Oculus does not work well with Google Guava")
    public o0(List<o2> list, long j) {
        this.A01 = MetaExoPlayerCustomizedCollections.A03((o2[]) list.toArray(new o2[0]));
        this.A00 = j;
    }

    public static final o0 A00(Bundle bundle) {
        List listA01;
        List<Cue> cues = bundle.getParcelableArrayList(A04);
        if (cues == null) {
            listA01 = MetaExoPlayerCustomizedCollections.A01();
        } else {
            listA01 = 3S.A01(o2.A0I, cues);
        }
        return new o0(listA01, bundle.getLong(A05));
    }
}
