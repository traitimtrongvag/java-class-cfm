package com.android.support;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public class LoginBackgroundView extends View {
    private Paint bracketPaint;
    private Paint cyanGlowPaint;
    private Paint glowPaint;
    private Paint goldPaint;
    private Paint gridPaint;
    private int viewHeight;
    private int viewWidth;

    public LoginBackgroundView(Context context) {
        super(context);
        init();
    }

    private void init() {
        Paint paint = new Paint(1);
        this.gridPaint = paint;
        paint.setColor(Color.parseColor("#00D9FF"));
        this.gridPaint.setStyle(Paint.Style.STROKE);
        this.gridPaint.setStrokeWidth(1.5f);
        this.gridPaint.setAlpha(150);
        Paint paint2 = new Paint(1);
        this.glowPaint = paint2;
        paint2.setColor(Color.parseColor("#00D9FF"));
        this.glowPaint.setStyle(Paint.Style.STROKE);
        this.glowPaint.setStrokeWidth(2.5f);
        this.glowPaint.setAlpha(180);
        Paint paint3 = new Paint(1);
        this.goldPaint = paint3;
        paint3.setColor(Color.parseColor("#D4AF37"));
        this.goldPaint.setStyle(Paint.Style.STROKE);
        this.goldPaint.setStrokeWidth(3.0f);
        this.goldPaint.setAlpha(200);
        Paint paint4 = new Paint(1);
        this.bracketPaint = paint4;
        paint4.setColor(Color.parseColor("#333333"));
        this.bracketPaint.setStyle(Paint.Style.STROKE);
        this.bracketPaint.setStrokeWidth(4.0f);
        this.bracketPaint.setAlpha(255);
        Paint paint5 = new Paint(1);
        this.cyanGlowPaint = paint5;
        paint5.setColor(Color.parseColor("#00D9FF"));
        this.cyanGlowPaint.setStyle(Paint.Style.FILL);
        this.cyanGlowPaint.setAlpha(220);
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.viewWidth = i;
        this.viewHeight = i2;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#0A0A1A"));
        float f = 0;
        canvas.drawRect(f, f, this.viewWidth, this.viewHeight, paint);
        drawGridPattern(canvas);
        drawFuturisticFrame(canvas);
    }

    private void drawFuturisticFrame(Canvas canvas) {
        drawTopBorder(canvas, 10.0f, 5.0f, 18.0f, 55.0f, 70.0f);
        drawBottomBorder(canvas, 10.0f, 5.0f, 18.0f, 55.0f, 70.0f);
        drawSideConnectingLines(canvas, 10.0f, 18.0f);
    }

    private void drawTopBorder(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float f6 = this.viewWidth / 2.0f;
        float f7 = f + f3;
        drawBracket(canvas, f7, f, f3, f2, true);
        drawCoil(canvas, f7 + f3, f, f4, f2, true);
        float f8 = f5 / 2.0f;
        float f9 = f6 + f8;
        RectF rectF = new RectF(f6 - f8, f, f9, f + f2);
        float f10 = 4;
        canvas.drawRoundRect(rectF, f10, f10, this.cyanGlowPaint);
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#00D9FF"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        paint.setAlpha(150);
        canvas.drawRoundRect(rectF, f10, f10, paint);
        drawCoil(canvas, f9, f, f4, f2, false);
        drawBracket(canvas, (this.viewWidth - f) - (2 * f3), f, f3, f2, false);
    }

    private void drawBottomBorder(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float f6 = (this.viewHeight - f) - f2;
        float f7 = this.viewWidth / 2.0f;
        float f8 = f + f3;
        drawBracket(canvas, f8, f6, f3, f2, true);
        drawCoil(canvas, f8 + f3, f6, f4, f2, true);
        float f9 = f5 / 2.0f;
        float f10 = f7 + f9;
        RectF rectF = new RectF(f7 - f9, f6, f10, f6 + f2);
        float f11 = 4;
        canvas.drawRoundRect(rectF, f11, f11, this.cyanGlowPaint);
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#00D9FF"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        paint.setAlpha(150);
        canvas.drawRoundRect(rectF, f11, f11, paint);
        drawCoil(canvas, f10, f6, f4, f2, false);
        drawBracket(canvas, (this.viewWidth - f) - (2 * f3), f6, f3, f2, false);
    }

    private void drawBracket(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        Path path = new Path();
        if (z) {
            path.moveTo(f, f2);
            float f5 = f + f3;
            path.lineTo(f5, f2);
            float f6 = f4 + f2;
            path.lineTo(f5, f6);
            path.lineTo(f, f6);
            path.lineTo(f, f2 + f3);
        } else {
            float f7 = f + f3;
            path.moveTo(f7, f2);
            path.lineTo(f, f2);
            float f8 = f4 + f2;
            path.lineTo(f, f8);
            path.lineTo(f7, f8);
            path.lineTo(f7, f2 + f3);
        }
        canvas.drawPath(path, this.bracketPaint);
    }

    private void drawCoil(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        float f5 = f4 / 11;
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#D4AF37"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(0.8f);
        paint.setAlpha(240);
        float f6 = f3 / 18;
        int i = 0;
        while (i < 10) {
            i++;
            float f7 = f2 + (i * f5);
            Path path = new Path();
            path.moveTo(f, f7);
            int i2 = 0;
            while (i2 < 18) {
                int i3 = i2 + 1;
                float f8 = (i3 * f6) + f;
                path.lineTo((i2 * f6) + f + (f6 / 2.0f), (i2 % 2 == 0 ? (-f5) * 0.4f : f5 * 0.4f) + f7);
                path.lineTo(f8, f7);
                i2 = i3;
            }
            canvas.drawPath(path, paint);
        }
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#B8860B"));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(0.8f);
        paint2.setAlpha(120);
        for (int i4 = 2; i4 < 17; i4 += 3) {
            float f9 = f + (i4 * f6);
            canvas.drawLine(f9, f2, f9, f2 + f4, paint2);
        }
    }

    private void drawSideConnectingLines(Canvas canvas, float f, float f2) {
        float f3 = f + f2;
        float f4 = this.viewHeight - f;
        Path path = new Path();
        path.moveTo(f3, f);
        float f5 = f3 - 4.0f;
        float f6 = f + 12.0f;
        float f7 = f3 - 6.0f;
        float f8 = f + 20.0f;
        path.quadTo(f5, f6, f7, f8);
        canvas.drawPath(path, this.glowPaint);
        Path path2 = new Path();
        path2.moveTo(f7, f8);
        float f9 = 40.0f + f;
        path2.lineTo(f7, f9);
        float f10 = f + 50.0f;
        path2.lineTo(f3 - 5.0f, f10);
        float f11 = f4 - 50.0f;
        path2.lineTo(f7, f11);
        float f12 = f4 - 20.0f;
        path2.lineTo(f7, f12);
        canvas.drawPath(path2, this.glowPaint);
        Path path3 = new Path();
        path3.moveTo(f7, f12);
        float f13 = f4 - 12.0f;
        path3.quadTo(f5, f13, f3, f4);
        canvas.drawPath(path3, this.glowPaint);
        float f14 = ((this.viewWidth - f) - f2) + f2;
        Path path4 = new Path();
        path4.moveTo(f14, f);
        float f15 = 4.0f + f14;
        float f16 = 6.0f + f14;
        path4.quadTo(f15, f6, f16, f8);
        canvas.drawPath(path4, this.glowPaint);
        Path path5 = new Path();
        path5.moveTo(f16, f8);
        path5.lineTo(f16, f9);
        path5.lineTo(5.0f + f14, f10);
        path5.lineTo(f16, f11);
        path5.lineTo(f16, f12);
        canvas.drawPath(path5, this.glowPaint);
        Path path6 = new Path();
        path6.moveTo(f16, f12);
        path6.quadTo(f15, f13, f14, f4);
        canvas.drawPath(path6, this.glowPaint);
    }

    private void drawGridPattern(Canvas canvas) {
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#0A0A1A"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(0.5f);
        paint.setAlpha(80);
        for (int i = 0; i < this.viewWidth; i += 30) {
            float f = i;
            canvas.drawLine(f, 0, f, this.viewHeight, paint);
        }
        for (int i2 = 0; i2 < this.viewHeight; i2 += 30) {
            float f2 = i2;
            canvas.drawLine(0, f2, this.viewWidth, f2, paint);
        }
    }

    private void drawGeometricShapes(Canvas canvas) {
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#00D9FF"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        paint.setAlpha(80);
        int i = 0;
        for (int i2 = 50; i2 < this.viewWidth - 50; i2 += 100) {
            int i3 = 50;
            while (i3 < this.viewHeight - 50) {
                int i4 = i + 1;
                boolean z = i4 % 3 == 0;
                boolean z2 = i4 % 5 == 0;
                if (z) {
                    canvas.drawRect(i2, i3, i2 + 30, i3 + 30, paint);
                }
                if (z2) {
                    canvas.drawCircle(i2 + 15, i3 + 15, 10, paint);
                }
                i3 += 100;
                i = i4;
            }
        }
    }
}
