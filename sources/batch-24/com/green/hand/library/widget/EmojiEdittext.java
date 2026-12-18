package com.green.hand.library.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.green.hand.library.R$styleable;
import w6.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class EmojiEdittext extends EditText {
    public View a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public TextWatcher f;

    public class a implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (EmojiEdittext.this.a != null) {
                EmojiEdittext.this.a.setEnabled(!editable.toString().isEmpty());
            }
            int selectionStart = EmojiEdittext.this.getSelectionStart();
            int selectionEnd = EmojiEdittext.this.getSelectionEnd();
            EmojiEdittext.this.removeTextChangedListener(this);
            EmojiEdittext.this.d();
            EmojiEdittext.this.setText(w6.a.f(editable.toString(), EmojiEdittext.this.getTextSize()), TextView.BufferType.SPANNABLE);
            EmojiEdittext.this.setSelection(selectionStart, selectionEnd);
            EmojiEdittext.this.addTextChangedListener(this);
        }
    }

    public EmojiEdittext(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = null;
        this.e = false;
        this.f = new a();
        c(attributeSet);
    }

    public void setEmojiconSize(int i) {
        this.b = i;
        d();
    }

    public void setUseSystemDefault(boolean z) {
        this.e = z;
    }

    public final void c(AttributeSet attributeSet) {
        this.b = (int) getTextSize();
        this.d = (int) getTextSize();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.Emojicon);
            this.b = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.Emojicon_emojiconSize, getTextSize());
            this.c = typedArrayObtainStyledAttributes.getInt(R$styleable.Emojicon_emojiconAlignment, 1);
            this.e = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Emojicon_emojiconUseSystemDefault, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        setText(getText());
        addTextChangedListener(this.f);
    }

    public final void d() {
        c.b(getContext(), getText(), this.b, this.c, this.d, this.e);
    }

    public EmojiEdittext(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = null;
        this.e = false;
        this.f = new a();
        c(attributeSet);
    }
}
