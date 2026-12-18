package com.mgs.carparking.widgets.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.esmoviecine.movie_es.R;
import da.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class BarrageHorizonalDialog extends AppCompatDialog implements View.OnClickListener {
    public Context a;
    public EditText b;
    public TextView c;
    public Button d;
    public d e;
    public InputMethodManager f;

    public class a implements DialogInterface.OnShowListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            BarrageHorizonalDialog.this.b.setFocusableInTouchMode(true);
            BarrageHorizonalDialog.this.b.requestFocus();
            ((InputMethodManager) BarrageHorizonalDialog.this.b.getContext().getSystemService("input_method")).showSoftInput(BarrageHorizonalDialog.this.b, 1);
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            BarrageHorizonalDialog.this.f.showSoftInput(view, 2);
            return false;
        }
    }

    public class c implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            BarrageHorizonalDialog.this.c.setText((20 - editable.length()) + "");
            if (editable.length() > 0) {
                BarrageHorizonalDialog.this.d.setEnabled(true);
                BarrageHorizonalDialog.this.d.setTextColor(BarrageHorizonalDialog.this.a.getResources().getColor(R.color.white));
                BarrageHorizonalDialog.this.d.setBackground(BarrageHorizonalDialog.this.a.getResources().getDrawable(R.drawable.shape_video_barrage_submit_green));
            } else {
                BarrageHorizonalDialog.this.d.setEnabled(false);
                BarrageHorizonalDialog.this.d.setTextColor(BarrageHorizonalDialog.this.a.getResources().getColor(R.color.color_999999));
                BarrageHorizonalDialog.this.d.setBackground(BarrageHorizonalDialog.this.a.getResources().getDrawable(R.drawable.bg_video_comment_edit));
            }
        }
    }

    public interface d {
        void a(String str);
    }

    public void i(d dVar) {
        this.e = dVar;
    }

    public BarrageHorizonalDialog(Context context) {
        super(context, R.style.dialog_center1);
        requestWindowFeature(1);
        this.a = context;
    }

    public final void g(View view) {
        this.b = (EditText) view.findViewById(R.id.et_input);
        this.c = (TextView) view.findViewById(R.id.tv_et_num);
        Button button = (Button) view.findViewById(R.id.bt_submit);
        this.d = button;
        button.setOnClickListener(this);
    }

    public final void h() {
        getWindow().setGravity(80);
        getWindow().getWindowManager();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        getWindow().setSoftInputMode(4);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.bt_submit) {
            String strTrim = this.b.getText().toString().trim();
            s.c(this.b);
            d dVar = this.e;
            if (dVar != null) {
                dVar.a(strTrim);
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this.a, R.layout.dialog_video_horizonal_barrage, null);
        g(viewGroup);
        setContentView(viewGroup);
        h();
        setOnShowListener(new a());
        this.f = (InputMethodManager) this.a.getSystemService("input_method");
        this.b.setOnTouchListener(new b());
        this.b.addTextChangedListener(new c());
    }
}
