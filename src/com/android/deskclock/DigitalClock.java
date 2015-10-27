package com.android.deskclock; 

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextClock;

public class DigitalClock extends TextClock {
    public DigitalClock(Context context) {
        this(context, null);
    }

    public DigitalClock(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }
 
    public DigitalClock(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
