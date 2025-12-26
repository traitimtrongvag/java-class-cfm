package com.android.animation;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import android.widget.Toast;
import java.io.IOException;
public class TitanicTextView extends TextView {
    private AnimationSetupCallback animationSetupCallback;
    AssetManager assetManager;
    Drawable img;
    private float maskX;
    private float maskY;
    private float offsetY;
    private boolean setUp;
    private BitmapShader shader;
    private Matrix shaderMatrix;
    private boolean sinking;
    private Drawable wave;

    public TitanicTextView(Context context) {
        super(context);
        init();
    }

    public TitanicTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public TitanicTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        this.shaderMatrix = new Matrix();
    }

    public AnimationSetupCallback getAnimationSetupCallback() {
        return this.animationSetupCallback;
    }

    public void setAnimationSetupCallback(AnimationSetupCallback animationSetupCallback) {
        this.animationSetupCallback = animationSetupCallback;
    }

    public float getMaskX() {
        return this.maskX;
    }

    public void setMaskX(float f) {
        this.maskX = f;
        invalidate();
    }

    public float getMaskY() {
        return this.maskY;
    }

    public void setMaskY(float f) {
        this.maskY = f;
        invalidate();
    }

    public boolean isSinking() {
        return this.sinking;
    }

    public void setSinking(boolean z) {
        this.sinking = z;
    }

    public boolean isSetUp() {
        return this.setUp;
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        createShader(getContext());
    }

    @Override
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        createShader(getContext());
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        createShader(getContext());
        if (this.setUp) {
            return;
        }
        this.setUp = true;
        AnimationSetupCallback animationSetupCallback = this.animationSetupCallback;
        if (animationSetupCallback != null) {
            animationSetupCallback.onSetupAnimation(this);
        }
    }

    @SuppressWarnings("deprecation")
    private void createShader(Context context) {
        try {
            try {
                this.assetManager = context.getAssets();
                String str = null;
                this.img = Drawable.createFromStream(context.getAssets().open("rainbow.png"), null);
            } catch (NullPointerException e) {
            }
            if (this.wave == null) {
                this.wave = this.img;
            }
            int intrinsicWidth = this.wave.getIntrinsicWidth();
            int intrinsicHeight = this.wave.getIntrinsicHeight();
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(getCurrentTextColor());
            this.wave.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            this.wave.draw(canvas);
            this.shader = new BitmapShader(createBitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP);
            getPaint().setShader(this.shader);
            this.offsetY = (getHeight() - intrinsicHeight) / 2;
        } catch (IOException e2) {
            Toast.makeText(context, e2.toString(), 1).show();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (this.sinking && this.shader != null) {
            if (getPaint().getShader() == null) {
                getPaint().setShader(this.shader);
            }
            this.shaderMatrix.setTranslate(this.maskX, this.maskY + this.offsetY);
            this.shader.setLocalMatrix(this.shaderMatrix);
        } else {
            getPaint().setShader(null);
        }
        super.onDraw(canvas);
    }
}
