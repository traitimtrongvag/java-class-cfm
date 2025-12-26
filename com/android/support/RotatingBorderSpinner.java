package com.android.support;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.view.View;
public class RotatingBorderSpinner extends View {
    private static final int NUM_SEGMENTS = 60;
    private static final int ROTATION_SPEED = 12;
    private static final float SEGMENT_LENGTH = 10.0f;
    private static final float SPINNER_WIDTH = 3.5f;
    private Handler handler;
    private float rotationAngle;
    private Runnable rotationRunnable;
    private Paint spinnerPaint;
    private int viewHeight;
    private int viewWidth;

    public RotatingBorderSpinner(Context context) {
        super(context);
        this.rotationAngle = 0.0f;
        init();
    }

    private void init() {
        Paint paint = new Paint(1);
        this.spinnerPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.spinnerPaint.setStrokeWidth(3.5f);
        this.spinnerPaint.setStrokeCap(Paint.Cap.ROUND);
        this.handler = new Handler();
        this.rotationRunnable = new Runnable(this) {
            private final RotatingBorderSpinner this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void run() {
                this.this$0.rotationAngle += 5.0f;
                if (this.this$0.rotationAngle >= 360.0f) {
                    this.this$0.rotationAngle = 0.0f;
                }
                this.this$0.invalidate();
                this.this$0.handler.postDelayed(this, 12);
            }
        };
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.viewWidth = i;
        this.viewHeight = i2;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        startRotation();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopRotation();
    }

    public void startRotation() {
        Runnable runnable;
        Handler handler = this.handler;
        if (handler == null || (runnable = this.rotationRunnable) == null) {
            return;
        }
        handler.post(runnable);
    }

    public void stopRotation() {
        Runnable runnable;
        Handler handler = this.handler;
        if (handler == null || (runnable = this.rotationRunnable) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        int i2 = this.viewWidth;
        if (i2 == 0 || (i = this.viewHeight) == 0) {
            return;
        }
        float min = (Math.min(i2, i) / 2.0f) - 15.0f;
        canvas.save();
        canvas.translate(i2 / 2.0f, i / 2.0f);
        canvas.rotate(this.rotationAngle);
        for (int i3 = 0; i3 < 60; i3++) {
            float f = i3;
            float f2 = 6.0f * f;
            this.spinnerPaint.setColor(adjustBrightness(interpolateColor(Color.parseColor("#00D9FF"), Color.parseColor("#6B5CF5"), f / 60), (((float) ((Math.sin((((this.rotationAngle + (f2 * 2)) % 360.0f) / 360.0f) * 3.141592653589793d * 2) * 0.5d) + 0.5d)) * 0.6f) + 0.4f));
            double d = min - 5.0f;
            double radians = (float) Math.toRadians(f2);
            double d2 = 5.0f + min;
            canvas.drawLine((float) (Math.cos(radians) * d), (float) (d * Math.sin(radians)), (float) (Math.cos(radians) * d2), (float) (d2 * Math.sin(radians)), this.spinnerPaint);
        }
        canvas.restore();
    }

    private int interpolateColor(int i, int i2, float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        int red = Color.red(i);
        int green = Color.green(i);
        int blue = Color.blue(i);
        return Color.rgb((int) (red + ((Color.red(i2) - red) * max)), (int) (green + ((Color.green(i2) - green) * max)), (int) (blue + ((Color.blue(i2) - blue) * max)));
    }

    private int adjustBrightness(int i, float f) {
        return Color.rgb(Math.max(0, Math.min(255, (int) (Color.red(i) * f))), Math.max(0, Math.min(255, (int) (Color.green(i) * f))), Math.max(0, Math.min(255, (int) (Color.blue(i) * f))));
    }
}
