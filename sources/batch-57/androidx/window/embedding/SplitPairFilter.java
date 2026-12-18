package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import fi.b0;
import wh.p;

/* JADX INFO: compiled from: SplitPairFilter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@ExperimentalWindowApi
public final class SplitPairFilter {
    private final ComponentName primaryActivityName;
    private final String secondaryActivityIntentAction;
    private final ComponentName secondaryActivityName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitPairFilter)) {
            return false;
        }
        SplitPairFilter splitPairFilter = (SplitPairFilter) obj;
        return p.b(this.primaryActivityName, splitPairFilter.primaryActivityName) && p.b(this.secondaryActivityName, splitPairFilter.secondaryActivityName) && p.b(this.secondaryActivityIntentAction, splitPairFilter.secondaryActivityIntentAction);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005d */
    /* JADX WARN: Code duplicated, block: B:26:0x007b */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1 */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:62:0x0113 */
    /* JADX WARN: Code duplicated, block: B:63:0x0114 */
    /* JADX WARN: Code duplicated, block: B:65:0x011e */
    /* JADX WARN: Code duplicated, block: B:67:0x0128 */
    public SplitPairFilter(ComponentName componentName, ComponentName componentName2, String str) {
        boolean z;
        boolean z2;
        Object obj;
        int i;
        CharSequence charSequence;
        boolean z3;
        String str2;
        boolean z4;
        boolean z5;
        p.g(componentName, "primaryActivityName");
        p.g(componentName2, "secondaryActivityName");
        this.primaryActivityName = componentName;
        this.secondaryActivityName = componentName2;
        this.secondaryActivityIntentAction = str;
        String packageName = componentName.getPackageName();
        p.f(packageName, "primaryActivityName.packageName");
        String className = componentName.getClassName();
        p.f(className, "primaryActivityName.className");
        String packageName2 = componentName2.getPackageName();
        p.f(packageName2, "secondaryActivityName.packageName");
        String className2 = componentName2.getClassName();
        p.f(className2, "secondaryActivityName.className");
        boolean z6 = true;
        if (packageName.length() == 0) {
            z = false;
        } else {
            if (packageName2.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        if (!z) {
            throw new IllegalArgumentException("Package name must not be empty".toString());
        }
        if (className.length() == 0) {
            z2 = false;
        } else {
            if (className2.length() == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        if (!z2) {
            throw new IllegalArgumentException("Activity class name must not be empty.".toString());
        }
        if (!(!b0.U(packageName, "*", false, 2, null) || b0.i0(packageName, "*", 0, false, 6, null) == packageName.length() + (-1))) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.".toString());
        }
        if (b0.U(className, "*", false, 2, null)) {
            obj = null;
            i = 2;
            charSequence = "*";
            z3 = false;
            str2 = className2;
            if (b0.i0(className, "*", 0, false, 6, null) != className.length() - 1) {
                z4 = false;
            }
            if (z4) {
                throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.".toString());
            }
            if (b0.U(packageName2, charSequence, z3, i, obj) || b0.i0(packageName2, "*", 0, false, 6, null) == packageName2.length() - 1) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (z5) {
                throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.".toString());
            }
            if (b0.U(str2, charSequence, z3, i, obj) && b0.i0(str2, "*", 0, false, 6, null) != str2.length() - 1) {
                z6 = z3;
            }
            if (z6) {
                throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.".toString());
            }
        }
        obj = null;
        i = 2;
        charSequence = "*";
        z3 = false;
        str2 = className2;
        z4 = true;
        if (z4) {
            throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.".toString());
        }
        if (b0.U(packageName2, charSequence, z3, i, obj)) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (z5) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.".toString());
        }
        if (b0.U(str2, charSequence, z3, i, obj)) {
            z6 = z3;
        }
        if (z6) {
            throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.".toString());
        }
    }

    public final ComponentName getPrimaryActivityName() {
        return this.primaryActivityName;
    }

    public final String getSecondaryActivityIntentAction() {
        return this.secondaryActivityIntentAction;
    }

    public final ComponentName getSecondaryActivityName() {
        return this.secondaryActivityName;
    }

    public int hashCode() {
        int iHashCode = ((this.primaryActivityName.hashCode() * 31) + this.secondaryActivityName.hashCode()) * 31;
        String str = this.secondaryActivityIntentAction;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean matchesActivityIntentPair(Activity activity, Intent intent) {
        p.g(activity, "primaryActivity");
        p.g(intent, "secondaryActivityIntent");
        ComponentName componentName = activity.getComponentName();
        MatcherUtils matcherUtils = MatcherUtils.INSTANCE;
        if (!matcherUtils.areComponentsMatching$window_release(componentName, this.primaryActivityName) || !matcherUtils.areComponentsMatching$window_release(intent.getComponent(), this.secondaryActivityName)) {
            return false;
        }
        String str = this.secondaryActivityIntentAction;
        return str == null || p.b(str, intent.getAction());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0041 */
    public final boolean matchesActivityPair(Activity activity, Activity activity2) {
        boolean z;
        p.g(activity, "primaryActivity");
        p.g(activity2, "secondaryActivity");
        MatcherUtils matcherUtils = MatcherUtils.INSTANCE;
        boolean z2 = matcherUtils.areComponentsMatching$window_release(activity.getComponentName(), this.primaryActivityName) && matcherUtils.areComponentsMatching$window_release(activity2.getComponentName(), this.secondaryActivityName);
        if (activity2.getIntent() == null) {
            return z2;
        }
        if (z2) {
            Intent intent = activity2.getIntent();
            p.f(intent, "secondaryActivity.intent");
            z = matchesActivityIntentPair(activity, intent);
        }
        return z;
    }

    public String toString() {
        return "SplitPairFilter{primaryActivityName=" + this.primaryActivityName + ", secondaryActivityName=" + this.secondaryActivityName + ", secondaryActivityAction=" + ((Object) this.secondaryActivityIntentAction) + '}';
    }
}
