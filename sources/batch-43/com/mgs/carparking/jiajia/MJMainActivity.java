package com.mgs.carparking.jiajia;

import ak.n;
import android.os.Bundle;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.basecommon.ui.BarActivity;
import j9.c0;
import jg.a;
import jg.b;
import lg.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MJMainActivity extends BarActivity {
    public a h;

    public void setDrawerHeaderAccount() {
    }

    public void j(b bVar) {
        if (this.h == null) {
            this.h = new a();
        }
        this.h.b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(c0 c0Var) throws Exception {
        setDrawerHeaderAccount();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_majia_main, false);
        this.h = new a();
        n.a(this);
        j(nj.a.a().d(c0.class).subscribe(new g() { // from class: e9.a
            public final void accept(Object obj) throws Exception {
                this.a.k((c0) obj);
            }
        }));
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.h.dispose();
    }
}
