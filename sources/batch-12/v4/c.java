package v4;

import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import e5.h0;
import e5.k;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: SsaStyle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c {
    public final String a;
    public final int b;

    /* JADX INFO: compiled from: SsaStyle.java */
    public static final class b {
        public static final Pattern c = Pattern.compile("\\{([^}]*)\\}");
        public static final Pattern d = Pattern.compile(h0.y("\\\\pos\\((%1$s),(%1$s)\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
        public static final Pattern e = Pattern.compile(h0.y("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
        public static final Pattern f = Pattern.compile("\\\\an(\\d+)");
        public final int a;

        @Nullable
        public final PointF b;

        public static int a(String str) {
            Matcher matcher = f.matcher(str);
            if (matcher.find()) {
                return c.d(matcher.group(1));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = c.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                try {
                    PointF pointFC = c(strGroup);
                    if (pointFC != null) {
                        pointF = pointFC;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(strGroup);
                    if (iA != -1) {
                        i = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i, pointF);
        }

        @Nullable
        public static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = d.matcher(str);
            Matcher matcher2 = e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    k.f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) e5.a.e(strGroup)).trim()), Float.parseFloat(((String) e5.a.e(strGroup2)).trim()));
        }

        public static String d(String str) {
            return c.matcher(str).replaceAll(HttpUrl.FRAGMENT_ENCODE_SET);
        }

        public b(int i, @Nullable PointF pointF) {
            this.a = i;
            this.b = pointF;
        }
    }

    public static boolean c(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: compiled from: SsaStyle.java */
    public static final class a {
        public final int a;
        public final int b;
        public final int c;

        @Nullable
        public static a a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                String strB0 = h0.B0(strArrSplit[i3].trim());
                strB0.hashCode();
                if (strB0.equals("name")) {
                    i = i3;
                } else if (strB0.equals("alignment")) {
                    i2 = i3;
                }
            }
            if (i != -1) {
                return new a(i, i2, strArrSplit.length);
            }
            return null;
        }

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    @Nullable
    public static c b(String str, a aVar) {
        e5.a.a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i = aVar.c;
        if (length != i) {
            k.h("SsaStyle", h0.y("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", new Object[]{Integer.valueOf(i), Integer.valueOf(strArrSplit.length), str}));
            return null;
        }
        try {
            return new c(strArrSplit[aVar.a].trim(), d(strArrSplit[aVar.b]));
        } catch (RuntimeException e) {
            k.i("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e);
            return null;
        }
    }

    public c(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static int d(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (c(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        k.h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }
}
