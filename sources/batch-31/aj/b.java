package aj;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: GoogleADIDHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f20d;
    public InterfaceC0001b a;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f21c = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: GoogleADIDHelper.java */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            InterfaceC0001b interfaceC0001b = b.this.a;
            if (interfaceC0001b == null) {
                return false;
            }
            interfaceC0001b.a(String.valueOf(message.obj));
            return false;
        }
    }

    /* JADX INFO: renamed from: aj.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GoogleADIDHelper.java */
    public interface InterfaceC0001b {
        void a(String str);
    }

    public final void c(Context context, m mVar) {
        try {
            this.b = false;
            this.a = mVar;
            Handler handler = new Handler(Looper.getMainLooper());
            q qVar = new q(this, handler, mVar);
            handler.postDelayed(qVar, 1000L);
            new Thread(new r(this, context, mVar, handler, qVar)).start();
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            if (this.b) {
                return;
            }
            this.b = true;
            TextUtils.isEmpty("");
            Message messageObtainMessage = this.f21c.obtainMessage();
            messageObtainMessage.obj = "";
            messageObtainMessage.sendToTarget();
        }
    }

    public static b a() {
        if (f20d == null) {
            f20d = new b();
        }
        return f20d;
    }

    public static void b(b bVar, boolean z, String str, InterfaceC0001b interfaceC0001b) {
        if (interfaceC0001b == null) {
            bVar.getClass();
            return;
        }
        if (bVar.b) {
            return;
        }
        bVar.b = true;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str2 = str.equals("00000000-0000-0000-0000-000000000000") ? "" : str;
        Message messageObtainMessage = bVar.f21c.obtainMessage();
        messageObtainMessage.obj = str2;
        messageObtainMessage.sendToTarget();
    }
}
