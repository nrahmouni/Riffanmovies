package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfoz {
    public static boolean zza(int i) {
        int i2 = i - 1;
        return i2 == 2 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7;
    }

    public static final int zzb(Context context, zzfnz zzfnzVar) {
        int i;
        String str;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new zzgaw(Pattern.compile(".*\\.so$", 2)));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                zzfnzVar.zzb(5017, "No .so");
                i = 1000;
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                zzd(bArr, null, context, zzfnzVar);
                                fileInputStream.close();
                                i = 1;
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s = ByteBuffer.wrap(bArr2).getShort();
                                if (s == 3) {
                                    i = 5;
                                } else if (s == 40) {
                                    i = 3;
                                } else if (s == 62) {
                                    i = 7;
                                } else if (s == 183) {
                                    i = 6;
                                } else if (s != 243) {
                                    zzd(bArr, null, context, zzfnzVar);
                                    i = 1;
                                } else {
                                    i = 8;
                                }
                                fileInputStream.close();
                            }
                        } else {
                            fileInputStream.close();
                            i = 1;
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    zzd(null, e.toString(), context, zzfnzVar);
                }
            }
        } else {
            zzfnzVar.zzb(5017, "No lib/");
            i = 1000;
        }
        if (i == 1000) {
            String strZzc = zzc(context, zzfnzVar);
            if (TextUtils.isEmpty(strZzc)) {
                zzd(null, "Empty dev arch", context, zzfnzVar);
                i = 1;
            } else if (strZzc.equalsIgnoreCase("i686") || strZzc.equalsIgnoreCase("x86")) {
                i = 5;
            } else if (strZzc.equalsIgnoreCase("x86_64")) {
                i = 7;
            } else if (strZzc.equalsIgnoreCase("arm64-v8a")) {
                i = 6;
            } else if (strZzc.equalsIgnoreCase("armeabi-v7a") || strZzc.equalsIgnoreCase("armv71")) {
                i = 3;
            } else if (strZzc.equalsIgnoreCase("riscv64")) {
                i = 8;
            } else {
                zzd(null, strZzc, context, zzfnzVar);
                i = 1;
            }
        }
        if (i == 1) {
            str = "UNSUPPORTED";
        } else if (i == 3) {
            str = "ARM7";
        } else if (i == 5) {
            str = "X86";
        } else if (i == 6) {
            str = "ARM64";
        } else if (i != 7) {
            str = i != 8 ? "null" : "RISCV64";
        } else {
            str = "X86_64";
        }
        zzfnzVar.zzb(5018, str);
        return i;
    }

    private static final String zzc(Context context, zzfnz zzfnzVar) {
        HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
        String strZza = zzfvu.zzu.zza();
        if (!TextUtils.isEmpty(strZza) && hashSet.contains(strZza)) {
            return strZza;
        }
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null && strArr.length > 0) {
                return strArr[0];
            }
        } catch (IllegalAccessException e) {
            zzfnzVar.zzc(2024, 0L, e);
        } catch (NoSuchFieldException e2) {
            zzfnzVar.zzc(2024, 0L, e2);
        }
        String str = Build.CPU_ABI;
        return str != null ? str : Build.CPU_ABI2;
    }

    private static final void zzd(byte[] bArr, String str, Context context, zzfnz zzfnzVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("os.arch:");
        sb.append(zzfvu.zzu.zza());
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            sb.append("dbg:");
            sb.append(str);
            sb.append(";");
        }
        zzfnzVar.zzb(4007, sb.toString());
    }
}
