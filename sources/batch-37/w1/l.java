package w1;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.UUID;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: SessionInfo.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l {
    public static final a g = new a(null);
    public final Long a;
    public Long b;
    public UUID c;
    public int d;
    public Long e;
    public n f;

    public l(Long l4, Long l6, UUID uuid) {
        p.g(uuid, "sessionId");
        this.a = l4;
        this.b = l6;
        this.c = uuid;
    }

    /* JADX INFO: compiled from: SessionInfo.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final void a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(t.l()).edit();
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
            editorEdit.apply();
            n.c.a();
        }

        public final l b() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(t.l());
            long j = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j2 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j == 0 || j2 == 0 || string == null) {
                return null;
            }
            l lVar = new l(Long.valueOf(j), Long.valueOf(j2), null, 4, null);
            lVar.d = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
            lVar.l(n.c.b());
            lVar.i(Long.valueOf(System.currentTimeMillis()));
            UUID uuidFromString = UUID.fromString(string);
            p.f(uuidFromString, "fromString(sessionIDStr)");
            lVar.j(uuidFromString);
            return lVar;
        }
    }

    public final Long b() {
        Long l4 = this.e;
        if (l4 == null) {
            return 0L;
        }
        return l4;
    }

    public final int c() {
        return this.d;
    }

    public final UUID d() {
        return this.c;
    }

    public final Long e() {
        return this.b;
    }

    public final long f() {
        Long l4;
        if (this.a == null || (l4 = this.b) == null) {
            return 0L;
        }
        if (l4 != null) {
            return l4.longValue() - this.a.longValue();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final n g() {
        return this.f;
    }

    public final void h() {
        this.d++;
    }

    public final void i(Long l4) {
        this.e = l4;
    }

    public final void j(UUID uuid) {
        p.g(uuid, "<set-?>");
        this.c = uuid;
    }

    public final void k(Long l4) {
        this.b = l4;
    }

    public final void l(n nVar) {
        this.f = nVar;
    }

    public final void m() {
        long jLongValue;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(t.l()).edit();
        Long l4 = this.a;
        long jLongValue2 = 0;
        if (l4 == null) {
            jLongValue = 0;
        } else {
            jLongValue = l4.longValue();
        }
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", jLongValue);
        Long l6 = this.b;
        if (l6 != null) {
            jLongValue2 = l6.longValue();
        }
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", jLongValue2);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.d);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.c.toString());
        editorEdit.apply();
        n nVar = this.f;
        if (nVar != null && nVar != null) {
            nVar.a();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ l(Long l4, Long l6, UUID uuid, int i, wh.i iVar) {
        if ((i & 4) != 0) {
            uuid = UUID.randomUUID();
            p.f(uuid, "randomUUID()");
        }
        this(l4, l6, uuid);
    }
}
