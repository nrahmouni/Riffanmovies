package af;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.ExtractorInput;
import io.bidmachine.media3.extractor.ForwardingExtractorInput;

/* JADX INFO: compiled from: StartOffsetExtractorInput.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b extends ForwardingExtractorInput {
    private final long startOffset;

    public <E extends Throwable> void setRetryPosition(long j2, E e) throws Throwable {
        super.setRetryPosition(j2 + this.startOffset, e);
    }

    public b(ExtractorInput extractorInput, long j2) {
        boolean z;
        super(extractorInput);
        if (extractorInput.getPosition() >= j2) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        this.startOffset = j2;
    }

    public long getLength() {
        return super.getLength() - this.startOffset;
    }

    public long getPeekPosition() {
        return super.getPeekPosition() - this.startOffset;
    }

    public long getPosition() {
        return super.getPosition() - this.startOffset;
    }
}
