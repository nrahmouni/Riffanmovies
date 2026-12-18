package i9;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.CommentListVideoEntry;
import com.mgs.carparking.netbean.DiscussListEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: ITEMCOMMENTVIDEOVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class y0 extends mj.c<VIDEOPLAYDETAILVIEWMODEL> {
    public int b;
    public CommentListVideoEntry c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<DiscussListEntry> f65e;
    public ObservableList<u0> f;
    public bk.c<u0> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public ObservableField<String> j;
    public ObservableField<String> k;
    public ObservableField<String> l;
    public ObservableField<String> m;
    public ObservableField<Boolean> n;
    public ObservableField<Boolean> o;
    public ObservableField<Boolean> p;
    public ObservableField<SpannableStringBuilder> q;
    public String r;
    public Drawable s;
    public oj.b t;
    public oj.b u;

    /* JADX INFO: compiled from: ITEMCOMMENTVIDEOVIEWMODEL.java */
    public class a extends ClickableSpan {
        public final /* synthetic */ VIDEOPLAYDETAILVIEWMODEL a;

        public a(VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel) {
            this.a = videoplaydetailviewmodel;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            this.a.j.setValue(y0.this.r);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            textPaint.setColor(Color.parseColor("#365899"));
            textPaint.setUnderlineText(false);
        }
    }

    public static /* synthetic */ void g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        ak.o.b(this.r);
    }

    public y0(@NonNull VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel, CommentListVideoEntry commentListVideoEntry, int i) {
        super(videoplaydetailviewmodel);
        this.d = 0;
        this.f65e = new ArrayList();
        this.f = new ObservableArrayList();
        this.g = bk.c.d(new v0());
        this.h = new ObservableField<>();
        this.i = new ObservableField<>();
        this.j = new ObservableField<>();
        this.k = new ObservableField<>();
        this.l = new ObservableField<>();
        this.m = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.n = new ObservableField<>(bool);
        this.o = new ObservableField<>(bool);
        Boolean bool2 = Boolean.TRUE;
        this.p = new ObservableField<>(bool2);
        this.q = new ObservableField<>();
        this.r = "";
        this.t = new oj.b(new w0(this));
        this.u = new oj.b(new x0());
        this.c = commentListVideoEntry;
        this.b = i;
        this.h.set(commentListVideoEntry.getUser_info().getNickname());
        String content = commentListVideoEntry.getContent();
        if (!ak.o.b(content)) {
            Matcher matcher = Pattern.compile("(http://|https://).+./").matcher(content);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            if (matcher.find()) {
                this.r = matcher.group();
                spannableStringBuilder.setSpan(new a(videoplaydetailviewmodel), content.indexOf("http"), content.lastIndexOf("/") + 1, 33);
                this.q.set(spannableStringBuilder);
            } else {
                this.q.set(spannableStringBuilder);
            }
        }
        if (!ak.o.b(commentListVideoEntry.getUser_info().getHead_img())) {
            this.j.set(commentListVideoEntry.getUser_info().getHead_img());
        }
        if (commentListVideoEntry.getDiscuss_list() != null && commentListVideoEntry.getDiscuss_list().size() > 0) {
            List<DiscussListEntry> discuss_list = commentListVideoEntry.getDiscuss_list();
            this.f65e = discuss_list;
            this.d = discuss_list.size();
            this.p.set(bool2);
            this.o.set(bool);
            if (commentListVideoEntry.getDiscuss_count() > 3) {
                this.n.set(bool2);
                this.m.set("查看全部" + commentListVideoEntry.getDiscuss_count() + "条评论");
            } else {
                this.n.set(bool);
            }
            this.f.clear();
            for (int i2 = 0; i2 < commentListVideoEntry.getDiscuss_list().size(); i2++) {
                this.f.add(new u0(videoplaydetailviewmodel, (DiscussListEntry) commentListVideoEntry.getDiscuss_list().get(i2), i2, i));
            }
            return;
        }
        this.p.set(bool);
        this.o.set(bool);
    }
}
