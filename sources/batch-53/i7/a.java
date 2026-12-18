package i7;

import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_TextViewTextChangeEvent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends c {
    public final TextView a;
    public final CharSequence b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f147e;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a.equals(cVar.f()) && this.b.equals(cVar.e()) && this.c == cVar.d() && this.f146d == cVar.a() && this.f147e == cVar.b();
    }

    @Override // i7.c
    public int a() {
        return this.f146d;
    }

    @Override // i7.c
    public int b() {
        return this.f147e;
    }

    @Override // i7.c
    public int d() {
        return this.c;
    }

    @Override // i7.c
    @NonNull
    public CharSequence e() {
        return this.b;
    }

    @Override // i7.c
    @NonNull
    public TextView f() {
        return this.a;
    }

    public int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.f146d) * 1000003) ^ this.f147e;
    }

    public String toString() {
        return "TextViewTextChangeEvent{view=" + this.a + ", text=" + ((Object) this.b) + ", start=" + this.c + ", before=" + this.f146d + ", count=" + this.f147e + "}";
    }

    public a(TextView textView, CharSequence charSequence, int i, int i2, int i3) {
        if (textView != null) {
            this.a = textView;
            if (charSequence != null) {
                this.b = charSequence;
                this.c = i;
                this.f146d = i2;
                this.f147e = i3;
                return;
            }
            throw new NullPointerException("Null text");
        }
        throw new NullPointerException("Null view");
    }
}
