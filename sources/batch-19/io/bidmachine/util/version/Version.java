package io.bidmachine.util.version;

import java.util.List;
import java.util.ListIterator;
import jh.b0;
import jh.s;
import kotlin.text.Regex;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Version.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Version implements Comparable<Version> {
    public static final Companion Companion = new Companion(null);
    private final int major;
    private final int minor;
    private final int patch;

    /* JADX INFO: compiled from: Version.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final Version parseVersion(String str) {
            List listH;
            if (str == null || str.length() == 0) {
                return null;
            }
            try {
                List listSplit = new Regex("\\.").split(str, 0);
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
                if (strArr.length == 0) {
                    return null;
                }
                int length = strArr.length;
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (i < length) {
                    if (i == 0) {
                        i2 = Integer.parseInt(strArr[0]);
                    } else if (i != 1) {
                        i4 = i != 2 ? (i4 * 100) + Integer.parseInt(strArr[i]) : Integer.parseInt(strArr[2]);
                    } else {
                        i3 = Integer.parseInt(strArr[1]);
                    }
                    i++;
                }
                return new Version(i2, i3, i4);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    private final int component1() {
        return this.major;
    }

    private final int component2() {
        return this.minor;
    }

    private final int component3() {
        return this.patch;
    }

    public static /* synthetic */ Version copy$default(Version version, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = version.major;
        }
        if ((i4 & 2) != 0) {
            i2 = version.minor;
        }
        if ((i4 & 4) != 0) {
            i3 = version.patch;
        }
        return version.copy(i, i2, i3);
    }

    public static final Version parseVersion(String str) {
        return Companion.parseVersion(str);
    }

    public final Version copy(int i, int i2, int i3) {
        return new Version(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.major == version.major && this.minor == version.minor && this.patch == version.patch;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.major) * 31) + Integer.hashCode(this.minor)) * 31) + Integer.hashCode(this.patch);
    }

    @Override // java.lang.Comparable
    public int compareTo(Version version) {
        p.g(version, "other");
        int i = p.i(this.major, version.major);
        if (i != 0) {
            return i;
        }
        int i2 = p.i(this.minor, version.minor);
        return i2 != 0 ? i2 : p.i(this.patch, version.patch);
    }

    public final boolean isAfter(Version version) {
        p.g(version, "version");
        return compareTo(version) > 0;
    }

    public final boolean isAfterOrEquals(Version version) {
        p.g(version, "version");
        return compareTo(version) >= 0;
    }

    public final boolean isBefore(Version version) {
        p.g(version, "version");
        return compareTo(version) < 0;
    }

    public final boolean isBeforeOrEquals(Version version) {
        p.g(version, "version");
        return compareTo(version) <= 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.major);
        sb.append('.');
        sb.append(this.minor);
        sb.append('.');
        sb.append(this.patch);
        return sb.toString();
    }

    public Version(int i, int i2, int i3) {
        this.major = i;
        this.minor = i2;
        this.patch = i3;
    }
}
