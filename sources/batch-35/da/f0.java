package da;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: SoftKeyboardStateWatcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final List<a> a;
    public final View b;
    public int c;
    public boolean d;

    /* JADX INFO: compiled from: SoftKeyboardStateWatcher.java */
    public interface a {
        void onSoftKeyboardClosed();

        void onSoftKeyboardOpened(int i);
    }

    public f0(View view) {
        this(view, false);
    }

    public f0(View view, boolean z) {
        this.a = new LinkedList();
        this.b = view;
        this.d = z;
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public void a(a aVar) {
        this.a.add(aVar);
    }

    public final void b() {
        for (a aVar : this.a) {
            if (aVar != null) {
                aVar.onSoftKeyboardClosed();
            }
        }
    }

    public final void c(int i) {
        this.c = i;
        for (a aVar : this.a) {
            if (aVar != null) {
                aVar.onSoftKeyboardOpened(i);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Rect rect = new Rect();
        this.b.getWindowVisibleDisplayFrame(rect);
        int height = this.b.getRootView().getHeight() - (rect.bottom - rect.top);
        if (!this.d && height > this.b.getRootView().getHeight() / 5) {
            this.d = true;
            c(height);
        } else {
            if (!this.d || height >= this.b.getRootView().getHeight() / 5) {
                return;
            }
            this.d = false;
            b();
        }
    }
}
