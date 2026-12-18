package gh;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.OutputStream;
import java.text.MessageFormat;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: ServletOutputStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class n extends OutputStream {
    public static ResourceBundle a = ResourceBundle.getBundle("javax.servlet.LocalStrings");

    public void b(String str) throws IOException {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ((65280 & cCharAt) != 0) {
                throw new CharConversionException(MessageFormat.format(a.getString("err.not_iso8859_1"), Character.valueOf(cCharAt)));
            }
            write(cCharAt);
        }
    }
}
