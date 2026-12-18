package j3;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import java.util.ArrayList;

/* JADX INFO: compiled from: DefaultRenderersFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class i implements r0 {
    public final Context a;

    @Nullable
    public com.google.android.exoplayer2.drm.a<n3.j> b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public com.google.android.exoplayer2.mediacodec.b g;

    @Deprecated
    public i(Context context, int i) {
        this(context, i, 5000L);
    }

    @Override // j3.r0
    public o0[] a(Handler handler, f5.q qVar, com.google.android.exoplayer2.audio.a aVar, r4.j jVar, a4.d dVar, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar2) {
        com.google.android.exoplayer2.drm.a<n3.j> aVar3 = aVar2 == null ? this.b : aVar2;
        ArrayList<o0> arrayList = new ArrayList<>();
        com.google.android.exoplayer2.drm.a<n3.j> aVar4 = aVar3;
        h(this.a, this.c, this.g, aVar4, this.e, this.f, handler, qVar, this.d, arrayList);
        c(this.a, this.c, this.g, aVar4, this.e, this.f, b(), handler, aVar, arrayList);
        g(this.a, jVar, handler.getLooper(), this.c, arrayList);
        e(this.a, dVar, handler.getLooper(), this.c, arrayList);
        d(this.a, this.c, arrayList);
        f(this.a, handler, this.c, arrayList);
        return (o0[]) arrayList.toArray(new o0[0]);
    }

    public AudioProcessor[] b() {
        return new AudioProcessor[0];
    }

    public void f(Context context, Handler handler, int i, ArrayList<o0> arrayList) {
    }

    @Deprecated
    public i(Context context, int i, long j2) {
        this(context, null, i, j2);
    }

    public void c(Context context, int i, com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, boolean z, boolean z2, AudioProcessor[] audioProcessorArr, Handler handler, com.google.android.exoplayer2.audio.a aVar2, ArrayList<o0> arrayList) {
        int i2;
        int i3;
        arrayList.add(new com.google.android.exoplayer2.audio.f(context, bVar, aVar, z, z2, handler, aVar2, new DefaultAudioSink(l3.e.b(context), audioProcessorArr)));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (o0) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                    e5.k.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i3 = i2 + 1;
                    try {
                        arrayList.add(i2, (o0) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                        e5.k.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i2 = i3;
                        i3 = i2;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating FLAC extension", e);
                }
            } catch (ClassNotFoundException unused4) {
            }
            try {
                arrayList.add(i3, (o0) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.a.class, AudioProcessor[].class).newInstance(handler, aVar2, audioProcessorArr));
                e5.k.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e2);
            }
        } catch (Exception e3) {
            throw new RuntimeException("Error instantiating Opus extension", e3);
        }
    }

    public void d(Context context, int i, ArrayList<o0> arrayList) {
        arrayList.add(new g5.b());
    }

    public void e(Context context, a4.d dVar, Looper looper, int i, ArrayList<o0> arrayList) {
        arrayList.add(new com.google.android.exoplayer2.metadata.a(dVar, looper));
    }

    public void g(Context context, r4.j jVar, Looper looper, int i, ArrayList<o0> arrayList) {
        arrayList.add(new r4.k(jVar, looper));
    }

    public void h(Context context, int i, com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, boolean z, boolean z2, Handler handler, f5.q qVar, long j2, ArrayList<o0> arrayList) {
        int i2;
        arrayList.add(new f5.d(context, bVar, j2, aVar, z, z2, handler, qVar, 50));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (o0) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, f5.q.class, Integer.TYPE).newInstance(Long.valueOf(j2), handler, qVar, 50));
                    e5.k.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            arrayList.add(i2, (o0) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, f5.q.class, Integer.TYPE).newInstance(Long.valueOf(j2), handler, qVar, 50));
            e5.k.f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused3) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating AV1 extension", e2);
        }
    }

    @Deprecated
    public i(Context context, @Nullable com.google.android.exoplayer2.drm.a<n3.j> aVar, int i, long j2) {
        this.a = context;
        this.c = i;
        this.d = j2;
        this.b = aVar;
        this.g = com.google.android.exoplayer2.mediacodec.b.a;
    }
}
