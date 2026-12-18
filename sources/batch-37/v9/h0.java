package v9;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.mgs.carparking.netbean.UpdateEvent;
import com.mgs.carparking.ui.mine.feedback.FeedbackActivity;
import com.safedk.android.utils.Logger;
import da.l0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.jessyan.retrofiturlmanager.R;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: compiled from: UpdateUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class h0 {
    public Context a;
    public jg.b b;
    public ProgressBar c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public LinearLayout k;
    public Dialog o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f78l = 0L;
    public long m = 0L;
    public String[] n = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f79p = false;

    /* JADX INFO: compiled from: UpdateUtil.java */
    public class a implements fg.r<String> {
        public jg.b a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Context c;

        /* JADX INFO: renamed from: v9.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UpdateUtil.java */
        public class C0043a extends ClickableSpan {
            public final /* synthetic */ String a;

            public C0043a(String str) {
                this.a = str;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(@NonNull View view) {
                da.a.a(a.this.c, this.a);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NonNull TextPaint textPaint) {
                textPaint.setColor(Color.parseColor("#365899"));
                textPaint.setUnderlineText(false);
            }
        }

        /* JADX INFO: compiled from: UpdateUtil.java */
        public class b implements View.OnClickListener {
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent(a.this.c, (Class<?>) FeedbackActivity.class);
                intent.putExtra("flag", 2);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(a.this.c, intent);
            }
        }

        /* JADX INFO: compiled from: UpdateUtil.java */
        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h0.this.o.dismiss();
            }
        }

        /* JADX INFO: compiled from: UpdateUtil.java */
        public class d implements View.OnClickListener {
            public final /* synthetic */ UpdateEvent a;

            public d(UpdateEvent updateEvent) {
                this.a = updateEvent;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!da.e.q()) {
                    h0.this.E(this.a.getResult().getUrl(), this.a.getResult().getForce_upgrade());
                }
            }
        }

        /* JADX INFO: compiled from: UpdateUtil.java */
        public class e implements View.OnClickListener {
            public final /* synthetic */ UpdateEvent a;

            public e(UpdateEvent updateEvent) {
                this.a = updateEvent;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!da.e.q()) {
                    h0.this.E(this.a.getResult().getUrl(), this.a.getResult().getForce_upgrade());
                }
            }
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
        }

        public a(boolean z, Context context) {
            this.b = z;
            this.c = context;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(String str) {
            Log.i("wangyi", "result：" + str);
            String strA = ak.a.a(str);
            if (this.b && ak.o.b(strA)) {
                ak.p.b(ak.r.a().getResources().getString(R.string.str_new_version));
                return;
            }
            try {
                int i = this.c.getPackageManager().getPackageInfo(this.c.getPackageName(), 0).versionCode;
                if (da.k.e(strA, UpdateEvent.class)) {
                    UpdateEvent updateEvent = (UpdateEvent) da.k.b(strA, UpdateEvent.class);
                    Log.i("wangyi", "版本号为：" + i);
                    Log.i("wangyi", "信息为：" + strA.toString() + "---" + updateEvent.getResult());
                    if (updateEvent.getCode() != 10000 || updateEvent.getResult() == null) {
                        if (this.b) {
                            ak.p.b(ak.r.a().getResources().getString(R.string.str_version_isnew));
                            return;
                        } else {
                            nj.a.a().b(new j9.g());
                            nj.a.a().b(new j9.u());
                            return;
                        }
                    }
                    if (updateEvent.getResult().getVersion() <= 30000) {
                        if (this.b) {
                            ak.p.b(ak.r.a().getResources().getString(R.string.str_version_isnew));
                            return;
                        } else {
                            nj.a.a().b(new j9.u());
                            return;
                        }
                    }
                    View viewInflate = LayoutInflater.from(this.c).inflate(R.layout.pop_layout_update, (ViewGroup) null);
                    h0.this.c = (ProgressBar) viewInflate.findViewById(R.id.progress);
                    h0.this.e = (TextView) viewInflate.findViewById(R.id.tv_title);
                    h0.this.f = (TextView) viewInflate.findViewById(R.id.tv_content);
                    h0.this.h = (TextView) viewInflate.findViewById(R.id.upgrade);
                    h0.this.g = (TextView) viewInflate.findViewById(R.id.tv_cancel);
                    h0.this.d = (TextView) viewInflate.findViewById(R.id.tv_progress_num);
                    h0.this.k = (LinearLayout) viewInflate.findViewById(R.id.ll_bottom);
                    h0.this.i = (TextView) viewInflate.findViewById(R.id.tv_update);
                    h0.this.j = (TextView) viewInflate.findViewById(R.id.tv_feedback);
                    h0.this.e.setText(ak.r.a().getResources().getString(R.string.str_update) + "\n" + updateEvent.getResult().getVersion_name());
                    h0.this.f.setMovementMethod(LinkMovementMethod.getInstance());
                    if (updateEvent.getResult().getForce_upgrade() == 1) {
                        h0.this.k.setVisibility(8);
                        h0.this.i.setVisibility(0);
                    } else {
                        h0.this.k.setVisibility(0);
                        h0.this.i.setVisibility(8);
                    }
                    String str2 = "";
                    if (!ak.o.b(updateEvent.getResult().getText())) {
                        for (String str3 : updateEvent.getResult().getText().split("/n")) {
                            str2 = str2 + "\n" + str3;
                        }
                    }
                    if (!ak.o.b(str2)) {
                        Matcher matcher = Pattern.compile("(http://|https://).+./").matcher(str2);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                        if (matcher.find()) {
                            spannableStringBuilder.setSpan(new C0043a(matcher.group()), str2.indexOf("http"), str2.lastIndexOf("/") + 1, 33);
                            h0.this.f.setText(spannableStringBuilder);
                        } else {
                            h0.this.f.setText(spannableStringBuilder);
                        }
                    }
                    h0.this.o = sa.h.b(this.c, viewInflate, true);
                    h0.this.o.setCanceledOnTouchOutside(false);
                    h0.this.o.setCancelable(false);
                    h0.this.o.show();
                    h0.this.j.setOnClickListener(new b());
                    h0.this.g.setOnClickListener(new c());
                    h0.this.i.setOnClickListener(new d(updateEvent));
                    h0.this.h.setOnClickListener(new e(updateEvent));
                }
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            }
        }

        public void onSubscribe(jg.b bVar) {
            this.a = bVar;
        }
    }

    /* JADX INFO: compiled from: UpdateUtil.java */
    public class b implements fg.n<String> {

        /* JADX INFO: compiled from: UpdateUtil.java */
        public class a implements Callback {
            public final /* synthetic */ fg.m a;

            public a(fg.m mVar) {
                this.a = mVar;
            }

            public void onFailure(Call call, IOException iOException) {
                Log.i("wangyi", "fail：" + call.toString());
                this.a.onError(iOException);
            }

            public void onResponse(Call call, Response response) throws IOException {
                Log.i("wangyi", "sucess：" + response.toString());
                if (response.body() != null) {
                    this.a.onNext(response.body().string());
                }
            }
        }

        public b() {
        }

        public void subscribe(fg.m<String> mVar) throws Exception {
            String str;
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            if (ak.o.b(l0.o())) {
                str = z8.b.b() + "api/public/upgrade";
            } else {
                str = l0.o() + "api/public/upgrade";
            }
            MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Request requestBuild = new Request.Builder().addHeader("app_id", "moviees").addHeader("version", "30000").addHeader("sys_platform", "2").addHeader("mob_mfr", Build.MANUFACTURER.toLowerCase()).addHeader("mobmodel", Build.MODEL).addHeader("sysrelease", Build.VERSION.RELEASE).addHeader("device_id", f9.a.a(ak.r.a())).addHeader("channel_code", da.e.f(BaseApplication.getInstance())).addHeader("cur_time", jCurrentTimeMillis + "").addHeader("token", l0.O()).addHeader("sign", da.e.x(da.e.y(jCurrentTimeMillis + "")).toUpperCase()).post(RequestBody.create(mediaType, "")).url(str).build();
            builder.sslSocketFactory(a0.a(), a0.c()).hostnameVerifier(new g(null));
            builder.build().newCall(requestBuild).enqueue(new a(mVar));
        }
    }

    /* JADX INFO: compiled from: UpdateUtil.java */
    public class c implements fg.r<Integer> {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(Integer num) {
            h0.this.c.setProgress(num.intValue());
            h0.this.d.setText(num + "/100");
            if (num.intValue() == 100) {
                if (this.a == 1) {
                    h0.this.i.setVisibility(0);
                } else {
                    h0.this.k.setVisibility(0);
                }
                h0.this.c.setVisibility(8);
                h0.this.d.setVisibility(8);
                h0.this.h.setEnabled(true);
                h0.this.i.setEnabled(true);
            }
        }

        public void onSubscribe(jg.b bVar) {
            h0.this.b = bVar;
        }

        public void onComplete() {
            ak.p.b(ak.r.a().getResources().getString(R.string.str_download_tfail));
            if (this.a == 1) {
                h0.this.i.setVisibility(0);
            } else {
                h0.this.k.setVisibility(0);
            }
            h0.this.c.setVisibility(8);
            h0.this.d.setVisibility(8);
            h0.this.h.setEnabled(true);
            h0.this.i.setEnabled(true);
        }

        public void onError(Throwable th2) {
            ak.p.b(ak.r.a().getResources().getString(R.string.str_download_tfail));
            if (this.a == 1) {
                h0.this.i.setVisibility(0);
            } else {
                h0.this.k.setVisibility(0);
            }
            h0.this.c.setVisibility(8);
            h0.this.d.setVisibility(8);
            h0.this.h.setEnabled(true);
            h0.this.i.setEnabled(true);
        }
    }

    /* JADX INFO: compiled from: UpdateUtil.java */
    public class d implements fg.n<Integer> {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        public void subscribe(fg.m<Integer> mVar) throws Exception {
            h0.this.F(this.a, mVar);
        }
    }

    /* JADX INFO: compiled from: UpdateUtil.java */
    public class e implements Callback {
        public final /* synthetic */ String a;
        public final /* synthetic */ fg.m b;

        public e(String str, fg.m mVar) {
            this.a = str;
            this.b = mVar;
        }

        public void onFailure(Call call, IOException iOException) {
            h0.this.C(this.a, this.b);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0092 */
        /* JADX WARN: Code duplicated, block: B:42:0x009a */
        public void onResponse(Call call, Response response) throws Throwable {
            Throwable th2;
            FileOutputStream fileOutputStream;
            Exception e;
            byte[] bArr = new byte[2048];
            InputStream inputStream = null;
            try {
                try {
                    InputStream inputStreamByteStream = response.body().byteStream();
                    try {
                        File fileD = h0.this.D();
                        fileOutputStream = new FileOutputStream(fileD);
                        try {
                            long jContentLength = response.body().contentLength();
                            h0.this.m = jContentLength;
                            long j = 0;
                            while (true) {
                                int i = inputStreamByteStream.read(bArr);
                                if (i == -1) {
                                    fileOutputStream.flush();
                                    h0 h0Var = h0.this;
                                    h0Var.G(h0Var.a, fileD);
                                    inputStreamByteStream.close();
                                    fileOutputStream.close();
                                    return;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                j += (long) i;
                                this.b.onNext(Integer.valueOf((int) (((j * 1.0f) / jContentLength) * 100.0f)));
                                h0.this.f78l = j;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            inputStream = inputStreamByteStream;
                            try {
                                e.printStackTrace();
                                h0.this.C(this.a, this.b);
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            inputStream = inputStreamByteStream;
                            try {
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            throw th2;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        fileOutputStream = null;
                    } catch (Throwable th5) {
                        th2 = th5;
                        fileOutputStream = null;
                    }
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            } catch (Exception e7) {
                e = e7;
                fileOutputStream = null;
            } catch (Throwable th6) {
                th2 = th6;
                fileOutputStream = null;
            }
        }
    }

    /* JADX INFO: compiled from: UpdateUtil.java */
    public class f implements Callback {
        public final /* synthetic */ String a;
        public final /* synthetic */ fg.m b;

        public f(String str, fg.m mVar) {
            this.a = str;
            this.b = mVar;
        }

        public void onFailure(Call call, IOException iOException) {
            h0.this.C(this.a, this.b);
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00cf */
        /* JADX WARN: Code duplicated, block: B:50:0x00d7 */
        public void onResponse(Call call, Response response) throws Throwable {
            Throwable th2;
            RandomAccessFile randomAccessFile;
            Exception e;
            String absolutePath;
            if (response.body() == null) {
                h0.this.C(this.a, this.b);
                return;
            }
            byte[] bArr = new byte[2048];
            InputStream inputStream = null;
            try {
                try {
                    InputStream inputStreamByteStream = response.body().byteStream();
                    try {
                        if (Environment.getExternalStorageState().equals("mounted")) {
                            absolutePath = BaseApplication.getInstance().getExternalFilesDir("").getAbsolutePath();
                        } else {
                            absolutePath = BaseApplication.getInstance().getFilesDir().getAbsolutePath();
                        }
                        File file = new File(absolutePath, "updateDemo.apk");
                        randomAccessFile = new RandomAccessFile(file, "rwd");
                        try {
                            randomAccessFile.seek(h0.this.f78l);
                            long j = h0.this.m;
                            long j2 = h0.this.f78l;
                            while (true) {
                                int i = inputStreamByteStream.read(bArr);
                                if (i != -1) {
                                    randomAccessFile.write(bArr, 0, i);
                                    j2 += (long) i;
                                    this.b.onNext(Integer.valueOf((int) (((j2 * 1.0f) / j) * 100.0f)));
                                    h0.this.f78l = j2;
                                } else {
                                    h0 h0Var = h0.this;
                                    h0Var.G(h0Var.a, file);
                                    inputStreamByteStream.close();
                                    randomAccessFile.close();
                                    return;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            inputStream = inputStreamByteStream;
                            try {
                                e.printStackTrace();
                                h0.this.C(this.a, this.b);
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                    }
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            inputStream = inputStreamByteStream;
                            try {
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            throw th2;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        randomAccessFile = null;
                    } catch (Throwable th5) {
                        th2 = th5;
                        randomAccessFile = null;
                    }
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            } catch (Exception e7) {
                e = e7;
                randomAccessFile = null;
            } catch (Throwable th6) {
                th2 = th6;
                randomAccessFile = null;
            }
        }
    }

    /* JADX INFO: compiled from: UpdateUtil.java */
    public static class g implements HostnameVerifier {
        public g() {
        }

        public /* synthetic */ g(a aVar) {
            this();
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final void C(String str, fg.m<Integer> mVar) {
        new OkHttpClient().newCall(new Request.Builder().url(str).addHeader("RANGE", "bytes=" + this.f78l + "-" + this.m).build()).enqueue(new f(str, mVar));
    }

    public void F(String str, fg.m<Integer> mVar) {
        new OkHttpClient().newCall(new Request.Builder().url(str).build()).enqueue(new e(str, mVar));
    }

    public void G(Context context, File file) {
        if (context == null) {
            return;
        }
        Uri uriForFile = FileProvider.getUriForFile(context, BaseApplication.getInstance().getPackageName() + ".fileProvider", file);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.addFlags(3);
        intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
        intent.setClipData(ClipData.newRawUri("output", uriForFile));
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    public void H(Context context, Activity activity, boolean z) {
        this.a = context;
        this.f79p = z;
        fg.k.create(new b()).subscribeOn(dh.a.b()).observeOn(ig.a.a()).subscribe(new a(z, context));
    }

    public final File D() {
        String absolutePath;
        if (Environment.getExternalStorageState().equals("mounted")) {
            absolutePath = BaseApplication.getInstance().getExternalFilesDir("").getAbsolutePath();
        } else {
            absolutePath = BaseApplication.getInstance().getFilesDir().getAbsolutePath();
        }
        File file = new File(absolutePath, "updatexiaocao.apk");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void E(String str, int i) {
        if (ak.o.b(str)) {
            ak.p.b(ak.r.a().getResources().getString(R.string.str_download_tfail));
            return;
        }
        this.i.setEnabled(false);
        this.h.setEnabled(false);
        this.k.setVisibility(8);
        this.i.setVisibility(8);
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        fg.k.create(new d(str)).subscribeOn(dh.a.b()).observeOn(ig.a.a()).subscribe(new c(i));
    }
}
