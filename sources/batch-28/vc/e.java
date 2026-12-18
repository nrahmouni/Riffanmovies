package vc;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.zxing.DecodeHintType;
import java.util.Hashtable;
import java.util.Vector;
import w5.i;

/* JADX INFO: compiled from: DecodeImgThread.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class e extends Thread {
    public String a;
    public d b;

    public static int a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        while (true) {
            i4 >>= 1;
            if (i4 < i || (i3 = i3 >> 1) < i2) {
                break;
            }
            i5 <<= 1;
        }
        return i5;
    }

    public static Bitmap c(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = a(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public e(String str, d dVar) {
        this.a = str;
        this.b = dVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        if (!TextUtils.isEmpty(this.a) && this.b != null) {
            Bitmap bitmapC = c(this.a, 400, 400);
            w5.e eVar = new w5.e();
            Hashtable hashtable = new Hashtable(2);
            Vector vector = new Vector();
            vector.addAll(b.d);
            vector.addAll(b.e);
            vector.addAll(b.f);
            hashtable.put(DecodeHintType.POSSIBLE_FORMATS, vector);
            eVar.d(hashtable);
            i iVarC = null;
            try {
                iVarC = eVar.c(new w5.b(new a6.i(new a(bitmapC))));
                Log.i("解析结果", iVarC.f());
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (iVarC != null) {
                this.b.a(iVarC);
            } else {
                this.b.b();
            }
        }
    }
}
