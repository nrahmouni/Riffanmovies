package com.mgs.carparking.util.floatUtil;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.ui.MainActivity;
import da.d0;
import da.l0;
import j9.i;
import j9.y;
import q8.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FloatClingView extends FrameLayout {
    public d0 a;

    public class a implements d0.b {
        public a() {
        }

        public void a(long j) {
            Log.i("wangyi", "111");
            if (l0.U() <= l0.j()) {
                l0.c1(l0.U() + 120000);
            } else {
                FloatClingView.this.a.b();
                FloatClingView.this.a = null;
            }
        }
    }

    public class b implements View.OnClickListener {

        public class a implements p8.a {
            public void b(g gVar) {
            }

            public a() {
            }

            public void a(g gVar) {
                Log.i("wangyi", "停止成功");
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o8.a aVar = MainActivity.mClingPlayControl;
            if (aVar != null) {
                aVar.b(new a());
            }
            nj.a.a().b(new y());
            nj.a.a().b(new i());
        }
    }

    public FloatClingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    public FloatClingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }

    public final void c() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_cling_float, (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.a.c(120000L, new a());
        viewInflate.findViewById(R.id.iv_delete).setOnClickListener(new b());
        addView(viewInflate, layoutParams);
    }
}
