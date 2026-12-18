package j3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    public final Context a;
    public final RunnableC0002a b;
    public boolean c;

    /* JADX INFO: renamed from: j3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    public final class RunnableC0002a extends BroadcastReceiver implements Runnable {
        public final b a;
        public final Handler b;

        public RunnableC0002a(Handler handler, b bVar) {
            this.b = handler;
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.c) {
                this.a.onAudioBecomingNoisy();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.b.post(this);
            }
        }
    }

    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    public interface b {
        void onAudioBecomingNoisy();
    }

    public void b(boolean z) {
        if (z && !this.c) {
            this.a.registerReceiver(this.b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.c = true;
        } else {
            if (z || !this.c) {
                return;
            }
            this.a.unregisterReceiver(this.b);
            this.c = false;
        }
    }

    public a(Context context, Handler handler, b bVar) {
        this.a = context.getApplicationContext();
        this.b = new RunnableC0002a(handler, bVar);
    }
}
