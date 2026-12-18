package com.mgs.carparking.model;

import ak.o;
import ak.p;
import ak.r;
import android.app.Application;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.SpecialCollectionEntry;
import com.mgs.carparking.netbean.FeedbackTypeEntry;
import com.mgs.carparking.netbean.UploadFileEntry;
import com.mgs.carparking.ui.mine.feedback.FeedbackRecordActivity;
import com.mgs.carparking.ui.toolbar.ToolbarViewModel;
import da.l0;
import fg.u;
import i9.c0;
import i9.d0;
import i9.e0;
import i9.f0;
import i9.g0;
import i9.l;
import i9.q1;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import me.goldze.mvvmhabit.base.BaseViewModel;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import me.goldze.mvvmhabit.http.BaseResponse;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class FEEDBACKVIEWMODEL extends ToolbarViewModel<z8.a> {
    public oj.b A;
    public oj.b B;
    public ObservableField<String> n;
    public ObservableField<String> o;
    public ObservableField<Boolean> p;
    public SingleLiveEvent<Void> q;
    public ObservableField<Boolean> r;
    public ObservableField<SpannableStringBuilder> s;
    public SingleLiveEvent<String> t;
    public boolean u;
    public String v;
    public ObservableList<q1> w;
    public bk.c<q1> x;
    public oj.b y;
    public oj.b z;

    public class a extends ClickableSpan {
        public a() {
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            textPaint.setColor(Color.parseColor("#365899"));
            textPaint.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            if (o.b(l0.W())) {
                FEEDBACKVIEWMODEL.this.t.setValue("http://dg10.tv");
            } else {
                FEEDBACKVIEWMODEL.this.t.setValue(l0.W());
            }
        }
    }

    public class b implements u<BaseResponse<UploadFileEntry>> {
        public b() {
        }

        public void onError(Throwable th) {
            FEEDBACKVIEWMODEL.this.u = false;
        }

        public void onSubscribe(jg.b bVar) {
            FEEDBACKVIEWMODEL.this.b(bVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<UploadFileEntry> baseResponse) {
            if (baseResponse.isOk() && baseResponse.getResult() != null) {
                FEEDBACKVIEWMODEL feedbackviewmodel = FEEDBACKVIEWMODEL.this;
                feedbackviewmodel.u = false;
                feedbackviewmodel.v = ((UploadFileEntry) baseResponse.getResult()).getFile_name();
                p.b(r.a().getResources().getString(R.string.str_success));
            }
        }
    }

    public class c implements u<BaseResponse<String>> {
        public c() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onSuccess(BaseResponse<String> baseResponse) {
            FEEDBACKVIEWMODEL.this.c();
            p.b(baseResponse.getMessage());
            FEEDBACKVIEWMODEL.this.d();
        }

        public void onError(Throwable th) {
            FEEDBACKVIEWMODEL.this.c();
            p.b(r.a().getResources().getString(R.string.str_fail));
        }

        public void onSubscribe(jg.b bVar) {
            FEEDBACKVIEWMODEL.this.b(bVar);
        }
    }

    public static /* synthetic */ void y() {
    }

    public void z(File file) {
        this.u = true;
        ((z8.a) ((BaseViewModel) this).a).y(MultipartBody.Part.createFormData("file", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file))).e(new l()).e(new i9.c()).c(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.q.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        this.r.set(Boolean.FALSE);
        this.v = "";
    }

    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void v() {
        if (o.b(((String) this.o.get()).trim())) {
            p.b(r.a().getResources().getString(R.string.str_write_content));
            return;
        }
        if (this.u) {
            p.b(r.a().getResources().getString(R.string.str_pic_uping));
            return;
        }
        String name = "";
        for (int i = 0; i < this.w.size(); i++) {
            if (((Boolean) ((q1) this.w.get(i)).e.get()).booleanValue()) {
                name = ((q1) this.w.get(i)).d.getName();
            }
        }
        j();
        HashMap map = new HashMap();
        map.put("type", 1);
        map.put(SpecialCollectionEntry.CONTENT, this.o.get());
        map.put("tags", name);
        map.put("imgs", this.v);
        ((z8.a) ((BaseViewModel) this).a).s(map).e(new l()).e(new i9.c()).c(new c());
    }

    public void getType(int i) {
        List arrayList = new ArrayList();
        if (!o.b(l0.u())) {
            arrayList = Arrays.asList(l0.u().split(","));
        }
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            if (i == 1) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 == 1) {
                        arrayList2.add(new FeedbackTypeEntry((String) arrayList.get(i2), true));
                    } else {
                        arrayList2.add(new FeedbackTypeEntry((String) arrayList.get(i2), false));
                    }
                }
            } else if (i == 2) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (i3 == 2) {
                        arrayList2.add(new FeedbackTypeEntry((String) arrayList.get(i3), true));
                    } else {
                        arrayList2.add(new FeedbackTypeEntry((String) arrayList.get(i3), false));
                    }
                }
            } else if (i == 3) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 == 3) {
                        arrayList2.add(new FeedbackTypeEntry((String) arrayList.get(i4), true));
                    } else {
                        arrayList2.add(new FeedbackTypeEntry((String) arrayList.get(i4), false));
                    }
                }
            } else if (i == 0) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    if (i5 == 0) {
                        arrayList2.add(new FeedbackTypeEntry((String) arrayList.get(i5), true));
                    } else {
                        arrayList2.add(new FeedbackTypeEntry((String) arrayList.get(i5), false));
                    }
                }
            }
            this.w.clear();
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                this.w.add(new q1(this, (FeedbackTypeEntry) arrayList2.get(i6), this.w, i6));
            }
        }
    }

    public FEEDBACKVIEWMODEL(@NonNull Application application, z8.a aVar) {
        String str;
        super(application, aVar);
        this.n = new ObservableField<>("0/200");
        this.o = new ObservableField<>("");
        Boolean bool = Boolean.FALSE;
        this.p = new ObservableField<>(bool);
        this.q = new SingleLiveEvent<>();
        this.r = new ObservableField<>(bool);
        this.s = new ObservableField<>();
        this.t = new SingleLiveEvent<>();
        this.u = false;
        this.v = "";
        this.w = new ObservableArrayList();
        this.x = bk.c.d(new c0());
        this.y = new oj.b(new d0(this));
        this.z = new oj.b(new e0(this));
        this.A = new oj.b(new f0(this));
        this.B = new oj.b(new g0());
        ((ToolbarViewModel) this).f.set(r.a().getResources().getString(R.string.text_mine_feedback));
        ((ToolbarViewModel) this).h.set(true);
        ((ToolbarViewModel) this).g.set(r.a().getResources().getString(R.string.str_feedback_histroy));
        if (!o.b(l0.W())) {
            str = "如遇无法播放、闪退等问题，请点击: " + l0.W() + " 下载最新版本。";
        } else {
            str = "如遇无法播放、闪退等问题，请点击: http://dg10.tv 下载最新版本。";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new a(), 17, str.length() - 8, 33);
        this.s.set(spannableStringBuilder);
    }

    public void m() {
        super.m();
        startActivity(FeedbackRecordActivity.class);
    }
}
