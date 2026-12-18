package io.bidmachine.utils.version;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class Version implements Comparable<Version> {
    private final int major;
    private final int minor;
    private final int patch;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Version version = (Version) obj;
        return this.major == version.major && this.minor == version.minor && this.patch == version.patch;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.major), Integer.valueOf(this.minor), Integer.valueOf(this.patch));
    }

    @Override // java.lang.Comparable
    public int compareTo(Version version) {
        int iCompare = Integer.compare(this.major, version.major);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Integer.compare(this.minor, version.minor);
        return iCompare2 != 0 ? iCompare2 : Integer.compare(this.patch, version.patch);
    }

    @NonNull
    public String toString() {
        return this.major + "." + this.minor + "." + this.patch;
    }

    public Version(int i, int i2, int i3) {
        this.major = i;
        this.minor = i2;
        this.patch = i3;
    }

    @Nullable
    public static Version parseVersion(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 0) {
                return null;
            }
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            i3 = (i3 * 100) + Integer.parseInt(strArrSplit[i4]);
                        } else {
                            i3 = Integer.parseInt(strArrSplit[2]);
                        }
                    } else {
                        i2 = Integer.parseInt(strArrSplit[1]);
                    }
                } else {
                    i = Integer.parseInt(strArrSplit[0]);
                }
            }
            return new Version(i, i2, i3);
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean isAfter(@NonNull Version version) {
        if (compareTo(version) > 0) {
            return true;
        }
        return false;
    }

    public boolean isAfterOrEquals(@NonNull Version version) {
        if (compareTo(version) >= 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(@NonNull Version version) {
        if (compareTo(version) < 0) {
            return true;
        }
        return false;
    }

    public boolean isBeforeOrEquals(@NonNull Version version) {
        if (compareTo(version) <= 0) {
            return true;
        }
        return false;
    }
}
