package aj;

import com.yk.e.I1I;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: FileUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class v {
    public static void a(String str, String str2, String str3) {
        StringBuilder sbIL1Iii = I1I.IL1Iii(str2);
        sbIL1Iii.append(File.separator);
        sbIL1Iii.append(str3);
        String string = sbIL1Iii.toString();
        try {
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
