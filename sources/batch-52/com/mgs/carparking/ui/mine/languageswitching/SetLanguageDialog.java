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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.SetLanguageEntry;
import da.c;
import da.g;
import da.l0;
import da.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class SetLanguageDialog extends AppCompatDialog implements View.OnClickListener {
    public TextView a;
    public TextView b;
    public Context c;
    public ArrayList<Object> d;
    public String e;
    public SetLanguageAdapter f;
    public RecyclerView g;

    public class a implements SetLanguageAdapter.c {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        public void a(int i) {
            SetLanguageDialog.this.f.g(this.a, i);
            SetLanguageDialog.this.e = ((SetLanguageEntry) this.a.get(i)).getName();
        }
    }

    public List<SetLanguageEntry> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SetLanguageEntry(1, "es", t.a("es"), true));
        arrayList.add(new SetLanguageEntry(2, "es-ES", t.a("es-ES"), false));
        return arrayList;
    }

    public SetLanguageDialog(Context context) {
        super(context, R.style.dialog_center);
        this.d = new ArrayList<>();
        this.e = "es";
        requestWindowFeature(1);
        this.c = context;
    }

    public final void b(View view) {
        this.a = (TextView) view.findViewById(R.id.tv_cancel);
        this.b = (TextView) view.findViewById(R.id.tv_save);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rv_language);
        this.g = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.c));
        List<SetLanguageEntry> listD = d();
        SetLanguageAdapter setLanguageAdapter = new SetLanguageAdapter(this.c, listD);
        this.f = setLanguageAdapter;
        this.g.setAdapter(setLanguageAdapter);
        this.f.f(new a(listD));
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
    }

    public final void c() {
        getWindow().setGravity(17);
        getWindow().getWindowManager();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        setCancelable(true);
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.tv_cancel) {
            if (id == R.id.tv_save) {
                l0.n0(this.e);
                c.f("");
                g.f("CACHE_HOME_TITLE_LIST", this.d);
                g.f("CACHE_RANK_TITLE_LIST", this.d);
                g.f("CACHE_RANK_MODEL_LIST", this.d);
                AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(this.e));
                dismiss();
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) View.inflate(this.c, R.layout.dialog_language_set, null);
        b(viewGroup);
        setContentView(viewGroup);
        c();
    }
}
