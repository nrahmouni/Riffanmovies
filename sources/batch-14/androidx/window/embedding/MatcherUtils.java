package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import fi.b0;
import fi.y;
import wh.p;

/* JADX INFO: compiled from: MatcherUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@ExperimentalWindowApi
public final class MatcherUtils {
    public static final MatcherUtils INSTANCE = new MatcherUtils();
    public static final boolean sDebugMatchers = false;
    public static final String sMatchersTag = "SplitRuleResolution";

    private MatcherUtils() {
    }

    private final boolean wildcardMatch(String str, String str2) {
        if (!b0.U(str2, "*", false, 2, null)) {
            return false;
        }
        if (p.b(str2, "*")) {
            return true;
        }
        if (!(b0.i0(str2, "*", 0, false, 6, null) == b0.o0(str2, "*", 0, false, 6, null) && y.A(str2, "*", false, 2, null))) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end".toString());
        }
        String strSubstring = str2.substring(0, str2.length() - 1);
        p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return y.O(str, strSubstring, false, 2, null);
    }

    public final boolean areActivityOrIntentComponentsMatching$window_release(Activity activity, ComponentName componentName) {
        ComponentName component;
        p.g(activity, "activity");
        p.g(componentName, "ruleComponent");
        if (areComponentsMatching$window_release(activity.getComponentName(), componentName)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent == null || (component = intent.getComponent()) == null) {
            return false;
        }
        return INSTANCE.areComponentsMatching$window_release(component, componentName);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d */
    /* JADX WARN: Code duplicated, block: B:26:0x0087 */
    public final boolean areComponentsMatching$window_release(ComponentName componentName, ComponentName componentName2) {
        boolean z;
        boolean z2;
        p.g(componentName2, "ruleComponent");
        if (componentName == null) {
            return p.b(componentName2.getPackageName(), "*") && p.b(componentName2.getClassName(), "*");
        }
        String string = componentName.toString();
        p.f(string, "activityComponent.toString()");
        if (!(!b0.U(string, "*", false, 2, null))) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.".toString());
        }
        if (p.b(componentName.getPackageName(), componentName2.getPackageName())) {
            z = true;
        } else {
            String packageName = componentName.getPackageName();
            p.f(packageName, "activityComponent.packageName");
            String packageName2 = componentName2.getPackageName();
            p.f(packageName2, "ruleComponent.packageName");
            if (wildcardMatch(packageName, packageName2)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (p.b(componentName.getClassName(), componentName2.getClassName())) {
            z2 = true;
        } else {
            String className = componentName.getClassName();
            p.f(className, "activityComponent.className");
            String className2 = componentName2.getClassName();
            p.f(className2, "ruleComponent.className");
            if (wildcardMatch(className, className2)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z && z2;
    }
}
