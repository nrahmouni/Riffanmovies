package j3;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: AudioFocusManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c {
    public final AudioManager a;
    public final a b;

    @Nullable
    public b c;

    @Nullable
    public l3.d d;
    public int f;
    public AudioFocusRequest h;
    public boolean i;
    public float g = 1.0f;
    public int e = 0;

    /* JADX INFO: compiled from: AudioFocusManager.java */
    public class a implements AudioManager.OnAudioFocusChangeListener {
        public final Handler a;

        public a(Handler handler) {
            this.a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i) {
            c.this.g(i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            this.a.post(new j3.b(this, i));
        }
    }

    /* JADX INFO: compiled from: AudioFocusManager.java */
    public interface b {
        void executePlayerCommand(int i);

        void setVolumeMultiplier(float f);
    }

    public final void g(int i) {
        if (i == -3 || i == -2) {
            if (i != -2 && !o()) {
                l(3);
                return;
            } else {
                e(0);
                l(2);
                return;
            }
        }
        if (i == -1) {
            e(-1);
            a();
        } else if (i == 1) {
            l(1);
            e(1);
        } else {
            e5.k.h("AudioFocusManager", "Unknown focus change type: " + i);
        }
    }

    public void h() {
        this.c = null;
        a();
    }

    public final boolean m(int i) {
        return i == 1 || this.f != 1;
    }

    public final void a() {
        if (this.e == 0) {
            return;
        }
        if (e5.h0.a >= 26) {
            c();
        } else {
            b();
        }
        l(0);
    }

    public final void b() {
        this.a.abandonAudioFocus(this.b);
    }

    @RequiresApi(26)
    public final void c() {
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest != null) {
            androidx.media.c.a(this.a, audioFocusRequest);
        }
    }

    public final void e(int i) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.executePlayerCommand(i);
        }
    }

    public float f() {
        return this.g;
    }

    public final int i() {
        if (this.e == 1) {
            return 1;
        }
        if ((e5.h0.a >= 26 ? k() : j()) == 1) {
            l(1);
            return 1;
        }
        l(0);
        return -1;
    }

    public final int j() {
        return this.a.requestAudioFocus(this.b, e5.h0.P(((l3.d) e5.a.e(this.d)).c), this.f);
    }

    @RequiresApi(26)
    public final int k() {
        AudioFocusRequest audioFocusRequest = this.h;
        if (audioFocusRequest == null || this.i) {
            this.h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f) : new AudioFocusRequest.Builder(this.h)).setAudioAttributes(((l3.d) e5.a.e(this.d)).a()).setWillPauseWhenDucked(o()).setOnAudioFocusChangeListener(this.b).build();
            this.i = false;
        }
        return androidx.media.b.a(this.a, this.h);
    }

    public final void l(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        b bVar = this.c;
        if (bVar != null) {
            bVar.setVolumeMultiplier(f);
        }
    }

    public final boolean o() {
        l3.d dVar = this.d;
        return dVar != null && dVar.a == 1;
    }

    public c(Context context, Handler handler, b bVar) {
        this.a = (AudioManager) context.getApplicationContext().getSystemService("audio");
        this.c = bVar;
        this.b = new a(handler);
    }

    public int n(boolean z, int i) {
        if (m(i)) {
            a();
            if (!z) {
                return -1;
            }
            return 1;
        }
        if (!z) {
            return -1;
        }
        return i();
    }
}
