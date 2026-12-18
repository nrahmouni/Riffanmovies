package a4;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: MetadataDecoderFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface b {
    public static final b a = new a();

    /* JADX INFO: compiled from: MetadataDecoderFactory.java */
    public class a implements b {
        @Override // a4.b
        public boolean a(Format format) {
            String str = format.i;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str);
        }

        @Override // a4.b
        public a4.a b(Format format) {
            String str = format.i;
            if (str != null) {
                switch (str) {
                    case "application/x-icy":
                        return new c4.a();
                    case "application/id3":
                        return new d4.b();
                    case "application/x-emsg":
                        return new b4.a();
                    case "application/x-scte35":
                        return new e4.a();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(Format format);

    a4.a b(Format format);
}
