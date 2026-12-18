package okhttp3;

import fi.b0;
import fi.y;
import java.util.concurrent.TimeUnit;
import kf.b;
import okhttp3.internal.Util;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: CacheControl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class CacheControl {
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;
    public static final Companion Companion = new Companion(null);
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();

    /* JADX INFO: compiled from: CacheControl.kt */
    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        private final int clampToInt(long j2) {
            if (j2 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j2;
        }

        public final Builder immutable() {
            this.immutable = true;
            return this;
        }

        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        public final Builder noStore() {
            this.noStore = true;
            return this;
        }

        public final Builder noTransform() {
            this.noTransform = true;
            return this;
        }

        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
            return this;
        }

        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }

        public final Builder maxAge(int i, TimeUnit timeUnit) {
            p.g(timeUnit, "timeUnit");
            if (!(i >= 0)) {
                throw new IllegalArgumentException(p.p("maxAge < 0: ", Integer.valueOf(i)).toString());
            }
            this.maxAgeSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }

        public final Builder maxStale(int i, TimeUnit timeUnit) {
            p.g(timeUnit, "timeUnit");
            if (!(i >= 0)) {
                throw new IllegalArgumentException(p.p("maxStale < 0: ", Integer.valueOf(i)).toString());
            }
            this.maxStaleSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }

        public final Builder minFresh(int i, TimeUnit timeUnit) {
            p.g(timeUnit, "timeUnit");
            if (!(i >= 0)) {
                throw new IllegalArgumentException(p.p("minFresh < 0: ", Integer.valueOf(i)).toString());
            }
            this.minFreshSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }
    }

    /* JADX INFO: compiled from: CacheControl.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public static /* synthetic */ int indexOfElement$default(Companion companion, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.indexOfElement(str, str2, i);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004c */
        /* JADX WARN: Code duplicated, block: B:28:0x00c0 */
        /* JADX WARN: Code duplicated, block: B:39:0x00f2 */
        /* JADX WARN: Code duplicated, block: B:42:0x0100 */
        /* JADX WARN: Code duplicated, block: B:54:0x013b */
        /* JADX WARN: Code duplicated, block: B:57:0x0149 */
        /* JADX WARN: Code duplicated, block: B:75:0x00d2 */
        /* JADX WARN: Code duplicated, block: B:76:0x00e0 */
        /* JADX WARN: Code duplicated, block: B:77:0x00cc */
        /* JADX WARN: Code duplicated, block: B:78:0x0170 */
        /* JADX WARN: Code duplicated, block: B:79:0x00da */
        /* JADX WARN: Code duplicated, block: B:80:0x0108 */
        /* JADX WARN: Code duplicated, block: B:81:0x0116 */
        /* JADX WARN: Code duplicated, block: B:82:0x0124 */
        /* JADX WARN: Code duplicated, block: B:83:0x0152 */
        /* JADX WARN: Code duplicated, block: B:84:0x0161 */
        /* JADX WARN: Code duplicated, block: B:85:0x00ed */
        /* JADX WARN: Code duplicated, block: B:86:0x00e8 */
        /* JADX WARN: Code duplicated, block: B:87:0x00fa */
        /* JADX WARN: Code duplicated, block: B:88:0x0133 */
        /* JADX WARN: Code duplicated, block: B:89:0x0143 */
        /* JADX WARN: Code duplicated, block: B:90:0x0168 */
        /* JADX WARN: Code duplicated, block: B:91:0x0159 */
        /* JADX WARN: Code duplicated, block: B:92:0x012b */
        /* JADX WARN: Code duplicated, block: B:93:0x011c */
        /* JADX WARN: Code duplicated, block: B:94:0x010e */
        public final CacheControl parse(Headers headers) {
            int iIndexOfElement;
            int iIndexOfElement2;
            String string;
            String string2;
            Headers headers2 = headers;
            p.g(headers2, "headers");
            int size = headers.size();
            boolean z = true;
            boolean z2 = true;
            int i = 0;
            String str = null;
            boolean z3 = false;
            boolean z4 = false;
            int nonNegativeInt = -1;
            int nonNegativeInt2 = -1;
            boolean z5 = false;
            boolean z6 = false;
            boolean z8 = false;
            int nonNegativeInt3 = -1;
            int nonNegativeInt4 = -1;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            while (i < size) {
                int i2 = i + 1;
                String strName = headers2.name(i);
                String strValue = headers2.value(i);
                if (y.B(strName, "Cache-Control", z)) {
                    if (str == null) {
                        str = strValue;
                    }
                    iIndexOfElement = 0;
                    while (iIndexOfElement < strValue.length()) {
                        iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                        String strSubstring = strValue.substring(iIndexOfElement, iIndexOfElement2);
                        p.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = b0.e1(strSubstring).toString();
                        if (iIndexOfElement2 != strValue.length() || strValue.charAt(iIndexOfElement2) == ',' || strValue.charAt(iIndexOfElement2) == ';') {
                            iIndexOfElement = iIndexOfElement2 + 1;
                            string2 = null;
                        } else {
                            int iIndexOfNonWhitespace = Util.indexOfNonWhitespace(strValue, iIndexOfElement2 + 1);
                            if (iIndexOfNonWhitespace >= strValue.length() || strValue.charAt(iIndexOfNonWhitespace) != '\"') {
                                iIndexOfElement = indexOfElement(strValue, ",;", iIndexOfNonWhitespace);
                                String strSubstring2 = strValue.substring(iIndexOfNonWhitespace, iIndexOfElement);
                                p.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                string2 = b0.e1(strSubstring2).toString();
                            } else {
                                int i3 = iIndexOfNonWhitespace + 1;
                                int iH0 = b0.h0(strValue, '\"', i3, false, 4, null);
                                string2 = strValue.substring(i3, iH0);
                                p.f(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                                iIndexOfElement = iH0 + 1;
                            }
                        }
                        z = true;
                        if (y.B("no-cache", string, true)) {
                            z3 = true;
                        } else if (y.B("no-store", string, true)) {
                            z4 = true;
                        } else if (y.B("max-age", string, true)) {
                            nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                        } else if (y.B("s-maxage", string, true)) {
                            nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                        } else if (y.B("private", string, true)) {
                            z5 = true;
                        } else if (y.B("public", string, true)) {
                            z6 = true;
                        } else if (y.B("must-revalidate", string, true)) {
                            z8 = true;
                        } else if (y.B("max-stale", string, true)) {
                            nonNegativeInt3 = Util.toNonNegativeInt(string2, Integer.MAX_VALUE);
                        } else if (y.B("min-fresh", string, true)) {
                            nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                        } else if (y.B("only-if-cached", string, true)) {
                            z9 = true;
                        } else if (y.B("no-transform", string, true)) {
                            z10 = true;
                        } else if (y.B("immutable", string, true)) {
                            z11 = true;
                        }
                    }
                    headers2 = headers;
                    i = i2;
                } else {
                    if (y.B(strName, "Pragma", z)) {
                    }
                    headers2 = headers;
                    i = i2;
                }
                z2 = false;
                iIndexOfElement = 0;
                while (iIndexOfElement < strValue.length()) {
                    iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                    String strSubstring3 = strValue.substring(iIndexOfElement, iIndexOfElement2);
                    p.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = b0.e1(strSubstring3).toString();
                    if (iIndexOfElement2 != strValue.length()) {
                        iIndexOfElement = iIndexOfElement2 + 1;
                        string2 = null;
                    } else {
                        iIndexOfElement = iIndexOfElement2 + 1;
                        string2 = null;
                    }
                    z = true;
                    if (y.B("no-cache", string, true)) {
                        z3 = true;
                    } else if (y.B("no-store", string, true)) {
                        z4 = true;
                    } else if (y.B("max-age", string, true)) {
                        nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                    } else if (y.B("s-maxage", string, true)) {
                        nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                    } else if (y.B("private", string, true)) {
                        z5 = true;
                    } else if (y.B("public", string, true)) {
                        z6 = true;
                    } else if (y.B("must-revalidate", string, true)) {
                        z8 = true;
                    } else if (y.B("max-stale", string, true)) {
                        nonNegativeInt3 = Util.toNonNegativeInt(string2, Integer.MAX_VALUE);
                    } else if (y.B("min-fresh", string, true)) {
                        nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                    } else if (y.B("only-if-cached", string, true)) {
                        z9 = true;
                    } else if (y.B("no-transform", string, true)) {
                        z10 = true;
                    } else if (y.B("immutable", string, true)) {
                        z11 = true;
                    }
                }
                headers2 = headers;
                i = i2;
            }
            return new CacheControl(z3, z4, nonNegativeInt, nonNegativeInt2, z5, z6, z8, nonNegativeInt3, nonNegativeInt4, z9, z10, z11, !z2 ? null : str, null);
        }

        private final int indexOfElement(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                int i2 = i + 1;
                if (b0.T(str2, str.charAt(i), false, 2, null)) {
                    return i;
                }
                i = i2;
            }
            return str.length();
        }
    }

    private CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z8, boolean z9, String str) {
        this.noCache = z;
        this.noStore = z2;
        this.maxAgeSeconds = i;
        this.sMaxAgeSeconds = i2;
        this.isPrivate = z3;
        this.isPublic = z4;
        this.mustRevalidate = z5;
        this.maxStaleSeconds = i3;
        this.minFreshSeconds = i4;
        this.onlyIfCached = z6;
        this.noTransform = z8;
        this.immutable = z9;
        this.headerValue = str;
    }

    public /* synthetic */ CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z8, boolean z9, String str, i iVar) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z8, z9, str);
    }

    public static final CacheControl parse(Headers headers) {
        return Companion.parse(headers);
    }

    /* JADX INFO: renamed from: -deprecated_immutable, reason: not valid java name */
    public final boolean m26deprecated_immutable() {
        return this.immutable;
    }

    /* JADX INFO: renamed from: -deprecated_maxAgeSeconds, reason: not valid java name */
    public final int m27deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_maxStaleSeconds, reason: not valid java name */
    public final int m28deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_minFreshSeconds, reason: not valid java name */
    public final int m29deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_mustRevalidate, reason: not valid java name */
    public final boolean m30deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: -deprecated_noCache, reason: not valid java name */
    public final boolean m31deprecated_noCache() {
        return this.noCache;
    }

    /* JADX INFO: renamed from: -deprecated_noStore, reason: not valid java name */
    public final boolean m32deprecated_noStore() {
        return this.noStore;
    }

    /* JADX INFO: renamed from: -deprecated_noTransform, reason: not valid java name */
    public final boolean m33deprecated_noTransform() {
        return this.noTransform;
    }

    /* JADX INFO: renamed from: -deprecated_onlyIfCached, reason: not valid java name */
    public final boolean m34deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    /* JADX INFO: renamed from: -deprecated_sMaxAgeSeconds, reason: not valid java name */
    public final int m35deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public final boolean immutable() {
        return this.immutable;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    public final boolean noCache() {
        return this.noCache;
    }

    public final boolean noStore() {
        return this.noStore;
    }

    public final boolean noTransform() {
        return this.noTransform;
    }

    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (noCache()) {
            sb.append("no-cache, ");
        }
        if (noStore()) {
            sb.append("no-store, ");
        }
        if (maxAgeSeconds() != -1) {
            sb.append("max-age=");
            sb.append(maxAgeSeconds());
            sb.append(", ");
        }
        if (sMaxAgeSeconds() != -1) {
            sb.append("s-maxage=");
            sb.append(sMaxAgeSeconds());
            sb.append(", ");
        }
        if (isPrivate()) {
            sb.append("private, ");
        }
        if (isPublic()) {
            sb.append("public, ");
        }
        if (mustRevalidate()) {
            sb.append("must-revalidate, ");
        }
        if (maxStaleSeconds() != -1) {
            sb.append("max-stale=");
            sb.append(maxStaleSeconds());
            sb.append(", ");
        }
        if (minFreshSeconds() != -1) {
            sb.append("min-fresh=");
            sb.append(minFreshSeconds());
            sb.append(", ");
        }
        if (onlyIfCached()) {
            sb.append("only-if-cached, ");
        }
        if (noTransform()) {
            sb.append("no-transform, ");
        }
        if (immutable()) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return b.ANONYMOUS_REGION_ID;
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        p.f(string, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = string;
        return string;
    }
}
