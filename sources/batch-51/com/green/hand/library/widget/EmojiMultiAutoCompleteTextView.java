package com.green.hand.library.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import com.green.hand.library.R;
import w6.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EmojiMultiAutoCompleteTextView extends AppCompatMultiAutoCompleteTextView {
    public int a;
    public int b;
    public int c;
    public boolean d;

    public EmojiMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        a(attributeSet);
    }

    public void setEmojiconSize(int i) {
        this.a = i;
        b();
    }

    public void setUseSystemDefault(boolean z) {
        this.d = z;
    }

    public final void a(AttributeSet attributeSet) {
        this.a = (int) getTextSize();
        this.c = (int) getTextSize();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.Emojicon);
            this.a = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.Emojicon_emojiconSize, getTextSize());
            this.b = typedArrayObtainStyledAttributes.getInt(R.styleable.Emojicon_emojiconAlignment, 1);
            this.d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.Emojicon_emojiconUseSystemDefault, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        setText(getText());
    }

    public final void b() {
        c.b(getContext(), getText(), this.a, this.b, this.c, this.d);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        b();
    }

    public EmojiMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = false;
        a(attributeSet);
    }
}
