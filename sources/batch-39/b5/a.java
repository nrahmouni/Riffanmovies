package b5;

import android.content.res.Resources;
import android.text.TextUtils;
import chuangyuan.ycj.videolibrary.R;
import com.google.android.exoplayer2.Format;
import e5.h0;
import e5.n;
import java.util.Locale;

/* JADX INFO: compiled from: DefaultTrackNameProvider.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a implements d {
    public final Resources a;

    public final String e(Format format) {
        String strJ = j(f(format), h(format));
        return TextUtils.isEmpty(strJ) ? d(format) : strJ;
    }

    public final String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.a.getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    public static int i(Format format) {
        int iH = n.h(format.i);
        if (iH != -1) {
            return iH;
        }
        if (n.k(format.f) != null) {
            return 2;
        }
        if (n.b(format.f) != null) {
            return 1;
        }
        if (format.n == -1 && format.o == -1) {
            return (format.v == -1 && format.w == -1) ? -1 : 1;
        }
        return 2;
    }

    public final String b(Format format) {
        int i = format.v;
        if (i == -1 || i < 1) {
            return "";
        }
        if (i == 1) {
            return this.a.getString(R.string.exo_track_mono);
        }
        if (i == 2) {
            return this.a.getString(R.string.exo_track_stereo);
        }
        if (i == 6 || i == 7) {
            return this.a.getString(R.string.exo_track_surround_5_point_1);
        }
        return i != 8 ? this.a.getString(R.string.exo_track_surround) : this.a.getString(R.string.exo_track_surround_7_point_1);
    }

    public final String c(Format format) {
        int i = format.e;
        return i == -1 ? "" : this.a.getString(R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    public final String d(Format format) {
        return TextUtils.isEmpty(format.b) ? "" : format.b;
    }

    public final String f(Format format) {
        String str = format.A;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        return (h0.a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayName();
    }

    public final String g(Format format) {
        int i = format.n;
        int i2 = format.o;
        return (i == -1 || i2 == -1) ? "" : this.a.getString(R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final String h(Format format) {
        String string = (format.d & 2) != 0 ? this.a.getString(R.string.exo_track_role_alternate) : "";
        if ((format.d & 4) != 0) {
            string = j(string, this.a.getString(R.string.exo_track_role_supplementary));
        }
        if ((format.d & 8) != 0) {
            string = j(string, this.a.getString(R.string.exo_track_role_commentary));
        }
        return (format.d & 1088) != 0 ? j(string, this.a.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    public a(Resources resources) {
        this.a = (Resources) e5.a.e(resources);
    }

    public String a(Format format) {
        String strE;
        int i = i(format);
        if (i == 2) {
            strE = j(h(format), g(format), c(format));
        } else if (i == 1) {
            strE = j(e(format), b(format), c(format));
        } else {
            strE = e(format);
        }
        if (strE.length() == 0) {
            return this.a.getString(R.string.exo_track_unknown);
        }
        return strE;
    }
}
