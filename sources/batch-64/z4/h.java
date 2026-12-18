package z4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import e5.h0;
import e5.r;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttParserUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static float c(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) throws NumberFormatException {
        String[] strArrV0 = h0.v0(str, "\\.");
        long j = 0;
        for (String str2 : h0.u0(strArrV0[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrV0.length == 2) {
            j2 += Long.parseLong(strArrV0[1]);
        }
        return j2 * 1000;
    }

    @Nullable
    public static Matcher a(r rVar) {
        String strL;
        while (true) {
            String strL2 = rVar.l();
            if (strL2 != null) {
                if (a.matcher(strL2).matches()) {
                    do {
                        strL = rVar.l();
                        if (strL == null) {
                            break;
                        }
                    } while (!strL.isEmpty());
                } else {
                    Matcher matcher = f.b.matcher(strL2);
                    if (matcher.matches()) {
                        return matcher;
                    }
                }
            } else {
                return null;
            }
        }
    }

    public static boolean b(r rVar) {
        String strL = rVar.l();
        if (strL != null && strL.startsWith("WEBVTT")) {
            return true;
        }
        return false;
    }

    public static void e(r rVar) throws ParserException {
        int iC = rVar.c();
        if (b(rVar)) {
            return;
        }
        rVar.L(iC);
        throw new ParserException("Expected WEBVTT. Got " + rVar.l());
    }
}
