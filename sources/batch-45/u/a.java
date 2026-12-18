package u;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.m;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import i4.l;
import i4.r;
import q.b;
import s.e;
import t.c;

/* JADX INFO: compiled from: WholeMediaSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a extends c {
    public static final /* synthetic */ int g = 0;

    public a(@NonNull Context context) {
        super(context);
    }

    public a(@NonNull Context context, @Nullable b bVar) {
        super(context, bVar);
    }

    public r f(@NonNull Uri uri) {
        int iH = e.h(uri);
        if (iH != 0) {
            if (iH != 1) {
                if (iH != 2) {
                    if (iH == 3) {
                        l.b bVarC = new l.b(b()).c(new o3.e());
                        String string = ((c) this).f;
                        if (string == null) {
                            string = uri.toString();
                        }
                        return bVarC.b(string).e(5).a(uri);
                    }
                    throw new IllegalStateException(":Unsupported type: " + iH);
                }
                return new HlsMediaSource.Factory(new n4.b(b())).b(true).d(5).c(new n4.c()).a(uri);
            }
            return new SsMediaSource.Factory(new com.google.android.exoplayer2.source.smoothstreaming.a.a(b()), new m(((c) this).a, null, b())).d(5).b(10000L).a(uri);
        }
        return new DashMediaSource.Factory(new com.google.android.exoplayer2.source.dash.c.a(b()), new m(((c) this).a, null, b())).e(5).b(10000L).a(uri);
    }
}
