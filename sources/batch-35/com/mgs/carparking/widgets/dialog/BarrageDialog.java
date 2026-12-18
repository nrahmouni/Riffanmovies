package com.mgs.carparking.widgets.dialog;

import android.app.Activity;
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
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialog;
import com.vungle.mediation.R;
import da.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class BarrageDialog extends AppCompatDialog implements View.OnClickListener {
    public Context a;
    public Activity b;
    public EditText c;
    public TextView d;
    public Button e;
    public d f;
    public InputMethodManager g;

    public class a implements DialogInterface.OnShowListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            BarrageDialog.this.c.setFocusableInTouchMode(true);
            BarrageDialog.this.c.requestFocus();
            ((InputMethodManager) BarrageDialog.this.c.getContext().getSystemService("input_method")).showSoftInput(BarrageDialog.this.c, 1);
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            BarrageDialog.this.g.showSoftInput(view, 2);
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
            BarrageDialog.this.d.setText((20 - editable.length()) + "");
            if (editable.length() > 0) {
                BarrageDialog.this.e.setEnabled(true);
                BarrageDialog.this.e.setTextColor(BarrageDialog.this.a.getResources().getColor(R.color.white));
                BarrageDialog.this.e.setBackground(BarrageDialog.this.a.getResources().getDrawable(R.drawable.shape_video_barrage_submit_green));
            } else {
                BarrageDialog.this.e.setEnabled(false);
                BarrageDialog.this.e.setTextColor(BarrageDialog.this.a.getResources().getColor(R.color.color_ededed));
                BarrageDialog.this.e.setBackground(BarrageDialog.this.a.getResources().getDrawable(R.drawable.shape_video_barrage_submit));
            }
        }
    }

    public interface d {
        void a(String str);
    }

    public void i(d dVar) {
        this.f = dVar;
    }

    public BarrageDialog(Context context, Activity activity) {
        super(context, R.style.dialog_center1);
        requestWindowFeature(1);
        this.a = context;
        this.b = activity;
    }

    public final void g(View view) {
        this.c = (EditText) view.findViewById(R.id.et_input);
        this.d = (TextView) view.findViewById(R.id.tv_et_num);
        Button button = (Button) view.findViewById(R.id.bt_submit);
        this.e = button;
        button.setOnClickListener(this);
    }

    public final void h(View view) {
        getWindow().setGravity(80);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        getWindow().getWindowManager();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        getWindow().setSoftInputMode(4);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.bt_submit) {
            String strTrim = this.c.getText().toString().trim();
            s.c(this.c);
            d dVar = this.f;
            if (dVar != null) {
                dVar.a(strTrim);
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this.a, R.layout.dialog_video_barrage, null);
        g(viewGroup);
        setContentView(viewGroup);
        h(viewGroup);
        setOnShowListener(new a());
        this.g = (InputMethodManager) this.a.getSystemService("input_method");
        this.c.setOnTouchListener(new b());
        this.c.addTextChangedListener(new c());
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            dismiss();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
