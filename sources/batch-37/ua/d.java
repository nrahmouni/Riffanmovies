package ua;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import c8.b0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.BottomNavBarStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.style.TitleBarStyle;
import da.l;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import l8.k;
import l8.q;
import me.jessyan.retrofiturlmanager.R;
import vm.e;
import vm.h;
import vm.i;
import w7.j;

/* JADX INFO: compiled from: PhotoUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d {
    public static d a;
    public static k8.a b;

    /* JADX INFO: compiled from: PhotoUtil.java */
    public class a implements b0<LocalMedia> {
        public final /* synthetic */ ua.b a;

        public void onCancel() {
        }

        public a(ua.b bVar) {
            this.a = bVar;
        }

        public void a(ArrayList<LocalMedia> arrayList) {
            ua.b bVar = this.a;
            if (bVar != null) {
                bVar.a(arrayList, 0);
            }
        }
    }

    /* JADX INFO: compiled from: PhotoUtil.java */
    public class b implements b0<LocalMedia> {
        public final /* synthetic */ ua.b a;

        public void onCancel() {
        }

        public b(ua.b bVar) {
            this.a = bVar;
        }

        public void a(ArrayList<LocalMedia> arrayList) {
            ua.b bVar = this.a;
            if (bVar != null) {
                bVar.a(arrayList, 0);
            }
        }
    }

    /* JADX INFO: renamed from: ua.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PhotoUtil.java */
    public class C0041d implements z7.d {

        /* JADX INFO: renamed from: ua.d$d$a */
        /* JADX INFO: compiled from: PhotoUtil.java */
        public class a implements nc.c {

            /* JADX INFO: renamed from: ua.d$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PhotoUtil.java */
            public class C0042a extends CustomTarget<Bitmap> {
                public final /* synthetic */ nc.c.a a;

                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                public C0042a(nc.c.a aVar) {
                    this.a = aVar;
                }

                public void onLoadCleared(@Nullable Drawable drawable) {
                    nc.c.a aVar = this.a;
                    if (aVar != null) {
                        aVar.a(null);
                    }
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    nc.c.a aVar = this.a;
                    if (aVar != null) {
                        aVar.a(bitmap);
                    }
                }
            }

            public a() {
            }

            public void a(Context context, String str, ImageView imageView) {
                if (!l.a(context)) {
                    return;
                }
                ((RequestBuilder) Glide.with(context).load(str).override(180, 180)).into(imageView);
            }

            public void b(Context context, Uri uri, int i, int i2, nc.c.a<Bitmap> aVar) {
                ((RequestBuilder) Glide.with(context).asBitmap().load(uri).override(i, i2)).into(new C0042a(aVar));
            }
        }

        public C0041d() {
        }

        public /* synthetic */ C0041d(d dVar, a aVar) {
            this();
        }

        public void a(Fragment fragment, Uri uri, Uri uri2, ArrayList<String> arrayList, int i) {
            com.yalantis.ucrop.a.a aVarB = d.this.b(fragment.getContext());
            com.yalantis.ucrop.a aVarI = com.yalantis.ucrop.a.i(uri, uri2, arrayList);
            aVarI.l(aVarB);
            aVarI.j(new a());
            aVarI.k(fragment.requireActivity(), fragment, i);
        }
    }

    /* JADX INFO: compiled from: PhotoUtil.java */
    public static class c implements z7.b {

        /* JADX INFO: compiled from: PhotoUtil.java */
        public class a implements h {
            public final /* synthetic */ c8.l a;

            public void onStart() {
            }

            public a(c8.l lVar) {
                this.a = lVar;
            }

            public void a(String str, File file) {
                c8.l lVar = this.a;
                if (lVar != null) {
                    lVar.a(str, file.getAbsolutePath());
                }
            }

            public void b(String str, Throwable th2) {
                c8.l lVar = this.a;
                if (lVar != null) {
                    lVar.a(str, null);
                }
            }
        }

        /* JADX INFO: compiled from: PhotoUtil.java */
        public class b implements vm.a {
            public b() {
            }

            public boolean a(String str) {
                if (x7.d.n(str) && !x7.d.g(str)) {
                    return true;
                }
                return !x7.d.m(str);
            }
        }

        /* JADX INFO: renamed from: ua.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PhotoUtil.java */
        public class C0040c implements i {
            public C0040c() {
            }

            public String a(String str) {
                int iLastIndexOf = str.lastIndexOf(".");
                return l8.d.c("CMP_") + (iLastIndexOf != -1 ? str.substring(iLastIndexOf) : ".jpg");
            }
        }

        public c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        public void a(Context context, ArrayList<Uri> arrayList, c8.l lVar) {
            e.k(context).r(arrayList).m(100).t(new C0040c()).l(new b()).s(new a(lVar)).n();
        }
    }

    public static d c() {
        if (a == null) {
            a = new d();
        }
        return a;
    }

    @Nullable
    public static String d(LocalMedia localMedia) {
        if (localMedia == null) {
            return "";
        }
        Log.i("cyp", "文件名: " + localMedia.n());
        String strU = localMedia.u();
        Log.i("cyp", "初始路径:" + localMedia.u());
        Log.i("cyp", "绝对路径:" + localMedia.w());
        Log.i("cyp", "是否压缩:" + localMedia.D());
        if (localMedia.D()) {
            strU = localMedia.g();
            Log.i("cyp", "压缩:" + localMedia.g());
        }
        Log.i("cyp", "是否裁剪:" + localMedia.E());
        if (localMedia.E()) {
            strU = localMedia.k();
            Log.i("cyp", "裁剪路径:" + localMedia.k());
        }
        Log.i("cyp", "是否开启原图:" + localMedia.I());
        Log.i("cyp", "原图路径:" + localMedia.s());
        Log.i("cyp", "沙盒路径:" + localMedia.x());
        Log.i("cyp", "水印路径:" + localMedia.A());
        Log.i("cyp", "视频缩略图:" + localMedia.z());
        Log.i("cyp", "原始宽高: " + localMedia.B() + "x" + localMedia.o());
        Log.i("cyp", "裁剪宽高: " + localMedia.i() + "x" + localMedia.h());
        StringBuilder sb = new StringBuilder();
        sb.append("文件大小: ");
        sb.append(k.e(localMedia.y()));
        Log.i("cyp", sb.toString());
        Log.i("cyp", "文件时长: " + localMedia.m());
        return strU;
    }

    public static k8.a f(Context context) {
        if (b == null) {
            b = new k8.a();
            TitleBarStyle titleBarStyle = new TitleBarStyle();
            titleBarStyle.v(ContextCompat.getColor(context, R.color.ps_color_white));
            titleBarStyle.x(R.drawable.ic_orange_arrow_down);
            titleBarStyle.y(R.drawable.ps_ic_black_back);
            titleBarStyle.z(ContextCompat.getColor(context, R.color.ps_color_black));
            titleBarStyle.w(ContextCompat.getColor(context, R.color.ps_color_53575e));
            titleBarStyle.t(true);
            BottomNavBarStyle bottomNavBarStyle = new BottomNavBarStyle();
            bottomNavBarStyle.u(Color.parseColor("#EEEEEE"));
            bottomNavBarStyle.x(ContextCompat.getColor(context, R.color.ps_color_53575e));
            bottomNavBarStyle.w(ContextCompat.getColor(context, R.color.ps_color_9b));
            bottomNavBarStyle.x(ContextCompat.getColor(context, R.color.ps_color_fa632d));
            bottomNavBarStyle.y(false);
            bottomNavBarStyle.t(ContextCompat.getColor(context, R.color.ps_color_53575e));
            bottomNavBarStyle.v(ContextCompat.getColor(context, R.color.ps_color_53575e));
            SelectMainStyle selectMainStyle = new SelectMainStyle();
            selectMainStyle.e0(ContextCompat.getColor(context, R.color.ps_color_white));
            selectMainStyle.X(true);
            selectMainStyle.b0(ContextCompat.getColor(context, R.color.ps_color_9b));
            selectMainStyle.d0(ContextCompat.getColor(context, R.color.ps_color_fa632d));
            selectMainStyle.Z(R.drawable.ps_demo_white_preview_selector);
            selectMainStyle.a0(R.drawable.ps_checkbox_selector);
            selectMainStyle.c0(context.getString(R.string.ps_done_front_num));
            selectMainStyle.Y(ContextCompat.getColor(context, R.color.ps_color_white));
            b.h(titleBarStyle);
            b.f(bottomNavBarStyle);
            b.g(selectMainStyle);
        }
        return b;
    }

    public final com.yalantis.ucrop.a.a b(Context context) {
        com.yalantis.ucrop.a.a aVar = new com.yalantis.ucrop.a.a();
        aVar.i(false);
        aVar.h(true);
        aVar.k(true);
        aVar.l(true);
        aVar.f(false);
        aVar.p(1.0f, 1.0f);
        aVar.g(e(context));
        aVar.b(false);
        aVar.d(true);
        aVar.e(true);
        aVar.j(100.0f);
        k8.a aVar2 = b;
        if (aVar2 == null || aVar2.c().P() == 0) {
            aVar.m(ContextCompat.getColor(context, R.color.ps_color_grey));
            aVar.n(ContextCompat.getColor(context, R.color.ps_color_grey));
            aVar.o(ContextCompat.getColor(context, R.color.ps_color_white));
        } else {
            SelectMainStyle selectMainStyleC = b.c();
            boolean zS = selectMainStyleC.S();
            int iP = selectMainStyleC.P();
            aVar.c(zS);
            if (q.c(iP)) {
                aVar.m(iP);
                aVar.n(iP);
            } else {
                aVar.m(ContextCompat.getColor(context, R.color.ps_color_grey));
                aVar.n(ContextCompat.getColor(context, R.color.ps_color_grey));
            }
            TitleBarStyle titleBarStyleD = b.d();
            if (q.c(titleBarStyleD.o())) {
                aVar.o(titleBarStyleD.o());
            } else {
                aVar.o(ContextCompat.getColor(context, R.color.ps_color_white));
            }
        }
        return aVar;
    }

    public final String e(Context context) {
        File file = new File(context.getExternalFilesDir("").getAbsolutePath(), "Sandbox");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + File.separator;
    }

    @Nullable
    public static String g(int i, List<LocalMedia> list) {
        if (t8.b.a(list)) {
            return "";
        }
        return d(list.get(i));
    }

    public void h(Context context, ua.b bVar) {
        a aVar = null;
        j.a(context).c(x7.e.c()).e(1).g(1).d(ua.a.g()).h(f(context)).b(new c(aVar)).c(new C0041d(this, aVar)).a(new a(bVar));
    }

    public void i(Context context, ua.b bVar) {
        a aVar = null;
        j.a(context).b(x7.e.c()).b(new c(aVar)).c(new C0041d(this, aVar)).a(new b(bVar));
    }
}
