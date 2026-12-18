package com.mgs.carparking.ui.mine.languageswitching;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.os.LocaleListCompat;
import com.unity3d.ads.R;
import da.c;
import da.g;
import da.l0;
import da.t;
import java.util.ArrayList;
import y9.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class LanguageSwitchingDialog extends AppCompatDialog implements View.OnClickListener {
    public TextView a;
    public TextView b;
    public TextView c;
    public Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<Object> f17e;

    public LanguageSwitchingDialog(Context context) {
        super(context, R.style.dialog_center);
        this.f17e = new ArrayList<>();
        requestWindowFeature(1);
        this.d = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        dismiss();
    }

    public final void c(View view) {
        this.a = (TextView) view.findViewById(R.id.tv_cancel);
        this.b = (TextView) view.findViewById(R.id.tv_es);
        this.c = (TextView) view.findViewById(R.id.tv_es_es);
        if (l0.l().equals("es")) {
            this.b.setTextColor(this.d.getResources().getColor(R.color.color_42BD56));
        } else if (l0.l().equals("es-ES")) {
            this.c.setTextColor(this.d.getResources().getColor(R.color.color_42BD56));
        }
        this.b.setText(t.a("es"));
        this.c.setText(t.a("es-ES"));
        this.a.setOnClickListener(new a(this));
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
    }

    public final void e() {
        getWindow().setGravity(80);
        getWindow().getWindowManager();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        switch (view.getId()) {
            case R.id.tv_es /* 2131363570 */:
                str = "es";
                break;
            case R.id.tv_es_es /* 2131363571 */:
                str = "es-ES";
                break;
            default:
                str = "";
                break;
        }
        l0.n0(str);
        c.f("");
        g.f("CACHE_HOME_TITLE_LIST", this.f17e);
        g.f("CACHE_RANK_TITLE_LIST", this.f17e);
        g.f("CACHE_RANK_MODEL_LIST", this.f17e);
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(str));
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this.d, R.layout.dialog_language_switching, null);
        c(viewGroup);
        setContentView(viewGroup);
        e();
    }
}
