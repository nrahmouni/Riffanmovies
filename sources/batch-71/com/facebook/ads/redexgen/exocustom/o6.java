package com.facebook.ads.redexgen.exocustom;

import android.os.Bundle;
import com.facebook.ads.androidx.media3.common.Tracks;
import com.facebook.ads.redexgen.X.1R;
import com.facebook.ads.redexgen.X.1S;
import com.facebook.ads.redexgen.X.3S;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class o6 implements 1S {

    @MetaExoPlayerCustomization("Remove Immutable List for Oculus")
    public final List<o7> A00;
    public static String[] A01 = {"0eRTZm", "wsJdmo7HTY", "VHUY43wJh5fnSZ3wEvYR5lxV3yQqNNMU", "k8", "kUjTCgoRRteoZ0", "6rJamNQt6U89KJOuF", "xAstRHAahUkfHwQSYEnj0qzfqp", "GuXFY9846UfmIsqOXXuGkg4YoPfa8R1b"};
    public static final o6 A03 = new o6(new ArrayList());
    public static final String A04 = 4a.A0h(0);
    public static final 1R<o6> A02 = new 1R() { // from class: com.facebook.ads.redexgen.X.o9
        public final 1S A6X(Bundle bundle) {
            return o6.A00(bundle);
        }
    };

    public o6(List<o7> list) {
        this.A00 = MetaExoPlayerCustomizedCollections.A03((o7[]) list.toArray(new o7[0]));
    }

    public static /* synthetic */ o6 A00(Bundle bundle) {
        List<Tracks.Group> groups;
        List<Tracks.Group> groups2 = bundle.getParcelableArrayList(A04);
        if (groups2 == null) {
            groups = Collections.emptyList();
        } else {
            groups = 3S.A01(o7.A05, groups2);
        }
        return new o6(groups);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.A00.equals(((o6) obj).A00);
        }
        String[] strArr = A01;
        if (strArr[2].charAt(26) == strArr[7].charAt(26)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "oFMxQz";
        strArr2[3] = "4E";
        return false;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
