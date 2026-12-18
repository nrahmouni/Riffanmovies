package io.bidmachine.rendering.measurer;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.rendering.measurer.Measurer;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.utils.CountDownPostback;
import io.bidmachine.rendering.utils.Utils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import zf.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class BaseCompositeMeasurer<MeasurerType extends Measurer<ViewType>, ViewType extends View> implements Measurer<ViewType> {

    @NonNull
    public final List<MeasurerType> measurerList;

    public BaseCompositeMeasurer(@NonNull List<MeasurerType> list) {
        this.measurerList = new CopyOnWriteArrayList(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Handler handler, Runnable runnable) {
        this.measurerList.clear();
        handler.post(runnable);
    }

    public void destroy(@Nullable Runnable runnable) {
        CountDownPostback countDownPostback = runnable != null ? new CountDownPostback(this.measurerList.size(), new a(this, Utils.createHandlerWithMyOrMainLooper(), runnable)) : null;
        Iterator<MeasurerType> it = this.measurerList.iterator();
        while (it.hasNext()) {
            it.next().destroy(countDownPostback);
        }
    }

    public void onClicked() {
        Iterator<MeasurerType> it = this.measurerList.iterator();
        while (it.hasNext()) {
            it.next().onClicked();
        }
    }

    public void onError(@NonNull Error error) {
        Iterator<MeasurerType> it = this.measurerList.iterator();
        while (it.hasNext()) {
            it.next().onError(error);
        }
    }

    public void onShown() {
        Iterator<MeasurerType> it = this.measurerList.iterator();
        while (it.hasNext()) {
            it.next().onShown();
        }
    }

    public void onViewAddedToContainer(@NonNull ViewType viewtype, @NonNull ViewGroup viewGroup) {
        Iterator<MeasurerType> it = this.measurerList.iterator();
        while (it.hasNext()) {
            it.next().onViewAddedToContainer(viewtype, viewGroup);
        }
    }

    public void onViewCreated(@NonNull ViewType viewtype) {
        Iterator<MeasurerType> it = this.measurerList.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated(viewtype);
        }
    }

    public void onViewReady(@NonNull ViewType viewtype) {
        Iterator<MeasurerType> it = this.measurerList.iterator();
        while (it.hasNext()) {
            it.next().onViewReady(viewtype);
        }
    }
}
