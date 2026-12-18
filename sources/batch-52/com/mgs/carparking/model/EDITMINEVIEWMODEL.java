package com.mgs.carparking.model;

import ak.o;
import ak.p;
import ak.r;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.MineUserInfo;
import com.mgs.carparking.netbean.UploadFileEntry;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import da.l0;
import fg.u;
import i9.l;
import i9.w;
import i9.x;
import j9.m;
import java.io.File;
import java.util.HashMap;
import java.util.regex.Pattern;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EDITMINEVIEWMODEL extends ToolbarViewModel<z8.a> {
    public SingleLiveEvent<Void> n;
    public SingleLiveEvent<Void> o;
    public SingleLiveEvent<Void> p;
    public ObservableField<String> q;
    public ObservableField<String> r;
    public ObservableField<String> s;
    public ObservableField<String> t;
    public ObservableField<String> u;
    public ObservableField<String> v;
    public String w;
    public boolean x;
    public oj.b y;
    public oj.b z;

    public class a implements u<BaseResponse<UploadFileEntry>> {
        public a() {
        }

        public void onError(Throwable th) {
            EDITMINEVIEWMODEL.this.x = false;
        }

        public void onSubscribe(jg.b bVar) {
            EDITMINEVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<UploadFileEntry> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                EDITMINEVIEWMODEL editmineviewmodel = EDITMINEVIEWMODEL.this;
                editmineviewmodel.x = false;
                editmineviewmodel.w = ((UploadFileEntry) baseResponse.getResult()).getFile_name();
                p.b(r.a().getResources().getString(R.string.str_success));
            }
        }
    }

    public class b implements u<BaseResponse<MineUserInfo>> {
        public b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<MineUserInfo> baseResponse) {
            EDITMINEVIEWMODEL.this.c();
            if (baseResponse.isOk()) {
                p.b(baseResponse.getMessage());
                if (baseResponse.getResult() != null) {
                    l0.W0(((MineUserInfo) baseResponse.getResult()).getHead_img());
                    l0.a1(((MineUserInfo) baseResponse.getResult()).getNickname());
                    nj.a.a().b(new m((MineUserInfo) baseResponse.getResult()));
                    EDITMINEVIEWMODEL.this.d();
                }
            }
        }

        public void onError(Throwable th) {
            EDITMINEVIEWMODEL.this.c();
            p.b(r.a().getResources().getString(R.string.str_save_fail));
        }

        public void onSubscribe(jg.b bVar) {
            EDITMINEVIEWMODEL.this.b(bVar);
        }
    }

    public class c implements u<BaseResponse<MineUserInfo>> {
        public c() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<MineUserInfo> baseResponse) {
            EDITMINEVIEWMODEL.this.c();
            if (!baseResponse.isOk() || baseResponse.getResult() == null) {
                return;
            }
            if (((MineUserInfo) baseResponse.getResult()).getSex() == 1) {
                EDITMINEVIEWMODEL.this.r.set(r.a().getResources().getString(R.string.str_man));
            } else if (((MineUserInfo) baseResponse.getResult()).getSex() == 0) {
                EDITMINEVIEWMODEL.this.r.set(r.a().getResources().getString(R.string.str_women));
            } else {
                EDITMINEVIEWMODEL.this.r.set(r.a().getResources().getString(R.string.str_secrecy));
            }
            if (!o.b(((MineUserInfo) baseResponse.getResult()).getNickname())) {
                EDITMINEVIEWMODEL.this.s.set(((MineUserInfo) baseResponse.getResult()).getNickname());
            }
            if (!o.b(((MineUserInfo) baseResponse.getResult()).getPhone())) {
                EDITMINEVIEWMODEL.this.t.set(((MineUserInfo) baseResponse.getResult()).getPhone());
            }
            if (!o.b(((MineUserInfo) baseResponse.getResult()).getHead_img())) {
                EDITMINEVIEWMODEL.this.u.set(((MineUserInfo) baseResponse.getResult()).getHead_img());
            }
            if (o.b(((MineUserInfo) baseResponse.getResult()).getIntro())) {
                return;
            }
            EDITMINEVIEWMODEL.this.v.set(((MineUserInfo) baseResponse.getResult()).getIntro());
        }

        public void onError(Throwable th) {
            EDITMINEVIEWMODEL.this.c();
        }

        public void onSubscribe(jg.b bVar) {
            EDITMINEVIEWMODEL.this.b(bVar);
        }
    }

    public void w(File file) {
        this.x = true;
        ((z8.a) ((BaseViewModel) this).a).y(MultipartBody.Part.createFormData("file", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file))).e(new l()).e(new i9.c()).c(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.n.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        this.o.call();
    }

    public void m() {
        this.p.call();
    }

    public void p(String str, String str2, String str3) {
        if (this.x) {
            p.b(r.a().getResources().getString(R.string.str_header_uping));
            return;
        }
        int i = 0;
        if (!o.b((CharSequence) this.r.get())) {
            if (((String) this.r.get()).equals(r.a().getResources().getString(R.string.str_man))) {
                i = 1;
            } else if (!((String) this.r.get()).equals(r.a().getResources().getString(R.string.str_women))) {
                i = 2;
            }
        }
        if (o.b(str)) {
            p.b(r.a().getResources().getString(R.string.str_nickname_write));
            return;
        }
        if (!o.b(str2) && !t("^((13[0-9])|(15[^4])|(18[0-9])|(17[0-8])|(147,145))\\d{8}$", str2)) {
            p.b("手机号格式不对");
            return;
        }
        j();
        HashMap map = new HashMap();
        map.put("nickname", str);
        map.put("sex", Integer.valueOf(i));
        map.put("head_img", this.w);
        if (o.b(str3)) {
            str3 = "";
        }
        map.put("intro", str3);
        ((z8.a) ((BaseViewModel) this).a).S(map).e(new l()).e(new i9.c()).c(new b());
    }

    public EDITMINEVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.n = new SingleLiveEvent<>();
        this.o = new SingleLiveEvent<>();
        this.p = new SingleLiveEvent<>();
        this.q = new ObservableField<>();
        this.r = new ObservableField<>("");
        this.s = new ObservableField<>();
        this.t = new ObservableField<>();
        this.u = new ObservableField<>();
        this.v = new ObservableField<>();
        this.w = "";
        this.x = false;
        this.y = new oj.b(new w(this));
        this.z = new oj.b(new x(this));
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.str_edit_info));
        ((ToolbarViewModel) this).h.set(true);
        ((ToolbarViewModel) this).g.set(r.a().getResources().getString(R.string.str_save));
    }

    public static boolean t(String str, CharSequence charSequence) {
        if (Pattern.compile(str).matcher(charSequence).find()) {
            return true;
        }
        return false;
    }

    public void x() {
        j();
        ((z8.a) ((BaseViewModel) this).a).b(new HashMap()).e(new l()).e(new i9.c()).c(new c());
    }
}
