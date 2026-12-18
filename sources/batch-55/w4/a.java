package w4;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import e5.k;
import e5.l;
import e5.r;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import r4.c;
import r4.e;

/* JADX INFO: compiled from: SubripDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends c {
    public static final Pattern q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    public static final Pattern r = Pattern.compile("\\{\\\\.*?\\}");
    public final StringBuilder o;
    public final ArrayList<String> p;

    public a() {
        super("SubripDecoder");
        this.o = new StringBuilder();
        this.p = new ArrayList<>();
    }

    public static float y(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    public static long z(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * 60 * 60 * 1000 : 0L) + (Long.parseLong(matcher.group(i + 2)) * 60 * 1000) + (Long.parseLong(matcher.group(i + 3)) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    public e v(byte[] bArr, int i, boolean z2) {
        ArrayList arrayList = new ArrayList();
        l lVar = new l();
        r rVar = new r(bArr, i);
        while (true) {
            String strL = rVar.l();
            if (strL == null) {
                break;
            }
            if (strL.length() != 0) {
                try {
                    Integer.parseInt(strL);
                    String strL2 = rVar.l();
                    if (strL2 == null) {
                        k.h("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = q.matcher(strL2);
                    if (matcher.matches()) {
                        lVar.a(z(matcher, 1));
                        lVar.a(z(matcher, 6));
                        this.o.setLength(0);
                        this.p.clear();
                        for (String strL3 = rVar.l(); !TextUtils.isEmpty(strL3); strL3 = rVar.l()) {
                            if (this.o.length() > 0) {
                                this.o.append("<br>");
                            }
                            this.o.append(A(strL3, this.p));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.o.toString());
                        String str = null;
                        for (int i2 = 0; i2 < this.p.size(); i2++) {
                            String str2 = this.p.get(i2);
                            if (str2.matches("\\{\\\\an[1-9]\\}")) {
                                str = str2;
                                break;
                            }
                        }
                        arrayList.add(x(spannedFromHtml, str));
                        arrayList.add(r4.b.o);
                    } else {
                        k.h("SubripDecoder", "Skipping invalid timing: " + strL2);
                    }
                } catch (NumberFormatException unused) {
                    k.h("SubripDecoder", "Skipping invalid index: " + strL);
                }
            }
        }
        r4.b[] bVarArr = new r4.b[arrayList.size()];
        arrayList.toArray(bVarArr);
        return new b(bVarArr, lVar.d());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0078 */
    /* JADX WARN: Code duplicated, block: B:77:0x00e0 */
    public final r4.b x(Spanned spanned, @Nullable String str) {
        byte b;
        int i;
        byte b2;
        int i2;
        if (str == null) {
            return new r4.b(spanned);
        }
        switch (str) {
            case "{\an1}":
                b = 0;
                break;
            case "{\an2}":
                b = 6;
                break;
            case "{\an3}":
                b = 3;
                break;
            case "{\an4}":
                b = 1;
                break;
            case "{\an5}":
                b = 7;
                break;
            case "{\an6}":
                b = 4;
                break;
            case "{\an7}":
                b = 2;
                break;
            case "{\an8}":
                b = 8;
                break;
            case "{\an9}":
                b = 5;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1 || b == 2) {
            i = 0;
        } else {
            i = (b == 3 || b == 4 || b == 5) ? 2 : 1;
        }
        switch (str) {
            case "{\an1}":
                b2 = 0;
                break;
            case "{\an2}":
                b2 = 1;
                break;
            case "{\an3}":
                b2 = 2;
                break;
            case "{\an4}":
                b2 = 6;
                break;
            case "{\an5}":
                b2 = 7;
                break;
            case "{\an6}":
                b2 = 8;
                break;
            case "{\an7}":
                b2 = 3;
                break;
            case "{\an8}":
                b2 = 4;
                break;
            case "{\an9}":
                b2 = 5;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0 || b2 == 1 || b2 == 2) {
            i2 = 2;
        } else {
            i2 = (b2 == 3 || b2 == 4 || b2 == 5) ? 0 : 1;
        }
        return new r4.b(spanned, null, y(i2), 0, i2, y(i), i, -3.4028235E38f);
    }

    public final String A(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = r.matcher(strTrim);
        int i = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i += length;
        }
        return sb.toString();
    }
}
