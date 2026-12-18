package da;

import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RxTimer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d0 {
    public jg.b a;

    /* JADX INFO: compiled from: RxTimer.java */
    public class a implements fg.r<Long> {
        public final /* synthetic */ b a;

        public void onComplete() {
        }

        public void onError(@NonNull Throwable th) {
        }

        public a(b bVar) {
            this.a = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(@NonNull Long l) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(l.longValue());
            }
        }

        public void onSubscribe(@NonNull jg.b bVar) {
            d0.this.a = bVar;
        }
    }

    /* JADX INFO: compiled from: RxTimer.java */
    public interface b {
        void a(long j);
    }

    public void b() {
        jg.b bVar = this.a;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.a.dispose();
    }

    public void c(long j, b bVar) {
        fg.k.interval(j, TimeUnit.MILLISECONDS).observeOn(ig.a.a()).subscribe(new a(bVar));
    }
}
