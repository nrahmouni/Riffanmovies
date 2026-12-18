package w7;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: PictureContextWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f extends ContextWrapper {
    public static ContextWrapper a(Context context, int i, int i2) {
        if (i != -2) {
            d8.b.d(context, i, i2);
        }
        return new f(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        return "audio".equals(str) ? getApplicationContext().getSystemService(str) : super.getSystemService(str);
    }

    public f(Context context) {
        super(context);
    }
}
