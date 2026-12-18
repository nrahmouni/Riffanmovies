package io.bidmachine.rendering.view;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.core.view.k1;
import ih.h;
import ih.s;
import io.bidmachine.rendering.R;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.appintents.IntentUtilsKt;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class PrivacySheetDialog extends Dialog {
    public static final Companion Companion = new Companion(null);
    private static WeakReference c = new WeakReference(null);
    private final PrivacySheetParams a;
    private final h b;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PrivacySheetParams.ActionType.values().length];
            try {
                iArr[PrivacySheetParams.ActionType.REDIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrivacySheetParams.ActionType.COPY_TO_CLIPBOARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class a extends Lambda implements vh.a {
        public a() {
            super(0);
        }

        public final void a() {
            PrivacySheetDialog.this.dismiss();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return s.a;
        }
    }

    public static final class b extends Lambda implements vh.a {
        public final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final io.bidmachine.rendering.internal.view.privacy.b invoke() {
            return new io.bidmachine.rendering.internal.view.privacy.b(this.a);
        }
    }

    public static final class c extends Lambda implements vh.a {
        public final /* synthetic */ PrivacySheetParams.Action b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PrivacySheetParams.Action action) {
            super(0);
            this.b = action;
        }

        public final void a() {
            PrivacySheetDialog.this.a(this.b);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return s.a;
        }
    }

    private PrivacySheetDialog(Context context, PrivacySheetParams privacySheetParams) {
        super(context, R.style.Bm_BottomSheetDialog);
        this.a = privacySheetParams;
        this.b = kotlin.b.b(new b(context));
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
    }

    private final void a(Window window) {
        if (Build.VERSION.SDK_INT >= 30) {
            k1.a(window, false);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }

    private final Object b(String str) {
        try {
            Result.a aVar = Result.Companion;
            Context context = getContext();
            p.f(context, "context");
            return Result.constructor-impl(Boolean.valueOf(IntentUtilsKt.openUrl(context, str)));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    public static final PrivacySheetDialog show(Context context, PrivacySheetParams privacySheetParams) {
        return Companion.show(context, privacySheetParams);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        io.bidmachine.rendering.internal.view.privacy.b bVarA = a();
        bVarA.setOnCloseClickListener(new a());
        setContentView(bVarA);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
            a(window);
        }
        a(this.a);
    }

    public static final class Companion {
        private Companion() {
        }

        public final PrivacySheetDialog show(Context context, PrivacySheetParams privacySheetParams) {
            p.g(context, "context");
            p.g(privacySheetParams, "privacySheetParams");
            PrivacySheetDialog privacySheetDialog = (PrivacySheetDialog) PrivacySheetDialog.c.get();
            if (privacySheetDialog != null && privacySheetDialog.isShowing()) {
                if (p.b(privacySheetDialog.a, privacySheetParams)) {
                    return privacySheetDialog;
                }
                privacySheetDialog.dismiss();
            }
            PrivacySheetDialog privacySheetDialog2 = new PrivacySheetDialog(context, privacySheetParams, null);
            PrivacySheetDialog.c = new WeakReference(privacySheetDialog2);
            try {
                privacySheetDialog2.show();
            } catch (Throwable th) {
                o.b(th);
            }
            return privacySheetDialog2;
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public /* synthetic */ PrivacySheetDialog(Context context, PrivacySheetParams privacySheetParams, i iVar) {
        this(context, privacySheetParams);
    }

    private final Object a(String str) {
        try {
            Result.a aVar = Result.Companion;
            Context context = getContext();
            p.f(context, "context");
            ClipboardManager clipboardManager = UtilsKt.getClipboardManager(context);
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("", str));
            }
            return Result.constructor-impl(s.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    private final io.bidmachine.rendering.internal.view.privacy.b a() {
        return (io.bidmachine.rendering.internal.view.privacy.b) this.b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PrivacySheetParams.Action action) {
        String data = action.getData();
        int i = WhenMappings.$EnumSwitchMapping$0[action.getType().ordinal()];
        if (i == 1) {
            b(data);
        } else {
            if (i != 2) {
                return;
            }
            a(data);
        }
    }

    private final void a(PrivacySheetParams privacySheetParams) {
        io.bidmachine.rendering.internal.view.privacy.b bVarA = a();
        bVarA.a();
        bVarA.setTitle(privacySheetParams.getTitle());
        bVarA.setSubtitle(privacySheetParams.getSubtitle());
        for (PrivacySheetParams.Action action : privacySheetParams.getActions()) {
            Bitmap icon = action.getIcon();
            bVarA.a(action.getTitle(), icon != null ? new BitmapDrawable(bVarA.getResources(), icon) : null, new c(action));
        }
    }
}
