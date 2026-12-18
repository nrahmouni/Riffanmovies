package io.bidmachine.rendering.measurer;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class CompositeVideoMeasurer extends BaseCompositeMeasurer<VideoMeasurer, View> implements VideoMeasurer {
    public CompositeVideoMeasurer(@NonNull List<VideoMeasurer> list) {
        super(list);
    }

    public void onMediaCompleted() {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaCompleted();
        }
    }

    public void onMediaFirstQuartile() {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaFirstQuartile();
        }
    }

    public void onMediaMidpoint() {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaMidpoint();
        }
    }

    public void onMediaPaused() {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaPaused();
        }
    }

    public void onMediaResumed() {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaResumed();
        }
    }

    public void onMediaSkipped() {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaSkipped();
        }
    }

    public void onMediaStarted(float f, float f2) {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaStarted(f, f2);
        }
    }

    public void onMediaThirdQuartile() {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaThirdQuartile();
        }
    }

    public void onMediaVolumeChanged(float f) {
        Iterator it = ((BaseCompositeMeasurer) this).measurerList.iterator();
        while (it.hasNext()) {
            ((VideoMeasurer) it.next()).onMediaVolumeChanged(f);
        }
    }
}
