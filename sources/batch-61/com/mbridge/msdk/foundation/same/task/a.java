package com.mbridge.msdk.foundation.same.task;

/* JADX INFO: compiled from: CommonTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a implements Runnable {
    public static long id;
    public InterfaceC0011a mListener;
    public b mState = b.READY;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.task.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CommonTask.java */
    public interface InterfaceC0011a {
        void a(b bVar);
    }

    /* JADX INFO: compiled from: CommonTask.java */
    public enum b {
        READY,
        RUNNING,
        PAUSE,
        CANCEL,
        FINISH
    }

    public abstract void cancelTask();

    public abstract void pauseTask(boolean z);

    public abstract void runTask();

    private void setState(b bVar) {
        this.mState = bVar;
        InterfaceC0011a interfaceC0011a = this.mListener;
        if (interfaceC0011a != null) {
            interfaceC0011a.a(bVar);
        }
    }

    public final void cancel() {
        b bVar = this.mState;
        b bVar2 = b.CANCEL;
        if (bVar != bVar2) {
            setState(bVar2);
            cancelTask();
        }
    }

    public final long getId() {
        return id;
    }

    public b getState() {
        return this.mState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.mState == b.READY) {
                setState(b.RUNNING);
                runTask();
                setState(b.FINISH);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setOnStateChangeListener(InterfaceC0011a interfaceC0011a) {
        this.mListener = interfaceC0011a;
    }

    public final void setPause(boolean z) {
        b bVar = this.mState;
        b bVar2 = b.PAUSE;
        if (bVar == bVar2 || bVar == b.CANCEL || bVar == b.FINISH) {
            return;
        }
        if (z) {
            setState(bVar2);
        } else {
            setState(b.RUNNING);
        }
        pauseTask(z);
    }

    public a() {
        id++;
    }
}
