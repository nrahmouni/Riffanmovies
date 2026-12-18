package androidx.fragment.app.strictmode;

import androidx.fragment.app.Fragment;
import wh.p;

/* JADX INFO: compiled from: GetTargetFragmentRequestCodeUsageViolation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class GetTargetFragmentRequestCodeUsageViolation extends TargetFragmentUsageViolation {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTargetFragmentRequestCodeUsageViolation(Fragment fragment) {
        super(fragment, "Attempting to get target request code from fragment " + fragment);
        p.g(fragment, "fragment");
    }
}
