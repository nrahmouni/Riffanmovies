package android.text;

import android.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class PrecomputedText$Params {

    public /* synthetic */ class Builder {
        static {
            throw new NoClassDefFoundError();
        }

        public /* synthetic */ Builder(@NonNull TextPaint textPaint) {
        }

        @NonNull
        public native /* synthetic */ PrecomputedText$Params build();

        public native /* synthetic */ Builder setBreakStrategy(int i);

        public native /* synthetic */ Builder setHyphenationFrequency(int i);

        public native /* synthetic */ Builder setTextDirection(@NonNull TextDirectionHeuristic textDirectionHeuristic);
    }

    static {
        throw new NoClassDefFoundError();
    }

    public native /* synthetic */ int getBreakStrategy();

    public native /* synthetic */ int getHyphenationFrequency();

    @NonNull
    public native /* synthetic */ TextDirectionHeuristic getTextDirection();

    @NonNull
    public native /* synthetic */ TextPaint getTextPaint();
}
