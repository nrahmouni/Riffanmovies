package io.bidmachine.media3.ui;

import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class r0 implements Comparator {
    public final /* synthetic */ Comparator a;

    public /* synthetic */ r0(Comparator comparator) {
        this.a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return TrackSelectionView.a(this.a, (TrackSelectionView.c) obj, (TrackSelectionView.c) obj2);
    }
}
