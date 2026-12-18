package vc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.zxing.DecodeHintType;
import com.google.zxing.ReaderException;
import com.yzq.zxinglibrary.android.CaptureActivity;
import java.util.Map;
import w5.i;

/* JADX INFO: compiled from: DecodeHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c extends Handler {
    public static final String d = c.class.getSimpleName();
    public final CaptureActivity a;
    public final w5.e b;
    public boolean c = true;

    public final void a(byte[] bArr, int i, int i2) {
        i iVarC;
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                bArr2[(((i4 * i2) + i2) - i3) - 1] = bArr[(i3 * i) + i4];
            }
        }
        w5.g gVarA = this.a.getCameraManager().a(bArr2, i2, i);
        if (gVarA != null) {
            try {
                iVarC = this.b.c(new w5.b(new a6.i(gVarA)));
                this.b.reset();
            } catch (ReaderException unused) {
                this.b.reset();
                iVarC = null;
            } catch (Throwable th) {
                this.b.reset();
                throw th;
            }
        } else {
            iVarC = null;
        }
        Handler handler = this.a.getHandler();
        if (iVarC != null) {
            if (handler != null) {
                Message.obtain(handler, 3, iVarC).sendToTarget();
            }
        } else if (handler != null) {
            Message.obtain(handler, 2).sendToTarget();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.c) {
            int i = message.what;
            if (i == 1) {
                a((byte[]) message.obj, message.arg1, message.arg2);
            } else {
                if (i != 5) {
                    return;
                }
                this.c = false;
                Looper.myLooper().quit();
            }
        }
    }

    public c(CaptureActivity captureActivity, Map<DecodeHintType, Object> map) {
        w5.e eVar = new w5.e();
        this.b = eVar;
        eVar.d(map);
        this.a = captureActivity;
    }
}
