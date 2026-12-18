package rj;

import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import java.util.concurrent.TimeUnit;
import lg.g;

/* JADX INFO: compiled from: ViewAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {

    /* JADX INFO: renamed from: rj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewAdapter.java */
    public class C0011a implements g<Object> {
        public final /* synthetic */ oj.b a;

        public C0011a(oj.b bVar) {
            this.a = bVar;
        }

        public void accept(Object obj) throws Exception {
            oj.b bVar = this.a;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    /* JADX INFO: compiled from: ViewAdapter.java */
    public class b implements g<Object> {
        public final /* synthetic */ oj.b a;

        public b(oj.b bVar) {
            this.a = bVar;
        }

        public void accept(Object obj) throws Exception {
            oj.b bVar = this.a;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    /* JADX INFO: compiled from: ViewAdapter.java */
    public class c implements g<Object> {
        public final /* synthetic */ oj.b a;
        public final /* synthetic */ View b;

        public c(oj.b bVar, View view) {
            this.a = bVar;
            this.b = view;
        }

        public void accept(Object obj) throws Exception {
            oj.b bVar = this.a;
            if (bVar != null) {
                bVar.c(this.b);
            }
        }
    }

    @BindingAdapter(requireAll = false, value = {"onClickCommand", "isThrottleFirst"})
    public static void b(View view, oj.b bVar, boolean z) {
        if (z) {
            h7.a.a(view).subscribe(new C0011a(bVar));
        } else {
            h7.a.a(view).throttleFirst(200L, TimeUnit.MILLISECONDS).subscribe(new b(bVar));
        }
    }

    @BindingAdapter(requireAll = false, value = {"isVisible"})
    public static void a(View view, Boolean bool) {
        if (bool.booleanValue()) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    @BindingAdapter(requireAll = false, value = {"onLongClickCommand"})
    public static void c(View view, oj.b bVar) {
        h7.a.b(view).subscribe(new c(bVar, view));
    }

    @BindingAdapter(requireAll = false, value = {"textMovement"})
    public static void d(TextView textView, Boolean bool) {
        if (bool.booleanValue()) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }
}
