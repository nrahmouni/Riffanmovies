package r4;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: SubtitleDecoderFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface g {
    public static final g a = new a();

    /* JADX INFO: compiled from: SubtitleDecoderFactory.java */
    public class a implements g {
        @Override // r4.g
        public boolean a(Format format) {
            String str = format.i;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str);
        }

        @Override // r4.g
        public f b(Format format) {
            String str = format.i;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new t4.a(format.k);
                    case "application/pgs":
                        return new u4.a();
                    case "application/x-mp4-vtt":
                        return new z4.b();
                    case "text/vtt":
                        return new z4.g();
                    case "application/x-quicktime-tx3g":
                        return new y4.a(format.k);
                    case "text/x-ssa":
                        return new v4.a(format.k);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new s4.a(str, format.B);
                    case "application/cea-708":
                        return new s4.c(format.B, format.k);
                    case "application/x-subrip":
                        return new w4.a();
                    case "application/ttml+xml":
                        return new x4.a();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(Format format);

    f b(Format format);
}
