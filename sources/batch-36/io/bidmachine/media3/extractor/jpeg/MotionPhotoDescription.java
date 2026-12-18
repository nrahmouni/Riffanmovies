package io.bidmachine.media3.extractor.jpeg;

import androidx.annotation.Nullable;
import io.bidmachine.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class MotionPhotoDescription {
    public final List<ContainerItem> items;
    public final long photoPresentationTimestampUs;

    public static final class ContainerItem {
        public final long length;
        public final String mime;
        public final long padding;
        public final String semantic;

        public ContainerItem(String str, String str2, long j2, long j4) {
            this.mime = str;
            this.semantic = str2;
            this.length = j2;
            this.padding = j4;
        }
    }

    @Nullable
    public MotionPhotoMetadata getMotionPhotoMetadata(long j2) {
        long j4;
        if (this.items.size() < 2) {
            return null;
        }
        long j5 = j2;
        long j6 = -1;
        long j9 = -1;
        long j10 = -1;
        long j11 = -1;
        boolean z = false;
        for (int size = this.items.size() - 1; size >= 0; size--) {
            ContainerItem containerItem = this.items.get(size);
            boolean zEquals = "video/mp4".equals(containerItem.mime) | z;
            if (size == 0) {
                j4 = j5 - containerItem.padding;
                j5 = 0;
            } else {
                long j12 = j5;
                j5 -= containerItem.length;
                j4 = j12;
            }
            if (!zEquals || j5 == j4) {
                z = zEquals;
            } else {
                j11 = j4 - j5;
                j10 = j5;
                z = false;
            }
            if (size == 0) {
                j6 = j5;
                j9 = j4;
            }
        }
        if (j10 == -1 || j11 == -1 || j6 == -1 || j9 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j6, j9, this.photoPresentationTimestampUs, j10, j11);
    }

    public MotionPhotoDescription(long j2, List<ContainerItem> list) {
        this.photoPresentationTimestampUs = j2;
        this.items = list;
    }
}
