package com.luck.picture.lib;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c8.a0;
import c8.p;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;
import l8.l;
import l8.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class PictureSelectorSystemFragment extends PictureCommonFragment {
    public static final String q = PictureSelectorSystemFragment.class.getSimpleName();
    public ActivityResultLauncher<String> m;
    public ActivityResultLauncher<String> n;
    public ActivityResultLauncher<String> o;
    public ActivityResultLauncher<String> p;

    public class a implements ActivityResultCallback<Uri> {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onActivityResult(Uri uri) {
            if (uri == null) {
                PictureSelectorSystemFragment.this.j0();
                return;
            }
            LocalMedia localMediaI = PictureSelectorSystemFragment.this.i(uri.toString());
            localMediaI.n0(l.e() ? localMediaI.u() : localMediaI.w());
            if (PictureSelectorSystemFragment.this.u(localMediaI, false) == 0) {
                PictureSelectorSystemFragment.this.H();
            } else {
                PictureSelectorSystemFragment.this.j0();
            }
        }
    }

    public class b implements i8.c {
        public final /* synthetic */ String[] a;

        public b(String[] strArr) {
            this.a = strArr;
        }

        public void a() {
            PictureSelectorSystemFragment.this.Q(this.a);
        }

        public void onGranted() {
            PictureSelectorSystemFragment.this.e1();
        }
    }

    public class c implements a0 {
        public c() {
        }
    }

    public class d extends ActivityResultContract<String, List<Uri>> {
        public d() {
        }

        @NonNull
        public Intent createIntent(@NonNull Context context, String str) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType(str);
            return intent;
        }

        public List<Uri> parseResult(int i, @Nullable Intent intent) {
            ArrayList arrayList = new ArrayList();
            if (intent == null) {
                return arrayList;
            }
            if (intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                int itemCount = clipData.getItemCount();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    arrayList.add(clipData.getItemAt(i2).getUri());
                }
            } else if (intent.getData() != null) {
                arrayList.add(intent.getData());
            }
            return arrayList;
        }
    }

    public class e implements ActivityResultCallback<List<Uri>> {
        public e() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onActivityResult(List<Uri> list) {
            if (list == null || list.size() == 0) {
                PictureSelectorSystemFragment.this.j0();
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                LocalMedia localMediaI = PictureSelectorSystemFragment.this.i(list.get(i).toString());
                localMediaI.n0(l.e() ? localMediaI.u() : localMediaI.w());
                g8.a.c(localMediaI);
            }
            PictureSelectorSystemFragment.this.H();
        }
    }

    public class f extends ActivityResultContract<String, Uri> {
        public f() {
        }

        @NonNull
        public Intent createIntent(@NonNull Context context, String str) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType(str);
            return intent;
        }

        /* JADX INFO: renamed from: parseResult, reason: from bridge method before code generation */
        public Uri m876parseResult(int i, @Nullable Intent intent) {
            if (intent == null) {
                return null;
            }
            return intent.getData();
        }
    }

    public class g implements ActivityResultCallback<Uri> {
        public g() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onActivityResult(Uri uri) {
            if (uri == null) {
                PictureSelectorSystemFragment.this.j0();
                return;
            }
            LocalMedia localMediaI = PictureSelectorSystemFragment.this.i(uri.toString());
            localMediaI.n0(l.e() ? localMediaI.u() : localMediaI.w());
            if (PictureSelectorSystemFragment.this.u(localMediaI, false) == 0) {
                PictureSelectorSystemFragment.this.H();
            } else {
                PictureSelectorSystemFragment.this.j0();
            }
        }
    }

    public class h extends ActivityResultContract<String, List<Uri>> {
        public h() {
        }

        @NonNull
        public Intent createIntent(@NonNull Context context, String str) {
            Intent intent;
            if (TextUtils.equals("video/*", str)) {
                intent = new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            } else {
                intent = TextUtils.equals("audio/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Audio.Media.EXTERNAL_CONTENT_URI) : new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            }
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            return intent;
        }

        public List<Uri> parseResult(int i, @Nullable Intent intent) {
            ArrayList arrayList = new ArrayList();
            if (intent == null) {
                return arrayList;
            }
            if (intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                int itemCount = clipData.getItemCount();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    arrayList.add(clipData.getItemAt(i2).getUri());
                }
            } else if (intent.getData() != null) {
                arrayList.add(intent.getData());
            }
            return arrayList;
        }
    }

    public class i implements ActivityResultCallback<List<Uri>> {
        public i() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onActivityResult(List<Uri> list) {
            if (list == null || list.size() == 0) {
                PictureSelectorSystemFragment.this.j0();
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                LocalMedia localMediaI = PictureSelectorSystemFragment.this.i(list.get(i).toString());
                localMediaI.n0(l.e() ? localMediaI.u() : localMediaI.w());
                g8.a.c(localMediaI);
            }
            PictureSelectorSystemFragment.this.H();
        }
    }

    public class j extends ActivityResultContract<String, Uri> {
        public j() {
        }

        @NonNull
        public Intent createIntent(@NonNull Context context, String str) {
            if (TextUtils.equals("video/*", str)) {
                return new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            }
            return TextUtils.equals("audio/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Audio.Media.EXTERNAL_CONTENT_URI) : new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        }

        /* JADX INFO: renamed from: parseResult, reason: from bridge method before code generation */
        public Uri m878parseResult(int i, @Nullable Intent intent) {
            if (intent == null) {
                return null;
            }
            return intent.getData();
        }
    }

    public void R(String[] strArr) {
        m0(false, null);
        p pVar = PictureSelectionConfig.Z0;
        if (pVar != null ? pVar.a(this, strArr) : i8.a.f(((PictureCommonFragment) this).e.a, getContext())) {
            e1();
        } else {
            r.c(getContext(), getString(R.string.ps_jurisdiction));
            j0();
        }
        i8.b.a = new String[0];
    }

    public void W(int i2, String[] strArr) {
        if (i2 == -2) {
            PictureSelectionConfig.Z0.b(this, i8.b.a(((PictureCommonFragment) this).e.a), new c());
        }
    }

    public final void e1() {
        m0(false, null);
        PictureSelectionConfig pictureSelectionConfig = ((PictureCommonFragment) this).e;
        if (pictureSelectionConfig.j == 1) {
            if (pictureSelectionConfig.a == x7.e.a()) {
                this.n.launch("image/*,video/*");
                return;
            } else {
                this.p.launch(c1());
                return;
            }
        }
        if (pictureSelectionConfig.a == x7.e.a()) {
            this.m.launch("image/*,video/*");
        } else {
            this.o.launch(c1());
        }
    }

    public static PictureSelectorSystemFragment d1() {
        return new PictureSelectorSystemFragment();
    }

    public int N() {
        return R.layout.ps_empty;
    }

    public final void X0() {
        this.p = registerForActivityResult(new j(), new a());
    }

    public final void Y0() {
        this.o = registerForActivityResult(new h(), new i());
    }

    public final void Z0() {
        this.m = registerForActivityResult(new d(), new e());
    }

    public final void a1() {
        this.n = registerForActivityResult(new f(), new g());
    }

    public final void b1() {
        PictureSelectionConfig pictureSelectionConfig = ((PictureCommonFragment) this).e;
        if (pictureSelectionConfig.j == 1) {
            if (pictureSelectionConfig.a == x7.e.a()) {
                a1();
                return;
            } else {
                X0();
                return;
            }
        }
        if (pictureSelectionConfig.a == x7.e.a()) {
            Z0();
        } else {
            Y0();
        }
    }

    public final String c1() {
        if (((PictureCommonFragment) this).e.a == x7.e.d()) {
            return "video/*";
        }
        return ((PictureCommonFragment) this).e.a == x7.e.b() ? "audio/*" : "image/*";
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == 0) {
            j0();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        ActivityResultLauncher<String> activityResultLauncher = this.m;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
        ActivityResultLauncher<String> activityResultLauncher2 = this.n;
        if (activityResultLauncher2 != null) {
            activityResultLauncher2.unregister();
        }
        ActivityResultLauncher<String> activityResultLauncher3 = this.o;
        if (activityResultLauncher3 != null) {
            activityResultLauncher3.unregister();
        }
        ActivityResultLauncher<String> activityResultLauncher4 = this.p;
        if (activityResultLauncher4 != null) {
            activityResultLauncher4.unregister();
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        b1();
        if (i8.a.f(((PictureCommonFragment) this).e.a, getContext())) {
            e1();
            return;
        }
        String[] strArrA = i8.b.a(((PictureCommonFragment) this).e.a);
        m0(true, strArrA);
        if (PictureSelectionConfig.Z0 != null) {
            W(-2, strArrA);
        } else {
            i8.a.b().requestPermissions(this, strArrA, new b(strArrA));
        }
    }
}
