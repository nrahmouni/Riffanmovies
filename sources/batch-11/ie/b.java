package ie;

import io.bidmachine.media3.common.Metadata;
import io.bidmachine.media3.exoplayer.metadata.MetadataOutput;
import io.bidmachine.media3.exoplayer.offline.DownloadHelper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b implements MetadataOutput {
    public final void onMetadata(Metadata metadata) {
        DownloadHelper.g(metadata);
    }
}
