package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import kotlin.text.Regex;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ol {
    private final String a;
    private final int b;

    public ol(String str, int i) {
        this.a = str;
        this.b = i;
    }

    private final String a(StackTraceElement[] stackTraceElementArr, int i) {
        List listH;
        List listH2;
        if (stackTraceElementArr.length <= i) {
            return VersionInfo.MAVEN_GROUP;
        }
        String className = stackTraceElementArr[i].getClassName();
        wh.p.f(className, "stackTrace[depth]\n              .className");
        List listSplit = new Regex("\\.").split(className, 0);
        if (!listSplit.isEmpty()) {
            ListIterator listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listH = jh.s.h();
                    break;
                }
                if (!(((String) listIterator.previous()).length() == 0)) {
                    listH = jh.b0.w0(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listH = jh.s.h();
            break;
        }
        String[] strArr = (String[]) listH.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        if (!fi.b0.U(str, "$", false, 2, null)) {
            return str;
        }
        List listSplit2 = new Regex("\\$").split(str, 0);
        if (listSplit2.isEmpty()) {
            listH2 = jh.s.h();
        } else {
            ListIterator listIterator2 = listSplit2.listIterator(listSplit2.size());
            while (listIterator2.hasPrevious()) {
                if (!(((String) listIterator2.previous()).length() == 0)) {
                    listH2 = jh.b0.w0(listSplit2, listIterator2.nextIndex() + 1);
                }
            }
            listH2 = jh.s.h();
        }
        return ((String[]) listH2.toArray(new String[0]))[0];
    }

    private final String b() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        wh.p.f(stackTrace, "stackTrace");
        String strA = a(stackTrace, 6);
        String strB = b(stackTrace, 6);
        wh.v vVar = wh.v.a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{strA, strB}, 2));
        wh.p.f(str, "format(format, *args)");
        return str;
    }

    private final String b(StackTraceElement[] stackTraceElementArr, int i) {
        List listH;
        int i2;
        List listH2;
        List listH3;
        if (stackTraceElementArr.length <= i) {
            return VersionInfo.MAVEN_GROUP;
        }
        String className = stackTraceElementArr[i].getClassName();
        wh.p.f(className, "stackTrace[depth]\n              .className");
        List listSplit = new Regex("\\.").split(className, 0);
        if (!listSplit.isEmpty()) {
            ListIterator listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listH = jh.s.h();
                    break;
                }
                if (!(((String) listIterator.previous()).length() == 0)) {
                    listH = jh.b0.w0(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listH = jh.s.h();
            break;
        }
        String[] strArr = (String[]) listH.toArray(new String[0]);
        String str = strArr[strArr.length - 1];
        if (fi.b0.U(str, "$", false, 2, null)) {
            List listSplit2 = new Regex("\\$").split(str, 0);
            if (listSplit2.isEmpty()) {
                listH3 = jh.s.h();
            } else {
                ListIterator listIterator2 = listSplit2.listIterator(listSplit2.size());
                while (listIterator2.hasPrevious()) {
                    if (!(((String) listIterator2.previous()).length() == 0)) {
                        listH3 = jh.b0.w0(listSplit2, listIterator2.nextIndex() + 1);
                    }
                }
                listH3 = jh.s.h();
            }
            return ((String[]) listH3.toArray(new String[0]))[1] + '.' + stackTraceElementArr[i].getMethodName();
        }
        String methodName = stackTraceElementArr[i].getMethodName();
        wh.p.f(methodName, "stackTrace[depth].methodName");
        if (!fi.b0.U(methodName, "$", false, 2, null) || stackTraceElementArr.length <= (i2 = i + 1)) {
            String methodName2 = stackTraceElementArr[i].getMethodName();
            wh.p.f(methodName2, "stackTrace[depth].methodName");
            return methodName2;
        }
        String className2 = stackTraceElementArr[i2].getClassName();
        wh.p.f(className2, "stackTrace[depth + 1]\n                .className");
        List listSplit3 = new Regex("\\$").split(className2, 0);
        if (!listSplit3.isEmpty()) {
            ListIterator listIterator3 = listSplit3.listIterator(listSplit3.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    listH2 = jh.s.h();
                    break;
                }
                if (!(((String) listIterator3.previous()).length() == 0)) {
                    listH2 = jh.b0.w0(listSplit3, listIterator3.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listH2 = jh.s.h();
            break;
        }
        String[] strArr2 = (String[]) listH2.toArray(new String[0]);
        if (strArr2.length <= 1) {
            String methodName3 = stackTraceElementArr[i2].getMethodName();
            wh.p.f(methodName3, "{\n              stackTra….methodName\n            }");
            return methodName3;
        }
        return strArr2[1] + '.' + stackTraceElementArr[i2].getMethodName();
    }

    public final int a() {
        return this.b;
    }

    public final String c() {
        String str = this.a;
        if (str == null || str.length() == 0) {
            return b();
        }
        return b() + " - " + this.a;
    }
}
