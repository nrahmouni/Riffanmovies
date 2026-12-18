package sm;

import android.os.Build;

/* JADX INFO: compiled from: SystemLibraryLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d implements b.InterfaceC0019b {
    @Override // sm.b.InterfaceC0019b
    public String[] b() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !e.a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // sm.b.InterfaceC0019b
    public String e(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // sm.b.InterfaceC0019b
    public String a(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // sm.b.InterfaceC0019b
    public void c(String str) {
        System.load(str);
    }

    @Override // sm.b.InterfaceC0019b
    public void d(String str) {
        System.loadLibrary(str);
    }
}
