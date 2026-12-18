package com.fyber.inneractive.sdk.config.global;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j implements d {
    public final String a;
    public final boolean b;

    /* JADX WARN: Code duplicated, block: B:47:0x0108 */
    /* JADX WARN: Code duplicated, block: B:48:0x010b */
    /* JADX WARN: Code duplicated, block: B:50:0x010f */
    /* JADX WARN: Code duplicated, block: B:70:? */
    @Override // com.fyber.inneractive.sdk.config.global.d
    public final boolean a(e eVar) {
        boolean z;
        boolean z2;
        if (TextUtils.isEmpty(this.a)) {
            return false;
        }
        String version = InneractiveAdManager.getVersion();
        IAlog.a("%s: shouldApply - running version: %s", new Object[]{"j", version});
        IAlog.a("%s: shouldApply - filter version: %s", new Object[]{"j", this.a});
        String[] strArrSplit = version.split("\\.", 4);
        String[] strArrSplit2 = this.a.split("\\.", 4);
        String str = strArrSplit2[strArrSplit2.length - 1];
        if (str.equals("*")) {
            int i = 0;
            while (true) {
                if (i >= strArrSplit2.length - 1) {
                    IAlog.a("%s: shouldApplyByAsterix - version aligned with filter. do not apply", new Object[]{"j"});
                    z2 = false;
                    break;
                }
                if (strArrSplit.length < i) {
                    IAlog.a("%s: shouldApplyByAsterix - running version is shorter than filter. applying", new Object[]{"j"});
                } else if (strArrSplit[i].equals(strArrSplit2[i])) {
                    i++;
                } else {
                    IAlog.a("%s: shouldApplyByAsterix - running version does not comply with filter. applying", new Object[]{"j"});
                }
                z2 = true;
                break;
            }
            IAlog.a("%s: shouldApply - * version match: %b", new Object[]{"j", Boolean.valueOf(!z2)});
            if (z2) {
                return this.b;
            }
            return !this.b;
        }
        if (!str.equals("+")) {
            boolean zEqualsIgnoreCase = this.a.equalsIgnoreCase(version);
            boolean z3 = !zEqualsIgnoreCase;
            IAlog.a("%s: shouldApply - exact version match: %b", new Object[]{"j", Boolean.valueOf(zEqualsIgnoreCase)});
            if (z3) {
                return this.b;
            }
            return !this.b;
        }
        int i2 = 0;
        while (true) {
            if (i2 < strArrSplit2.length - 1) {
                if (strArrSplit.length < i2) {
                    IAlog.a("%s: shouldApplyByPlus - running version is shorter than filter. applying", new Object[]{"j"});
                } else {
                    try {
                        int iIntValue = Integer.valueOf(strArrSplit2[i2]).intValue();
                        int iIntValue2 = Integer.valueOf(strArrSplit[i2]).intValue();
                        if (iIntValue2 > iIntValue) {
                            IAlog.a("%s: shouldApplyByPlus - running version is greater than the filter's version. no filter needed", new Object[]{"j"});
                        } else if (iIntValue2 < iIntValue) {
                            IAlog.a("%s: shouldApplyByPlus - running version is lower than the filter's version. applying filter ", new Object[]{"j"});
                        } else {
                            i2++;
                        }
                    } catch (NumberFormatException e) {
                        IAlog.a("%s: shouldApplyByPlus - Error in version string! Not a number. %s", new Object[]{"j", e.getMessage()});
                    }
                }
                z = true;
                IAlog.a("%s: shouldApply - + version match: %b", new Object[]{"j", Boolean.valueOf(!z)});
                if (z) {
                    return this.b;
                }
                if (this.b) {
                    return false;
                }
                return true;
            }
            IAlog.a("%s: shouldApplyByAsterix - version aligned with filter. do not apply", new Object[]{"j"});
            z = false;
            IAlog.a("%s: shouldApply - + version match: %b", new Object[]{"j", Boolean.valueOf(!z)});
            if (z) {
                return this.b;
            }
            if (this.b) {
                return true;
            }
            return false;
        }
    }

    public final String toString() {
        return "sdk - " + this.a + " include: " + this.b;
    }

    public j(boolean z, String str) {
        this.a = str;
        this.b = z;
    }
}
