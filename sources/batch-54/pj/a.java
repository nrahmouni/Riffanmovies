package pj;

import ak.g;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.databinding.BindingAdapter;
import oj.b;

/* JADX INFO: compiled from: ViewAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {

    /* JADX INFO: renamed from: pj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewAdapter.java */
    public class C0016a implements TextWatcher {
        public final /* synthetic */ b a;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public C0016a(b bVar) {
            this.a = bVar;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.c(charSequence.toString());
            }
        }
    }

    @BindingAdapter(requireAll = false, value = {"textChanged"})
    public static void a(EditText editText, b<String> bVar) {
        editText.addTextChangedListener(new C0016a(bVar));
        g.b("addTextChangedListener >>>>>> ");
    }

    @BindingAdapter(requireAll = false, value = {"requestFocus"})
    public static void b(EditText editText, Boolean bool) {
        if (bool.booleanValue()) {
            editText.setSelection(editText.getText().length());
            editText.requestFocus();
            ((InputMethodManager) editText.getContext().getSystemService("input_method")).showSoftInput(editText, 1);
        }
        editText.setFocusableInTouchMode(bool.booleanValue());
    }
}
