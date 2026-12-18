package i9;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.FEEDBACKRECORDVIEWMODEL;
import com.mgs.carparking.netbean.FeedbackRecordEntry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: ITEMFEEDBACKRECORDVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class o1 extends mj.e<FEEDBACKRECORDVIEWMODEL> {
    public FeedbackRecordEntry c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<Boolean> f159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<Boolean> f160e;
    public ObservableField<String> f;
    public ObservableField<SpannableStringBuilder> g;
    public oj.b h;

    /* JADX INFO: compiled from: ITEMFEEDBACKRECORDVIEWMODEL.java */
    public class a extends ClickableSpan {
        public final /* synthetic */ FEEDBACKRECORDVIEWMODEL a;
        public final /* synthetic */ String b;

        public a(FEEDBACKRECORDVIEWMODEL feedbackrecordviewmodel, String str) {
            this.a = feedbackrecordviewmodel;
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            this.a.q.setValue(this.b);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            textPaint.setColor(Color.parseColor("#365899"));
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        da.e.c(this.c.getContent());
    }

    public o1(@NonNull FEEDBACKRECORDVIEWMODEL feedbackrecordviewmodel, FeedbackRecordEntry feedbackRecordEntry, String str, int i) {
        super(feedbackrecordviewmodel);
        Boolean bool = Boolean.TRUE;
        this.f159d = new ObservableField<>(bool);
        Boolean bool2 = Boolean.FALSE;
        this.f160e = new ObservableField<>(bool2);
        this.f = new ObservableField<>();
        this.g = new ObservableField<>();
        this.h = new oj.b(new oj.a() { // from class: i9.n1
            public final void call() {
                this.a.c();
            }
        });
        this.c = feedbackRecordEntry;
        ((mj.e) this).b = str;
        if (i == 0) {
            this.f159d.set(bool2);
        } else {
            this.f159d.set(bool);
        }
        if (!ak.o.b(da.l0.P())) {
            this.f.set(da.l0.P());
        }
        String reply_content = feedbackRecordEntry.getReply_content();
        if (!ak.o.b(reply_content)) {
            Matcher matcher = Pattern.compile("#(.+)#").matcher(reply_content);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(reply_content);
            if (matcher.find()) {
                spannableStringBuilder.setSpan(new a(feedbackrecordviewmodel, matcher.group(1)), reply_content.indexOf("#"), reply_content.length(), 33);
                this.g.set(spannableStringBuilder);
            } else {
                this.g.set(spannableStringBuilder);
            }
        }
        if (ak.o.b(feedbackRecordEntry.getReply_content())) {
            this.f160e.set(bool2);
        } else {
            this.f160e.set(bool);
        }
    }
}
