package e8;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import c8.s;
import c8.t;
import c8.u;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: IBridgeMediaLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a {
    public static final String c = "a";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uri f94d = MediaStore.Files.getContentUri("external");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f95e = {"_id", "_data", "mime_type", "width", "height", "duration", "_size", "bucket_display_name", "_display_name", "bucket_id", "date_added", "orientation"};
    public static final String[] f = {"_id", "_data", "mime_type", "width", "height", "duration", "_size", "bucket_display_name", "_display_name", "bucket_id", "date_added", "orientation", "COUNT(*) AS count"};
    public Context a;
    public PictureSelectionConfig b;

    public abstract void f(t<LocalMediaFolder> tVar);

    public abstract void g(s<LocalMediaFolder> sVar);

    public abstract void h(long j, int i, int i2, u<LocalMedia> uVar);

    public PictureSelectionConfig a() {
        return this.b;
    }

    public void e(Context context, PictureSelectionConfig pictureSelectionConfig) {
        this.a = context;
        this.b = pictureSelectionConfig;
    }

    public Context getContext() {
        return this.a;
    }

    public String b() {
        long j;
        if (a().q == 0) {
            j = TimestampAdjuster.MODE_NO_OFFSET;
        } else {
            j = a().q;
        }
        return String.format(Locale.CHINA, "%d <%s duration and duration <= %d", Long.valueOf(Math.max(0L, a().r)), "=", Long.valueOf(j));
    }

    public String c() {
        long j;
        if (a().x == 0) {
            j = TimestampAdjuster.MODE_NO_OFFSET;
        } else {
            j = a().x;
        }
        return String.format(Locale.CHINA, "%d <%s _size and _size <= %d", Long.valueOf(Math.max(0L, a().y)), "=", Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007d */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 */
    public String d() {
        String str;
        HashSet<String> hashSet = new HashSet(a().Q);
        StringBuilder sb = new StringBuilder();
        int i = -1;
        for (String str2 : hashSet) {
            if (!TextUtils.isEmpty(str2)) {
                if (a().a == x7.e.d()) {
                    if (!str2.startsWith(MimeTypes.BASE_TYPE_IMAGE) && !str2.startsWith(MimeTypes.BASE_TYPE_AUDIO)) {
                        i++;
                        if (i == 0) {
                            str = " AND ";
                        } else {
                            str = " OR ";
                        }
                        sb.append(str);
                        sb.append("mime_type");
                        sb.append("='");
                        sb.append(str2);
                        sb.append("'");
                    }
                } else if (a().a == x7.e.c()) {
                    if (!str2.startsWith(MimeTypes.BASE_TYPE_AUDIO) && !str2.startsWith(MimeTypes.BASE_TYPE_VIDEO)) {
                        i++;
                        if (i == 0) {
                            str = " AND ";
                        } else {
                            str = " OR ";
                        }
                        sb.append(str);
                        sb.append("mime_type");
                        sb.append("='");
                        sb.append(str2);
                        sb.append("'");
                    }
                } else if (a().a != x7.e.b() || (!str2.startsWith(MimeTypes.BASE_TYPE_VIDEO) && !str2.startsWith(MimeTypes.BASE_TYPE_IMAGE))) {
                    i++;
                    if (i == 0) {
                        str = " AND ";
                    } else {
                        str = " OR ";
                    }
                    sb.append(str);
                    sb.append("mime_type");
                    sb.append("='");
                    sb.append(str2);
                    sb.append("'");
                }
            }
        }
        if (a().a != x7.e.d() && !a().E && !hashSet.contains(x7.d.q())) {
            sb.append(" AND (mime_type!='image/gif')");
        }
        return sb.toString();
    }
}
