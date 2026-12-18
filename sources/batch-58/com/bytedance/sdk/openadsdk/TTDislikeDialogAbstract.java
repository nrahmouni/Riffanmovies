package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.EO.NV;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class TTDislikeDialogAbstract extends Dialog implements NV.MY {
    private String Cc;
    public final NV EO;
    public String IlO;
    public List<FilterWord> MY;
    private View tV;

    public TTDislikeDialogAbstract(@NonNull Context context) {
        super(context);
        NV nv = new NV();
        this.EO = nv;
        nv.IlO(this);
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    public void destroy() {
        NV nv = this.EO;
        if (nv != null) {
            nv.IlO();
        }
    }

    public NV getDislikeManager() {
        return this.EO;
    }

    public void onSuggestionSubmit(String str) {
        NV nv = this.EO;
        if (nv != null) {
            nv.EO(str);
        }
    }

    public void setMaterialMeta(String str, List<FilterWord> list) {
        this.IlO = str;
        this.MY = list;
        this.EO.IlO(str);
        this.EO.IlO(this.MY);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.tV = getLayoutView();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        View view = this.tV;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        setContentView(view, layoutParams);
    }

    public TTDislikeDialogAbstract(@NonNull Context context, int i, String str) {
        super(context, i);
        this.Cc = str;
        NV nv = new NV();
        this.EO = nv;
        nv.IlO(this);
    }
}
