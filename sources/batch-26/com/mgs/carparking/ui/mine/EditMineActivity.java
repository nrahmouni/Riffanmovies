package com.mgs.carparking.ui.mine;

import ak.r;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.esmoviecine.movie_es.R;
import com.luck.picture.lib.entity.LocalMedia;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityEditMineBinding;
import com.mgs.carparking.model.EDITMINEVIEWMODEL;
import com.tbruyelle.rxpermissions2.RxPermissions;
import da.s;
import j9.p;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Base64;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseApplication;
import v9.k;
import v9.l;
import v9.m;
import v9.n;
import v9.o;
import x7.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class EditMineActivity extends BaseActivity<ActivityEditMineBinding, EDITMINEVIEWMODEL> {
    public sa.a f;
    public sa.b g;

    public class a implements sa.a.d {
        public a() {
        }

        public void a(int i) {
            EditMineActivity.this.camera(i);
        }
    }

    public class b implements sa.b.f {
        public void a(int i) {
            if (i == 1) {
                ((EDITMINEVIEWMODEL) ((BaseActivity) EditMineActivity.this).b).r.set(r.a().getResources().getString(R.string.str_man));
            } else if (i == 2) {
                ((EDITMINEVIEWMODEL) ((BaseActivity) EditMineActivity.this).b).r.set(r.a().getResources().getString(R.string.str_women));
            } else if (i == 3) {
                ((EDITMINEVIEWMODEL) ((BaseActivity) EditMineActivity.this).b).r.set(r.a().getResources().getString(R.string.str_secrecy));
            }
        }

        public b() {
        }
    }

    public class c implements ua.b {
        public c() {
        }

        public void a(List<LocalMedia> list, int i) {
            String strG;
            if (!t8.b.a(list) && (strG = ua.d.g(0, list)) != null) {
                ((ActivityEditMineBinding) ((BaseActivity) EditMineActivity.this).a).e.setImageURI(Uri.parse(strG));
                ((EDITMINEVIEWMODEL) ((BaseActivity) EditMineActivity.this).b).w(new File(strG));
            }
        }
    }

    public class d implements ua.b {
        public d() {
        }

        public void a(List<LocalMedia> list, int i) {
            String strG;
            if (!t8.b.a(list) && (strG = ua.d.g(0, list)) != null) {
                ((ActivityEditMineBinding) ((BaseActivity) EditMineActivity.this).a).e.setImageURI(Uri.parse(strG));
                ((EDITMINEVIEWMODEL) ((BaseActivity) EditMineActivity.this).b).w(new File(strG));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x003a */
    @RequiresApi(api = 26)
    public static String fileToBase64(File file) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        FileNotFoundException e;
        String strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[fileInputStream.available()];
                        fileInputStream.read(bArr);
                        strEncodeToString = Base64.getEncoder().encodeToString(bArr);
                        fileInputStream.close();
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                    } catch (IOException unused) {
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return strEncodeToString;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException e4) {
                e = e4;
                fileInputStream = null;
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        return strEncodeToString;
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_edit_mine;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Void r4) {
        ((EDITMINEVIEWMODEL) ((BaseActivity) this).b).p(((ActivityEditMineBinding) ((BaseActivity) this).a).b.getText().toString(), ((ActivityEditMineBinding) ((BaseActivity) this).a).d.getText().toString(), ((ActivityEditMineBinding) ((BaseActivity) this).a).c.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(p pVar) throws Exception {
        ((EDITMINEVIEWMODEL) ((BaseActivity) this).b).u.set(pVar.a());
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public EDITMINEVIEWMODEL m3initViewModel() {
        return new EDITMINEVIEWMODEL(BaseApplication.getInstance(), u8.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Void r4) {
        s.b().a(this);
        if (this.g == null) {
            this.g = new sa.b(this, (String) ((EDITMINEVIEWMODEL) ((BaseActivity) this).b).r.get());
        }
        this.g.showAtLocation(((ActivityEditMineBinding) ((BaseActivity) this).a).f, 80, 0, 0);
        this.g.d(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(int i, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            if (i == 1) {
                w();
            } else if (i == 2) {
                x();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(Void r4) {
        s.b().a(this);
        if (this.f == null) {
            this.f = new sa.a(this);
        }
        this.f.showAtLocation(((ActivityEditMineBinding) ((BaseActivity) this).a).f, 80, 0, 0);
        this.f.a(new a());
    }

    public void camera(int i) {
        String[] strArrA = i8.b.a(e.c());
        int length = strArrA.length + 1;
        String[] strArr = new String[length];
        System.arraycopy(strArrA, 0, strArr, 0, strArrA.length);
        strArr[length - 1] = "android.permission.CAMERA";
        h(new RxPermissions(this).request(strArr).subscribe(new o(this, i)));
    }

    public void initData() {
        super.initData();
        ((ActivityEditMineBinding) ((BaseActivity) this).a).a.f.setTextColor(getResources().getColor(R.color.color_42BD56));
        ((EDITMINEVIEWMODEL) ((BaseActivity) this).b).x();
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((EDITMINEVIEWMODEL) ((BaseActivity) this).b).n.observe(this, new k(this));
        ((EDITMINEVIEWMODEL) ((BaseActivity) this).b).o.observe(this, new l(this));
        ((EDITMINEVIEWMODEL) ((BaseActivity) this).b).p.observe(this, new m(this));
        h(nj.a.a().d(p.class).subscribe(new n(this)));
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ak.n.a(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f != null) {
            this.f = null;
        }
        if (this.g != null) {
            this.g = null;
        }
    }

    public final void w() {
        ua.d.c().h(this, new d());
    }

    public final void x() {
        ua.d.c().i(this, new c());
    }
}
