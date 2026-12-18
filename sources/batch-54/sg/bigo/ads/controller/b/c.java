package sg.bigo.ads.controller.b;

import android.os.Parcel;
import androidx.annotation.NonNull;
import org.json.JSONObject;
import sg.bigo.ads.common.n;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c implements sg.bigo.ads.api.a.d {
    private static final int[][] n = {new int[]{1, 2}, new int[]{3, 4}};
    public int h;
    public int a = 0;
    public String b = "";
    public String c = "";
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;

    @NonNull
    public final a i = new a(3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final a f69j = new a(4);

    @NonNull
    public final a k = new a(12);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final a f70l = new a(1);

    @NonNull
    public final a m = new a(20);

    public class a implements sg.bigo.ads.common.f {
        public int a = 0;
        public int b = 20;
        public int c = 5;
        private int e;

        public a(int i) {
            this.e = i;
        }

        public final void a(@NonNull Parcel parcel) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.e);
            parcel.writeInt(this.c);
        }

        public final void a(JSONObject jSONObject) {
            String str;
            int i = this.e;
            if (i == 1) {
                this.a = jSONObject.optInt("nat_load_fail_fill", 0);
                this.c = jSONObject.optInt("nat_time_for_check_process", 5);
                str = "nat_min_video_loading_pro";
            } else if (i == 12) {
                this.a = jSONObject.optInt("spl_load_fail_fill", 0);
                this.c = jSONObject.optInt("spl_time_for_check_process", 5);
                str = "spl_min_video_loading_pro";
            } else if (i == 20) {
                this.a = jSONObject.optInt("pop_load_fail_fill", 0);
                this.c = jSONObject.optInt("pop_time_for_check_process", 5);
                this.b = jSONObject.optInt("pop_min_video_loading_pro", 20);
                return;
            } else if (i == 3) {
                this.a = jSONObject.optInt("int_load_fail_fill", 0);
                this.c = jSONObject.optInt("int_time_for_check_process", 5);
                str = "int_min_video_loading_pro";
            } else {
                if (i != 4) {
                    return;
                }
                this.a = jSONObject.optInt("rew_load_fail_fill", 0);
                this.c = jSONObject.optInt("rew_time_for_check_process", 5);
                str = "rew_min_video_loading_pro";
            }
            this.b = jSONObject.optInt(str, 20);
        }

        public final void b(@NonNull Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.e = parcel.readInt();
            this.c = parcel.readInt();
        }
    }

    public final int a() {
        return this.a;
    }

    public final int a(int i) {
        if (i == 1) {
            return this.g;
        }
        if (i == 12) {
            return this.f;
        }
        if (i == 20) {
            return this.h;
        }
        if (i == 3) {
            return this.d;
        }
        if (i != 4) {
            return 0;
        }
        return this.e;
    }

    public final void a(@NonNull Parcel parcel) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        n.a(parcel, this.i);
        n.a(parcel, this.f69j);
        n.a(parcel, this.k);
        n.a(parcel, this.f70l);
        parcel.writeInt(this.h);
        n.a(parcel, this.m);
    }

    public final boolean a(String str, int i) {
        int i2 = !q.a((CharSequence) this.b) ? 1 : 0;
        int i3 = !q.a((CharSequence) this.c) ? 1 : 0;
        if (a(i) > 0) {
            int i4 = n[i2][i3];
            if (i4 != 1) {
                if (i4 != 2) {
                    return i4 == 3 && q.a(this.b.split(","), str);
                }
                if (!q.a(this.c.split(","), str)) {
                }
            }
            return true;
        }
        return false;
    }

    public final int b(int i) {
        a aVar;
        if (i == 1) {
            aVar = this.f70l;
        } else if (i == 12) {
            aVar = this.k;
        } else if (i == 20) {
            aVar = this.m;
        } else if (i == 3) {
            aVar = this.i;
        } else {
            if (i != 4) {
                return 5;
            }
            aVar = this.f69j;
        }
        return aVar.c;
    }

    public final void b(@NonNull Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        n.b(parcel, this.i);
        n.b(parcel, this.f69j);
        n.b(parcel, this.k);
        n.b(parcel, this.f70l);
        this.h = parcel.readInt();
        n.b(parcel, this.m);
    }

    public final boolean c(int i) {
        if (i == 1) {
            return this.f70l.a == 1;
        }
        if (i == 12) {
            return this.k.a == 1;
        }
        if (i == 20) {
            return this.m.a == 1;
        }
        if (i != 3) {
            return i == 4 && this.f69j.a == 1;
        }
        return this.i.a == 1;
    }

    public final int d(int i) {
        a aVar;
        if (i == 1) {
            aVar = this.f70l;
        } else if (i == 12) {
            aVar = this.k;
        } else if (i == 20) {
            aVar = this.m;
        } else if (i == 3) {
            aVar = this.i;
        } else {
            if (i != 4) {
                return 20;
            }
            aVar = this.f69j;
        }
        return aVar.b;
    }
}
