package s1;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import kotlin.text.Regex;

/* JADX INFO: compiled from: SensitiveUserDataUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b {
    public static final b a = new b();

    public static final boolean g(View view) {
        if (g2.a.d(b.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            b bVar = a;
            return bVar.c((TextView) view) || bVar.a((TextView) view) || bVar.d((TextView) view) || bVar.f((TextView) view) || bVar.e((TextView) view) || bVar.b((TextView) view);
        } catch (Throwable th) {
            g2.a.b(th, b.class);
            return false;
        }
    }

    public final boolean a(TextView textView) {
        int i;
        if (g2.a.d(this)) {
            return false;
        }
        try {
            String strReplace = new Regex("\\s").replace(d.k(textView), kf.b.ANONYMOUS_REGION_ID);
            int length = strReplace.length();
            if (length >= 12 && length <= 19) {
                int i2 = length - 1;
                if (i2 >= 0) {
                    boolean z = false;
                    i = 0;
                    while (true) {
                        int i3 = i2 - 1;
                        char cCharAt = strReplace.charAt(i2);
                        if (!Character.isDigit(cCharAt)) {
                            return false;
                        }
                        int iE = fi.b.e(cCharAt);
                        if (z && (iE = iE * 2) > 9) {
                            iE = (iE % 10) + 1;
                        }
                        i += iE;
                        z = !z;
                        if (i3 < 0) {
                            break;
                        }
                        i2 = i3;
                    }
                } else {
                    i = 0;
                }
                if (i % 10 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean b(TextView textView) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            boolean z = true;
            if (textView.getInputType() == 32) {
                return true;
            }
            String strK = d.k(textView);
            if (strK == null) {
                return false;
            }
            if (strK.length() != 0) {
                z = false;
            }
            if (z) {
                return false;
            }
            return Patterns.EMAIL_ADDRESS.matcher(strK).matches();
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean c(TextView textView) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 128) {
                return true;
            }
            return textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean d(TextView textView) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            if (textView.getInputType() != 96) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean e(TextView textView) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            if (textView.getInputType() != 3) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final boolean f(TextView textView) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            if (textView.getInputType() != 112) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }
}
