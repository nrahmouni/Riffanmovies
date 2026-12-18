package com.yzq.zxinglibrary.android;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import uc.c;
import vc.f;
import w5.i;
import xc.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CaptureActivityHandler extends Handler {
    public static final String e = CaptureActivityHandler.class.getSimpleName();
    public final CaptureActivity a;
    public final f b;
    public State c;
    public final c d;

    public enum State {
        PREVIEW,
        SUCCESS,
        DONE
    }

    public void a() {
        this.c = State.DONE;
        this.d.j();
        Message.obtain(this.b.a(), 5).sendToTarget();
        try {
            this.b.join(500L);
        } catch (InterruptedException unused) {
        }
        removeMessages(3);
        removeMessages(2);
    }

    public void b() {
        if (this.c == State.SUCCESS) {
            this.c = State.PREVIEW;
            this.d.g(this.b.a(), 1);
            this.a.drawViewfinder();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 2) {
            this.c = State.PREVIEW;
            this.d.g(this.b.a(), 1);
        }
        if (i == 3) {
            this.c = State.SUCCESS;
            this.a.handleDecode((i) message.obj);
            return;
        }
        switch (i) {
            case 6:
                b();
                break;
            case 7:
                this.a.setResult(-1, (Intent) message.obj);
                this.a.finish();
                break;
            case 8:
                this.a.switchFlashImg(8);
                break;
            case 9:
                this.a.switchFlashImg(9);
                break;
        }
    }

    public CaptureActivityHandler(CaptureActivity captureActivity, c cVar) {
        this.a = captureActivity;
        f fVar = new f(captureActivity, new a(captureActivity.getViewfinderView()));
        this.b = fVar;
        fVar.start();
        this.c = State.SUCCESS;
        this.d = cVar;
        cVar.i();
        b();
    }
}
