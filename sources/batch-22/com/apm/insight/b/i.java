package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LooperPrinterUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class i {
    private static int a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f19b;
    private static boolean c;
    private static Printer d;

    /* JADX INFO: compiled from: LooperPrinterUtils.java */
    public interface a {
    }

    public static void a() {
        if (c) {
            return;
        }
        c = true;
        f19b = new b();
        Printer printerD = d();
        d = printerD;
        if (printerD != null) {
            f19b.a.add(printerD);
        }
        if (com.apm.insight.e.s()) {
            Looper.getMainLooper().setMessageLogging(f19b);
        }
    }

    public static /* synthetic */ a b() {
        return null;
    }

    /* JADX INFO: compiled from: LooperPrinterUtils.java */
    public static class b implements Printer {
        public List<Printer> a = new ArrayList();
        private List<Printer> d = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Printer> f20b = new ArrayList();
        private boolean e = false;
        public boolean c = false;

        @Override // android.util.Printer
        public final void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            i.b();
            if (str.charAt(0) == '>' && this.c) {
                for (Printer printer : this.f20b) {
                    if (!this.a.contains(printer)) {
                        this.a.add(printer);
                    }
                }
                this.f20b.clear();
                this.c = false;
            }
            if (this.a.size() > i.a) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer2 : this.a) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            str.charAt(0);
            i.b();
        }
    }

    private static Printer d() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Printer printer) {
        if (printer == null || f19b.f20b.contains(printer)) {
            return;
        }
        f19b.f20b.add(printer);
        f19b.c = true;
    }
}
