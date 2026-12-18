package m4;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: DashManifest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b implements f4.d<b> {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    @Nullable
    public final m i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Uri f38j;

    @Nullable
    public final g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List<f> f39l;

    public b(long j2, long j4, long j5, boolean z, long j6, long j8, long j10, long j11, @Nullable g gVar, @Nullable m mVar, @Nullable Uri uri, List<f> list) {
        this.a = j2;
        this.b = j4;
        this.c = j5;
        this.d = z;
        this.e = j6;
        this.f = j8;
        this.g = j10;
        this.h = j11;
        this.k = gVar;
        this.i = mVar;
        this.f38j = uri;
        this.f39l = list == null ? Collections.emptyList() : list;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final b copy(List<StreamKey> list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            if (i >= d()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).a != i) {
                long jE = e(i);
                if (jE != -9223372036854775807L) {
                    j2 += jE;
                }
            } else {
                f fVarC = c(i);
                arrayList.add(new f(fVarC.a, fVarC.b - j2, b(fVarC.c, linkedList), fVarC.d));
            }
            i++;
        }
        long j4 = this.b;
        return new b(this.a, j4 != -9223372036854775807L ? j4 - j2 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.f38j, arrayList);
    }

    public final f c(int i) {
        return this.f39l.get(i);
    }

    public final int d() {
        return this.f39l.size();
    }

    public final long e(int i) {
        if (i != this.f39l.size() - 1) {
            return this.f39l.get(i + 1).b - this.f39l.get(i).b;
        }
        long j2 = this.b;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j2 - this.f39l.get(i).b;
    }

    public static ArrayList<a> b(List<a> list, LinkedList<StreamKey> linkedList) {
        StreamKey streamKeyPoll = linkedList.poll();
        int i = streamKeyPoll.a;
        ArrayList<a> arrayList = new ArrayList<>();
        do {
            int i2 = streamKeyPoll.b;
            a aVar = list.get(i2);
            List<i> list2 = aVar.c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(streamKeyPoll.c));
                streamKeyPoll = linkedList.poll();
                if (streamKeyPoll.a != i) {
                    break;
                }
            } while (streamKeyPoll.b == i2);
            arrayList.add(new a(aVar.a, aVar.b, arrayList2, aVar.d, aVar.e, aVar.f));
        } while (streamKeyPoll.a == i);
        linkedList.addFirst(streamKeyPoll);
        return arrayList;
    }

    public final long f(int i) {
        return j3.j.a(e(i));
    }
}
