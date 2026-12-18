package sg.bigo.ads.common.g.b;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    public long a;
    public String b;
    public String c;
    public long d;
    public String e;
    public long f;
    public long g;

    public b(Cursor cursor) {
        this.a = -1L;
        this.a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.b = cursor.getString(cursor.getColumnIndex("event_id"));
        this.c = cursor.getString(cursor.getColumnIndex("event_info"));
        this.d = cursor.getLong(cursor.getColumnIndex("expired_ts"));
        this.e = cursor.getString(cursor.getColumnIndex("ext"));
        this.f = cursor.getLong(cursor.getColumnIndex("ctime"));
        this.g = cursor.getLong(cursor.getColumnIndex("mtime"));
    }

    public b(String str, String str2, long j2) {
        this.a = -1L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = "";
        this.f = jCurrentTimeMillis;
        this.g = jCurrentTimeMillis;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != b.class) {
            return false;
        }
        long j2 = this.a;
        return j2 >= 0 && j2 == ((b) obj).a;
    }

    @NonNull
    public String toString() {
        return "mId = " + this.a + ",mEventId = " + this.b + ",mExpiredTs = " + this.d + ",eventInfo = " + this.c;
    }
}
