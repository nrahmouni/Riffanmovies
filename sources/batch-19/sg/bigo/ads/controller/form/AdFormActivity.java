package sg.bigo.ads.controller.form;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.Map;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.c;
import sg.bigo.ads.api.a.e;
import sg.bigo.ads.common.form.a;
import sg.bigo.ads.common.form.render.b;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.s;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.controller.landing.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class AdFormActivity extends Activity implements b.a {

    @Nullable
    private c<?, ?> a;
    private int b;
    private int c;
    private boolean d;
    private int e;
    private Map<String, Object> f;
    private sg.bigo.ads.common.form.c g;

    @NonNull
    public static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) AdFormActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    public final void a() {
        this.d = true;
        c<?, ?> cVar = this.a;
        if (cVar != null) {
            cVar.i = true;
        }
    }

    public final void a(String str) {
        if (q.a(str)) {
            return;
        }
        d.a(this, str, this.a);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if ((currentFocus instanceof EditText) && !u.a(currentFocus, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentFocus.clearFocus();
                try {
                    ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
                } catch (Throwable unused) {
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.d) {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:72:0x013d */
    @Override // android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        Throwable th;
        sg.bigo.ads.api.core.c cVar;
        c<?, ?> cVar2;
        Locale locale;
        super.onCreate(bundle);
        try {
            this.b = getIntent().getIntExtra("ad_identifier", -1);
            this.e = getIntent().getIntExtra("open_form_time", 0);
            c<?, ?> cVarB = d.b(this.b);
            this.a = cVarB;
            if (cVarB == null) {
                finish();
                return;
            }
            int iHashCode = cVarB.f().hashCode();
            this.c = iHashCode;
            this.f = a.a(iHashCode);
            setContentView(R.layout.bigo_ad_activity_form);
            Window window = getWindow();
            if (window != null) {
                s.a(window);
            }
            View viewFindViewById = findViewById(R.id.bigo_ad_btn_close);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.controller.form.AdFormActivity.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AdFormActivity.this.finish();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.inter_main);
            if (frameLayout == null || (cVar2 = this.a) == null) {
                return;
            }
            e eVarF = cVar2.f().f();
            String strE = eVarF.e();
            a.a = strE;
            switch (strE) {
                case "ar":
                    locale = new Locale("ar", "");
                    break;
                case "es":
                    locale = new Locale("es", "");
                    break;
                case "fa":
                    locale = new Locale("fa", "");
                    break;
                case "he":
                    locale = new Locale("he", "");
                    break;
                case "hi":
                    locale = new Locale("hi", "");
                    break;
                case "id":
                    locale = new Locale("id", "");
                    break;
                case "ms":
                    locale = new Locale("ms", "");
                    break;
                case "pt":
                    locale = new Locale("pt", "");
                    break;
                case "ru":
                    locale = new Locale("ru", "");
                    break;
                case "tr":
                    locale = new Locale("tr", "");
                    break;
                case "th":
                    locale = new Locale("th", "");
                    break;
                case "uz":
                    locale = new Locale("uz", "");
                    break;
                case "vi":
                    locale = new Locale("vi", "");
                    break;
                case "de":
                    locale = Locale.GERMAN;
                    break;
                case "ja":
                    locale = Locale.JAPANESE;
                    break;
                case "ko":
                    locale = Locale.KOREAN;
                    break;
                case "fr":
                    locale = Locale.FRENCH;
                    break;
                default:
                    locale = Locale.ENGLISH;
                    break;
            }
            a.b = locale;
            boolean z = this.a.i;
            this.d = z;
            sg.bigo.ads.common.form.c cVarA = sg.bigo.ads.common.form.c.a(this, eVarF, this.f, z, this.e, this.c, this);
            this.g = cVarA;
            cVar = null;
            try {
                u.a(cVarA.b, frameLayout, null, -1);
                this.g.c.c();
            } catch (Throwable th2) {
                th = th2;
                c<?, ?> cVar3 = this.a;
                sg.bigo.ads.core.d.b.a(cVar3 != null ? cVar3.f() : cVar, 3000, 10221, Log.getStackTraceString(th));
                finish();
            }
        } catch (Throwable th3) {
            th = th3;
            cVar = null;
        }
    }

    @Override // android.app.Activity
    @CallSuper
    public void onDestroy() {
        sg.bigo.ads.common.form.c cVar;
        b bVar;
        super.onDestroy();
        try {
            if (this.a != null && (cVar = this.g) != null && (bVar = cVar.a) != null) {
                Map mapA = a.a(bVar.b, bVar.c.b(), bVar.c.a());
                boolean z = this.d;
                if (!z) {
                    a.a(this.c, mapA);
                } else if (z) {
                    a.a(this.c, 3);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
