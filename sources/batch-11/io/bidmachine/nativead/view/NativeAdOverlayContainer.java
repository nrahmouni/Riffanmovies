package io.bidmachine.nativead.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import io.bidmachine.LabelData;
import io.bidmachine.PositionData;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.core.Utils;
import io.bidmachine.nativead.NativeData;
import io.bidmachine.rendering.view.PrivacySheetDialog;
import io.bidmachine.util.UtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import wh.p;

/* JADX INFO: compiled from: NativeAdOverlayContainer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NativeAdOverlayContainer extends FrameLayout {

    /* JADX INFO: compiled from: NativeAdOverlayContainer.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PositionData.values().length];
            try {
                iArr[PositionData.TopLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PositionData.TopRight.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PositionData.BottomLeft.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PositionData.BottomRight.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeAdOverlayContainer(Context context) {
        this(context, null, 0, 6, null);
        p.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeAdOverlayContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        p.g(context, "context");
    }

    public /* synthetic */ NativeAdOverlayContainer(Context context, AttributeSet attributeSet, int i, int i2, wh.i iVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("io.bidmachine", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdOverlayContainer(Context context, AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        p.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindNativeData$lambda$4$lambda$3(PrivacySheetData privacySheetData, View view) {
        p.g(privacySheetData, "$privacySheetData");
        p.g(view, "v");
        PrivacySheetDialog.Companion companion = PrivacySheetDialog.Companion;
        Context contextFindDialogContext = Utils.findDialogContext(view.getContext(), view);
        p.f(contextFindDialogContext, "findDialogContext(v.context, v)");
        companion.show(contextFindDialogContext, privacySheetData.getPrivacySheetParams());
    }

    private final ImageView buildLabelView(LabelData labelData, int i, int i2) {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(labelData.getImage());
        Context context = imageView.getContext();
        p.f(context, "context");
        int iDpToPx = UtilsKt.dpToPx(context, labelData.getWidthDp());
        Context context2 = imageView.getContext();
        p.f(context2, "context");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDpToPx, UtilsKt.dpToPx(context2, labelData.getHeightDp()));
        layoutParams.setMargins(i, 0, i2, 0);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public final void bindNativeData(NativeData nativeData) {
        int childCount;
        p.g(nativeData, "nativeData");
        removeAllViews();
        Context context = getContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LabelData adLabelData = nativeData.getAdLabelData();
        int i = 0;
        if (adLabelData != null) {
            PositionData positionData = adLabelData.getPositionData();
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(buildLabelView(adLabelData, 0, 0));
            linkedHashMap.put(positionData, linearLayout);
        }
        PrivacySheetData privacySheetData = nativeData.getPrivacySheetData();
        if (privacySheetData != null) {
            LabelData labelData = privacySheetData.getLabelData();
            PositionData positionData2 = labelData.getPositionData();
            LinearLayout linearLayout2 = (LinearLayout) linkedHashMap.get(positionData2);
            if (linearLayout2 == null) {
                linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
            }
            linkedHashMap.put(positionData2, linearLayout2);
            p.f(context, "context");
            int iDpToPx = UtilsKt.dpToPx(context, 5.0f);
            int childCount2 = linearLayout2.getChildCount();
            if (positionData2 == PositionData.TopLeft || positionData2 == PositionData.BottomLeft) {
                childCount = 0;
                if (childCount2 <= 0) {
                    iDpToPx = 0;
                }
            } else {
                childCount = linearLayout2.getChildCount();
                if (childCount2 > 0) {
                    iDpToPx = 0;
                    i = iDpToPx;
                } else {
                    iDpToPx = 0;
                }
            }
            ImageView imageViewBuildLabelView = buildLabelView(labelData, i, iDpToPx);
            linearLayout2.addView(imageViewBuildLabelView, childCount);
            imageViewBuildLabelView.setOnClickListener(new i(privacySheetData));
        }
        p.f(context, "context");
        int iDpToPx2 = UtilsKt.dpToPx(context, 8.0f);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PositionData positionData3 = (PositionData) entry.getKey();
            View view = (LinearLayout) entry.getValue();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(iDpToPx2, iDpToPx2, iDpToPx2, iDpToPx2);
            int i2 = WhenMappings.$EnumSwitchMapping$0[positionData3.ordinal()];
            if (i2 == 1) {
                layoutParams.gravity = 51;
            } else if (i2 == 2) {
                layoutParams.gravity = 53;
            } else if (i2 == 3) {
                layoutParams.gravity = 83;
            } else if (i2 == 4) {
                layoutParams.gravity = 85;
            }
            addView(view, layoutParams);
        }
    }
}
