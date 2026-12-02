package nu.annat.andchart.options;

import android.graphics.Color;
import android.graphics.Typeface;

public class AxisOptions {

    private float textSize = 122;
    private Typeface typeface;
    private int textColor = Color.BLACK;

    public float getTextSize() {
        return textSize;
    }

    public AxisOptions setTextSize(float textSize) {
        this.textSize = textSize;
        return this;
    }

    public Typeface getTypeface() {
        return typeface;
    }

    public AxisOptions setTypeface(Typeface typeface) {
        this.typeface = typeface;
        return this;
    }

    public int getTextColor() {
        return textColor;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }
}
