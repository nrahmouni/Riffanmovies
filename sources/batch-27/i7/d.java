package i7;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import fg.r;

/* JADX INFO: compiled from: TextViewTextChangeEventObservable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d extends f7.a<c> {
    public final TextView a;

    /* JADX INFO: compiled from: TextViewTextChangeEventObservable.java */
    public static final class a extends gg.a implements TextWatcher {
        public final TextView a;
        public final r<? super c> b;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onDispose() {
            this.a.removeTextChangedListener(this);
        }

        public a(TextView textView, r<? super c> rVar) {
            this.a = textView;
            this.b = rVar;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!isDisposed()) {
                this.b.onNext(c.c(this.a, charSequence, i, i2, i3));
            }
        }
    }

    public void c(r<? super c> rVar) {
        a aVar = new a(this.a, rVar);
        rVar.onSubscribe(aVar);
        this.a.addTextChangedListener(aVar);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public c b() {
        TextView textView = this.a;
        return c.c(textView, textView.getText(), 0, 0, 0);
    }

    public d(TextView textView) {
        this.a = textView;
    }
}
