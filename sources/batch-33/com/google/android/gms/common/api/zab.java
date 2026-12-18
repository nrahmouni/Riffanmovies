package com.google.android.gms.common.api;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zab implements PendingResult.StatusListener {
    public final /* synthetic */ Batch zaa;

    public zab(Batch batch) {
        this.zaa = batch;
    }

    public final void onComplete(Status status) {
        synchronized (Batch.zab(this.zaa)) {
            if (this.zaa.isCanceled()) {
                return;
            }
            if (status.isCanceled()) {
                Batch.zad(this.zaa, true);
            } else if (!status.isSuccess()) {
                Batch.zac(this.zaa, true);
            }
            Batch batch = this.zaa;
            Batch.zae(batch, Batch.zaa(batch) - 1);
            Batch batch2 = this.zaa;
            if (Batch.zaa(batch2) == 0) {
                if (Batch.zah(batch2)) {
                    Batch.zaf(batch2);
                } else {
                    Status status2 = Batch.zag(batch2) ? new Status(13) : Status.RESULT_SUCCESS;
                    Batch batch3 = this.zaa;
                    batch3.setResult(new BatchResult(status2, Batch.zai(batch3)));
                }
            }
        }
    }
}
