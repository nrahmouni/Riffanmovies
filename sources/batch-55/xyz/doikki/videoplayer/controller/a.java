package xyz.doikki.videoplayer.controller;

import android.content.Context;
import android.view.OrientationEventListener;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a extends OrientationEventListener {
    public long a;
    public InterfaceC0001a b;

    /* JADX INFO: renamed from: xyz.doikki.videoplayer.controller.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OrientationHelper.java */
    public interface InterfaceC0001a {
        void onOrientationChanged(int i);
    }

    public void a(InterfaceC0001a interfaceC0001a) {
        this.b = interfaceC0001a;
    }

    public a(Context context) {
        super(context);
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.a < 300) {
            return;
        }
        InterfaceC0001a interfaceC0001a = this.b;
        if (interfaceC0001a != null) {
            interfaceC0001a.onOrientationChanged(i);
        }
        this.a = jCurrentTimeMillis;
    }
}
