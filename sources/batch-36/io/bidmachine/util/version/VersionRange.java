package io.bidmachine.util.version;

import fi.y;
import java.util.List;
import java.util.ListIterator;
import jh.b0;
import jh.s;
import kotlin.text.Regex;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: VersionRange.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class VersionRange {
    public static final Companion Companion = new Companion(null);
    private final Version from;
    private final boolean isInclusiveFrom;
    private final boolean isInclusiveTo;
    private final Version to;

    /* JADX INFO: compiled from: VersionRange.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final VersionRange parseVersionRange(String str) {
            List listH;
            if (str == null || str.length() == 0) {
                return null;
            }
            try {
                boolean zO = y.O(str, "[", false, 2, null);
                boolean zO2 = y.O(str, "(", false, 2, null);
                if (zO || zO2) {
                    str = str.substring(1);
                    p.f(str, "this as java.lang.String).substring(startIndex)");
                } else {
                    zO = true;
                }
                boolean zA = y.A(str, "]", false, 2, null);
                boolean zA2 = y.A(str, ")", false, 2, null);
                if (zA || zA2) {
                    str = str.substring(0, str.length() - 1);
                    p.f(str, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    zA = true;
                }
                List listSplit = new Regex("-").split(str, 0);
                if (!listSplit.isEmpty()) {
                    ListIterator listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listH = s.h();
                            break;
                        }
                        if (!(((String) listIterator.previous()).length() == 0)) {
                            listH = b0.w0(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    listH = s.h();
                    break;
                }
                String[] strArr = (String[]) listH.toArray(new String[0]);
                if (strArr.length >= 2) {
                    Version.Companion companion = Version.Companion;
                    return new VersionRange(companion.parseVersion(strArr[0]), companion.parseVersion(strArr[1]), zO, zA);
                }
                Version version = Version.Companion.parseVersion(str);
                if (version != null) {
                    return new VersionRange(version, version, zO, zA);
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }

        public final boolean isAfter(Version version, Version version2, boolean z) {
            p.g(version, "border");
            p.g(version2, "version");
            return (z && version2.isAfterOrEquals(version)) || (!z && version2.isAfter(version));
        }

        public final boolean isBefore(Version version, Version version2, boolean z) {
            p.g(version, "border");
            p.g(version2, "version");
            return (z && version2.isBeforeOrEquals(version)) || (!z && version2.isBefore(version));
        }
    }

    public static final boolean isAfter(Version version, Version version2, boolean z) {
        return Companion.isAfter(version, version2, z);
    }

    public static final boolean isBefore(Version version, Version version2, boolean z) {
        return Companion.isBefore(version, version2, z);
    }

    public static final VersionRange parseVersionRange(String str) {
        return Companion.parseVersionRange(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !p.b(VersionRange.class, obj.getClass())) {
            return false;
        }
        VersionRange versionRange = (VersionRange) obj;
        return this.isInclusiveFrom == versionRange.isInclusiveFrom && this.isInclusiveTo == versionRange.isInclusiveTo && p.b(this.from, versionRange.from) && p.b(this.to, versionRange.to);
    }

    public final boolean contains(Version version) {
        Version version2;
        p.g(version, "version");
        Version version3 = this.from;
        if (version3 != null && this.to != null) {
            Companion companion = Companion;
            if (companion.isAfter(version3, version, this.isInclusiveFrom) && companion.isBefore(this.to, version, this.isInclusiveTo)) {
                return true;
            }
        }
        Version version4 = this.from;
        if (version4 != null && this.to == null && Companion.isAfter(version4, version, this.isInclusiveFrom)) {
            return true;
        }
        if (this.from == null && (version2 = this.to) != null && Companion.isBefore(version2, version, this.isInclusiveTo)) {
            return true;
        }
        return this.from == null && this.to == null;
    }

    public VersionRange(Version version, Version version2, boolean z, boolean z2) {
        this.from = version;
        this.to = version2;
        this.isInclusiveFrom = z;
        this.isInclusiveTo = z2;
    }
}
