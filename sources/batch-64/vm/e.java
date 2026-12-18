package vm;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import top.zibin.luban.Checker;

/* JADX INFO: compiled from: Luban.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e implements Handler.Callback {
    public String a;
    public boolean b;
    public boolean c;
    public int d;
    public i e;
    public g f;
    public h g;
    public vm.a h;
    public List<d> i;
    public Handler j;

    /* JADX INFO: compiled from: Luban.java */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ d b;

        public a(Context context, d dVar) {
            this.a = context;
            this.b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e.this.j.sendMessage(e.this.j.obtainMessage(1));
                File fileD = e.this.d(this.a, this.b);
                Message messageObtainMessage = e.this.j.obtainMessage(0);
                messageObtainMessage.arg1 = this.b.getIndex();
                messageObtainMessage.obj = fileD;
                Bundle bundle = new Bundle();
                bundle.putString("source", this.b.getPath());
                messageObtainMessage.setData(bundle);
                e.this.j.sendMessage(messageObtainMessage);
            } catch (Exception unused) {
                Message messageObtainMessage2 = e.this.j.obtainMessage(2);
                messageObtainMessage2.arg1 = this.b.getIndex();
                Bundle bundle2 = new Bundle();
                bundle2.putString("source", this.b.getPath());
                messageObtainMessage2.setData(bundle2);
                e.this.j.sendMessage(messageObtainMessage2);
            }
        }
    }

    /* JADX INFO: compiled from: Luban.java */
    public static class b {
        public Context a;
        public String b;
        public boolean c;
        public i f;
        public g g;
        public h h;
        public vm.a i;
        public boolean d = true;
        public int e = 100;
        public List<d> j = new ArrayList();

        /* JADX INFO: compiled from: Luban.java */
        public class a extends vm.c {
            public final /* synthetic */ File a;
            public final /* synthetic */ int b;

            public a(File file, int i) {
                this.a = file;
                this.b = i;
            }

            public int getIndex() {
                return this.b;
            }

            public String getPath() {
                return this.a.getAbsolutePath();
            }

            public InputStream a() {
                return wm.b.d().f(this.a.getAbsolutePath());
            }
        }

        /* JADX INFO: renamed from: vm.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Luban.java */
        public class C0000b extends vm.c {
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;

            public C0000b(String str, int i) {
                this.a = str;
                this.b = i;
            }

            public int getIndex() {
                return this.b;
            }

            public String getPath() {
                return this.a;
            }

            public InputStream a() {
                return wm.b.d().f(this.a);
            }
        }

        /* JADX INFO: compiled from: Luban.java */
        public class c extends vm.c {
            public final /* synthetic */ Uri a;
            public final /* synthetic */ int b;

            public c(Uri uri, int i) {
                this.a = uri;
                this.b = i;
            }

            public InputStream a() throws IOException {
                return b.this.d ? wm.b.d().e(b.this.a.getContentResolver(), this.a) : b.this.a.getContentResolver().openInputStream(this.a);
            }

            public int getIndex() {
                return this.b;
            }

            public String getPath() {
                return Checker.isContent(this.a.toString()) ? this.a.toString() : this.a.getPath();
            }
        }

        public final e k() {
            return new e(this, null);
        }

        public b l(vm.a aVar) {
            this.i = aVar;
            return this;
        }

        public b m(int i) {
            this.e = i;
            return this;
        }

        public final b o(Uri uri, int i) {
            this.j.add(new c(uri, i));
            return this;
        }

        public final b p(File file, int i) {
            this.j.add(new a(file, i));
            return this;
        }

        public final b q(String str, int i) {
            this.j.add(new C0000b(str, i));
            return this;
        }

        public b s(h hVar) {
            this.h = hVar;
            return this;
        }

        public b t(i iVar) {
            this.f = iVar;
            return this;
        }

        public b(Context context) {
            this.a = context;
        }

        public void n() {
            k().j(this.a);
        }

        public <T> b r(List<T> list) {
            int i = -1;
            for (T t : list) {
                i++;
                if (t instanceof String) {
                    q((String) t, i);
                } else if (t instanceof File) {
                    p((File) t, i);
                } else if (t instanceof Uri) {
                    o((Uri) t, i);
                } else {
                    throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                }
            }
            return this;
        }
    }

    public /* synthetic */ e(b bVar, a aVar) {
        this(bVar);
    }

    public e(b bVar) {
        this.a = bVar.b;
        this.b = bVar.c;
        this.c = bVar.d;
        this.e = bVar.f;
        this.i = bVar.j;
        this.f = bVar.g;
        this.g = bVar.h;
        this.d = bVar.e;
        this.h = bVar.i;
        this.j = new Handler(Looper.getMainLooper(), this);
    }

    public static b k(Context context) {
        return new b(context);
    }

    public final File e(Context context, d dVar) throws IOException {
        Checker checker = Checker.SINGLE;
        File fileH = h(context, checker.extSuffix(dVar));
        String strB = Checker.isContent(dVar.getPath()) ? f.b(context, Uri.parse(dVar.getPath())) : dVar.getPath();
        i iVar = this.e;
        if (iVar != null) {
            fileH = i(context, iVar.a(strB));
        }
        vm.a aVar = this.h;
        if (aVar != null) {
            return (aVar.a(strB) && checker.needCompress(this.d, strB)) ? new vm.b(dVar, fileH, this.b).a() : new File(strB);
        }
        return checker.needCompress(this.d, strB) ? new vm.b(dVar, fileH, this.b).a() : new File(strB);
    }

    public final File f(Context context) {
        return g(context, "luban_disk_cache");
    }

    public final File h(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = f(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            g gVar = this.f;
            if (gVar != null) {
                gVar.a(message.arg1, (File) message.obj);
            }
            h hVar = this.g;
            if (hVar == null) {
                return false;
            }
            hVar.a(message.getData().getString("source"), (File) message.obj);
            return false;
        }
        if (i == 1) {
            g gVar2 = this.f;
            if (gVar2 != null) {
                gVar2.onStart();
            }
            h hVar2 = this.g;
            if (hVar2 == null) {
                return false;
            }
            hVar2.onStart();
            return false;
        }
        if (i != 2) {
            return false;
        }
        g gVar3 = this.f;
        if (gVar3 != null) {
            gVar3.b(message.arg1, (Throwable) message.obj);
        }
        h hVar3 = this.g;
        if (hVar3 == null) {
            return false;
        }
        hVar3.b(message.getData().getString("source"), (Throwable) message.obj);
        return false;
    }

    public final File i(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = f(context).getAbsolutePath();
        }
        return new File(this.a + "/" + str);
    }

    public final void j(Context context) {
        List<d> list = this.i;
        if (list != null && list.size() != 0) {
            Iterator<d> it = this.i.iterator();
            while (it.hasNext()) {
                AsyncTask.SERIAL_EXECUTOR.execute(new a(context, it.next()));
                it.remove();
            }
            return;
        }
        g gVar = this.f;
        if (gVar != null) {
            gVar.b(-1, new NullPointerException("image file cannot be null"));
        }
        h hVar = this.g;
        if (hVar != null) {
            hVar.b("", new NullPointerException("image file cannot be null"));
        }
    }

    public static File g(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, str);
            if (!file.mkdirs() && (!file.exists() || !file.isDirectory())) {
                return null;
            }
            return file;
        }
        if (Log.isLoggable("Luban", 6)) {
            Log.e("Luban", "default disk cache dir is null");
        }
        return null;
    }

    public final File d(Context context, d dVar) throws IOException {
        try {
            return e(context, dVar);
        } finally {
            dVar.close();
        }
    }
}
