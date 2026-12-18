package com.luck.picture.lib.widget;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: SlideSelectionHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a implements SlideSelectTouchListener.b {
    public final InterfaceC0002a a;
    public b b = null;
    public HashSet<Integer> c;

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SlideSelectionHandler.java */
    public interface InterfaceC0002a {
        void a(int i, int i2, boolean z, boolean z2);

        Set<Integer> getSelection();
    }

    /* JADX INFO: compiled from: SlideSelectionHandler.java */
    public interface b {
        void a(int i);

        void b(int i, boolean z);
    }

    public void a(int i) {
        this.c = null;
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    public void b(int i) {
        this.c = new HashSet<>();
        Set<Integer> selection = this.a.getSelection();
        if (selection != null) {
            this.c.addAll(selection);
        }
        boolean zContains = this.c.contains(Integer.valueOf(i));
        this.a.a(i, i, !this.c.contains(Integer.valueOf(i)), true);
        b bVar = this.b;
        if (bVar != null) {
            bVar.b(i, zContains);
        }
    }

    public void c(int i, int i2, boolean z) {
        while (i <= i2) {
            d(i, i, z != this.c.contains(Integer.valueOf(i)));
            i++;
        }
    }

    public final void d(int i, int i2, boolean z) {
        this.a.a(i, i2, z, false);
    }

    public a(InterfaceC0002a interfaceC0002a) {
        this.a = interfaceC0002a;
    }
}
