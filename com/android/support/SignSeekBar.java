package com.android.support;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Html;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.math.BigDecimal;
import java.text.NumberFormat;
public class SignSeekBar extends View {
    static final int NONE = -1;
    private int barRoundingRadius;
    float dx;
    private boolean isAutoAdjustSectionMark;
    private boolean isFloatType;
    private boolean isSeekBySection;
    private boolean isShowProgressInFloat;
    private boolean isShowSectionMark;
    private boolean isShowSectionText;
    private boolean isShowSign;
    private boolean isShowSignBorder;
    private boolean isShowThumbShadow;
    private boolean isShowThumbText;
    private boolean isSidesLabels;
    private boolean isSignArrowAutofloat;
    private boolean isThumbOnDragging;
    private boolean isTouchToSeek;
    private boolean isTouchToSeekAnimEnd;
    private long mAnimDuration;
    private SignConfigBuilder mConfigBuilder;
    private float mDelta;
    private NumberFormat mFormat;
    private float mLeft;
    private float mMax;
    private float mMin;
    private Paint mPaint;
    private float mPreSecValue;
    private float mProgress;
    private OnProgressChangedListener mProgressListener;
    private Rect mRectText;
    private boolean mReverse;
    private float mRight;
    private int mSecondTrackColor;
    private int mSecondTrackSize;
    private int mSectionCount;
    private float mSectionOffset;
    private int mSectionTextColor;
    private int mSectionTextInterval;
    @TextPosition
    private int mSectionTextPosition;
    private int mSectionTextSize;
    private float mSectionValue;
    private String[] mSidesLabels;
    private int mSignArrowHeight;
    private int mSignArrowWidth;
    private int mSignBorderColor;
    private int mSignBorderSize;
    private int mSignColor;
    private int mSignHeight;
    private int mSignRound;
    private int mSignTextColor;
    private int mSignTextSize;
    private int mSignWidth;
    private int mTextSpace;
    private float mThumbBgAlpha;
    private float mThumbCenterX;
    private int mThumbColor;
    private int mThumbRadius;
    private int mThumbRadiusOnDragging;
    private float mThumbRatio;
    private int mThumbTextColor;
    private int mThumbTextSize;
    private int mTrackColor;
    private float mTrackLength;
    private int mTrackSize;
    private int mUnusableColor;
    private OnValueFormatListener mValueFormatListener;
    private Point point1;
    private Point point2;
    private Point point3;
    private RectF roundRectangleBounds;
    private Paint signPaint;
    private Paint signborderPaint;
    private Path trianglePath;
    private Path triangleboderPath;
    private boolean triggerSeekBySection;
    private String unit;
    private Rect valueSignBounds;
    private StaticLayout valueTextLayout;
    private TextPaint valueTextPaint;

    public interface OnProgressChangedListener {
        void getProgressOnActionUp(SignSeekBar signSeekBar, int i, float f);

        void getProgressOnFinally(SignSeekBar signSeekBar, int i, float f, boolean z);

        void onProgressChanged(SignSeekBar signSeekBar, int i, float f, boolean z);
    }

    public interface OnValueFormatListener {
        String format(float f);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TextPosition {
        public static final int BELOW_SECTION_MARK = 2;
        public static final int BOTTOM_SIDES = 1;
        public static final int SIDES = 0;
    }

    public SignSeekBar(Context context) {
        super(context);
        this.mTrackColor = -7829368;
        this.mSecondTrackColor = -16776961;
        this.mThumbColor = -65536;
        this.mSectionTextColor = -16777216;
        this.mSectionTextPosition = -1;
        this.mThumbTextColor = -1;
        this.mSignBorderColor = -16777216;
        this.mUnusableColor = -7829368;
        this.mSignColor = -256;
        this.mSignTextColor = -1;
        this.isTouchToSeekAnimEnd = true;
        this.barRoundingRadius = 0;
        this.mMin = 0.0f;
        this.mMax = 100.0f;
        this.mProgress = 0.0f;
        this.isFloatType = false;
        this.mTrackSize = SignUtils.dp2px(6);
        this.mTextSpace = SignUtils.dp2px(2);
        int dp2px = this.mTrackSize + SignUtils.dp2px(2);
        this.mSecondTrackSize = dp2px;
        this.mThumbRadius = dp2px + SignUtils.dp2px(1);
        this.mThumbRadiusOnDragging = this.mSecondTrackSize * 2;
        this.mSignBorderSize = SignUtils.dp2px(1);
        this.mSectionCount = 10;
        this.mTrackColor = -16727041;
        this.mSecondTrackColor = -16727041;
        this.mThumbColor = -16727041;
        this.isShowSectionText = false;
        this.mSectionTextSize = SignUtils.sp2px(14);
        this.mSectionTextColor = -16777216;
        this.isSeekBySection = false;
        this.mSectionTextPosition = -1;
        this.mSectionTextInterval = 1;
        this.isShowThumbText = false;
        this.mThumbTextSize = SignUtils.sp2px(14);
        this.mThumbTextColor = -1;
        this.mSignColor = -16727041;
        this.mSignBorderColor = -16777216;
        this.mUnusableColor = -7829368;
        this.mSignTextSize = SignUtils.sp2px(14);
        this.mSignHeight = SignUtils.dp2px(32);
        this.mSignWidth = SignUtils.dp2px(72);
        this.mSignArrowHeight = SignUtils.dp2px(3);
        this.mSignArrowWidth = SignUtils.dp2px(5);
        this.mSignRound = SignUtils.dp2px(3);
        this.mSignTextColor = -1;
        this.isShowSectionMark = false;
        this.isAutoAdjustSectionMark = false;
        this.isShowProgressInFloat = false;
        this.mAnimDuration = 200;
        this.isTouchToSeek = false;
        this.isShowSignBorder = false;
        this.mThumbBgAlpha = 0.2f;
        this.mThumbRatio = 0.7f;
        this.isShowThumbShadow = false;
        this.isShowSign = true;
        this.isSignArrowAutofloat = true;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.mRectText = new Rect();
        this.mSidesLabels = null;
        this.isSidesLabels = false;
        this.roundRectangleBounds = new RectF();
        this.valueSignBounds = new Rect();
        this.point1 = new Point();
        this.point2 = new Point();
        this.point3 = new Point();
        Path path = new Path();
        this.trianglePath = path;
        path.setFillType(Path.FillType.EVEN_ODD);
        this.triangleboderPath = new Path();
        init();
        initConfigByPriority();
    }

    public SignSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SignSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTrackColor = -7829368;
        this.mSecondTrackColor = -16776961;
        this.mThumbColor = -65536;
        this.mSectionTextColor = -16777216;
        this.mSectionTextPosition = -1;
        this.mThumbTextColor = -1;
        this.mSignBorderColor = -16777216;
        this.mUnusableColor = -7829368;
        this.mSignColor = -256;
        this.mSignTextColor = -1;
        this.isTouchToSeekAnimEnd = true;
        this.barRoundingRadius = 0;
    }

    private void init() {
        Paint paint = new Paint(1);
        this.signPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.signPaint.setAntiAlias(true);
        this.signPaint.setColor(this.mSignColor);
        Paint paint2 = new Paint(1);
        this.signborderPaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.signborderPaint.setStrokeWidth(this.mSignBorderSize);
        this.signborderPaint.setColor(this.mSignBorderColor);
        this.signborderPaint.setAntiAlias(true);
        TextPaint textPaint = new TextPaint(1);
        this.valueTextPaint = textPaint;
        textPaint.setStyle(Paint.Style.FILL);
        this.valueTextPaint.setTextSize(this.mSignTextSize);
        this.valueTextPaint.setColor(this.mSignTextColor);
    }

    private void initConfigByPriority() {
        if (this.mMin == this.mMax) {
            this.mMin = 0.0f;
            this.mMax = 100.0f;
        }
        float f = this.mMin;
        float f2 = this.mMax;
        if (f > f2) {
            this.mMax = f;
            this.mMin = f2;
        }
        float f3 = this.mProgress;
        float f4 = this.mMin;
        if (f3 < f4) {
            this.mProgress = f4;
        }
        float f5 = this.mProgress;
        float f6 = this.mMax;
        if (f5 > f6) {
            this.mProgress = f6;
        }
        int i = this.mSecondTrackSize;
        int i2 = this.mTrackSize;
        if (i < i2) {
            this.mSecondTrackSize = i2 + SignUtils.dp2px(2);
        }
        int i3 = this.mThumbRadius;
        int i4 = this.mSecondTrackSize;
        if (i3 <= i4) {
            this.mThumbRadius = i4 + SignUtils.dp2px(2);
        }
        int i5 = this.mThumbRadiusOnDragging;
        int i6 = this.mSecondTrackSize;
        if (i5 <= i6) {
            this.mThumbRadiusOnDragging = i6 * 2;
        }
        if (this.mSectionCount <= 0) {
            this.mSectionCount = 10;
        }
        float f7 = this.mMax;
        float f8 = this.mMin;
        float f9 = f7 - f8;
        this.mDelta = f9;
        float f10 = f9 / this.mSectionCount;
        this.mSectionValue = f10;
        if (this.isFloatType) {
            this.isShowProgressInFloat = true;
        }
        int i7 = this.mSectionTextPosition;
        if (i7 != -1) {
            this.isShowSectionText = true;
        }
        if (this.isShowSectionText) {
            if (i7 == -1) {
                this.mSectionTextPosition = 0;
            }
            if (this.mSectionTextPosition == 2) {
                this.isShowSectionMark = true;
            }
        }
        if (this.mSectionTextInterval < 1) {
            this.mSectionTextInterval = 1;
        }
        if (this.isAutoAdjustSectionMark && !this.isShowSectionMark) {
            this.isAutoAdjustSectionMark = false;
        }
        if (this.isSeekBySection) {
            this.mPreSecValue = f8;
            if (this.mProgress != f8) {
                this.mPreSecValue = f10;
            }
            this.isShowSectionMark = true;
            this.isAutoAdjustSectionMark = true;
            this.isTouchToSeek = false;
        }
        setProgress(this.mProgress);
        this.mThumbTextSize = (this.isFloatType || this.isSeekBySection || (this.isShowSectionText && this.mSectionTextPosition == 2)) ? this.mSectionTextSize : this.mThumbTextSize;
    }

    @Override
    protected void onMeasure(int i, int i2) {
        String maxText;
        super.onMeasure(i, i2);
        int i3 = this.mThumbRadiusOnDragging * 2;
        if (this.isShowThumbText) {
            this.mPaint.setTextSize(this.mThumbTextSize);
            this.mPaint.getTextBounds("j", 0, 1, this.mRectText);
            i3 += this.mRectText.height() + this.mTextSpace;
        }
        if (this.isShowSectionText && this.mSectionTextPosition >= 1) {
            String str = this.isSidesLabels ? this.mSidesLabels[0] : "j";
            this.mPaint.setTextSize(this.mSectionTextSize);
            this.mPaint.getTextBounds(str, 0, str.length(), this.mRectText);
            i3 = Math.max(i3, (this.mThumbRadiusOnDragging * 2) + this.mRectText.height() + this.mTextSpace);
        }
        int i4 = i3 + this.mSignHeight;
        if (this.isShowSignBorder) {
            i4 += this.mSignBorderSize;
        }
        setMeasuredDimension(View.resolveSize(getSuggestedMinimumWidth(), i), i4);
        this.mLeft = getPaddingLeft() + this.mThumbRadiusOnDragging;
        this.mRight = (getMeasuredWidth() - getPaddingRight()) - this.mThumbRadiusOnDragging;
        if (this.isShowSectionText) {
            this.mPaint.setTextSize(this.mSectionTextSize);
            int i5 = this.mSectionTextPosition;
            if (i5 == 0) {
                String minText = getMinText();
                this.mPaint.getTextBounds(minText, 0, minText.length(), this.mRectText);
                this.mLeft += this.mRectText.width() + this.mTextSpace;
                String maxText2 = getMaxText();
                this.mPaint.getTextBounds(maxText2, 0, maxText2.length(), this.mRectText);
                this.mRight -= this.mRectText.width() + this.mTextSpace;
            } else if (i5 >= 1) {
                String minText2 = this.isSidesLabels ? this.mSidesLabels[0] : getMinText();
                this.mPaint.getTextBounds(minText2, 0, minText2.length(), this.mRectText);
                this.mLeft = getPaddingLeft() + Math.max(this.mThumbRadiusOnDragging, this.mRectText.width() / 2.0f) + this.mTextSpace;
                if (this.isSidesLabels) {
                    String[] strArr = this.mSidesLabels;
                    maxText = strArr[strArr.length - 1];
                } else {
                    maxText = getMaxText();
                }
                this.mPaint.getTextBounds(maxText, 0, maxText.length(), this.mRectText);
                this.mRight = ((getMeasuredWidth() - getPaddingRight()) - Math.max(this.mThumbRadiusOnDragging, this.mRectText.width() / 2.0f)) - this.mTextSpace;
            }
        } else if (this.isShowThumbText && this.mSectionTextPosition == -1) {
            this.mPaint.setTextSize(this.mThumbTextSize);
            String minText3 = getMinText();
            this.mPaint.getTextBounds(minText3, 0, minText3.length(), this.mRectText);
            this.mLeft = getPaddingLeft() + Math.max(this.mThumbRadiusOnDragging, this.mRectText.width() / 2.0f) + this.mTextSpace;
            String maxText3 = getMaxText();
            this.mPaint.getTextBounds(maxText3, 0, maxText3.length(), this.mRectText);
            this.mRight = ((getMeasuredWidth() - getPaddingRight()) - Math.max(this.mThumbRadiusOnDragging, this.mRectText.width() / 2.0f)) - this.mTextSpace;
        }
        if (this.isShowSign && !this.isSignArrowAutofloat) {
            this.mLeft = Math.max(this.mLeft, getPaddingLeft() + (this.mSignWidth / 2) + this.mSignBorderSize);
            this.mRight = Math.min(this.mRight, ((getMeasuredWidth() - getPaddingRight()) - (this.mSignWidth / 2)) - this.mSignBorderSize);
        }
        float f = this.mRight - this.mLeft;
        this.mTrackLength = f;
        this.mSectionOffset = (f * 1.0f) / this.mSectionCount;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        String maxText;
        String maxText2;
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float measuredWidth = getMeasuredWidth() - getPaddingRight();
        float paddingTop = getPaddingTop() + this.mThumbRadiusOnDragging;
        boolean z = this.isShowSign;
        if (z) {
            paddingTop += this.mSignHeight;
        }
        if (this.isShowSignBorder) {
            paddingTop += this.mSignBorderSize;
        }
        if (z && !this.isSignArrowAutofloat) {
            int i = this.mSignWidth;
            int i2 = this.mSignBorderSize;
            paddingLeft += (i / 2) + i2;
            measuredWidth -= (i / 2) + i2;
        }
        if (this.isShowSectionText) {
            this.mPaint.setTextSize(this.mSectionTextSize);
            this.mPaint.setColor(isEnabled() ? this.mSectionTextColor : this.mUnusableColor);
            int i3 = this.mSectionTextPosition;
            if (i3 == 0) {
                float height = (this.mRectText.height() / 2.0f) + paddingTop;
                String minText = this.isSidesLabels ? this.mSidesLabels[0] : getMinText();
                this.mPaint.getTextBounds(minText, 0, minText.length(), this.mRectText);
                canvas.drawText(minText, (this.mRectText.width() / 2.0f) + paddingLeft, height, this.mPaint);
                paddingLeft += this.mRectText.width() + this.mTextSpace;
                if (this.isSidesLabels) {
                    String[] strArr = this.mSidesLabels;
                    if (strArr.length > 1) {
                        maxText2 = strArr[strArr.length - 1];
                        this.mPaint.getTextBounds(maxText2, 0, maxText2.length(), this.mRectText);
                        canvas.drawText(maxText2, measuredWidth - (this.mRectText.width() / 2.0f), height, this.mPaint);
                        measuredWidth -= this.mRectText.width() + this.mTextSpace;
                    }
                }
                maxText2 = getMaxText();
                this.mPaint.getTextBounds(maxText2, 0, maxText2.length(), this.mRectText);
                canvas.drawText(maxText2, measuredWidth - (this.mRectText.width() / 2.0f), height, this.mPaint);
                measuredWidth -= this.mRectText.width() + this.mTextSpace;
            } else if (i3 >= 1) {
                float f = this.mThumbRadiusOnDragging + paddingTop + this.mTextSpace;
                String minText2 = this.isSidesLabels ? this.mSidesLabels[0] : getMinText();
                this.mPaint.getTextBounds(minText2, 0, minText2.length(), this.mRectText);
                float height2 = f + this.mRectText.height();
                float f2 = this.mLeft;
                if (this.mSectionTextPosition == 1) {
                    canvas.drawText(minText2, f2, height2, this.mPaint);
                }
                if (this.isSidesLabels) {
                    String[] strArr2 = this.mSidesLabels;
                    if (strArr2.length > 1) {
                        maxText = strArr2[strArr2.length - 1];
                        this.mPaint.getTextBounds(maxText, 0, maxText.length(), this.mRectText);
                        float f3 = this.mRight;
                        if (this.mSectionTextPosition == 1) {
                            canvas.drawText(maxText, f3, height2, this.mPaint);
                        }
                        paddingLeft = f2;
                        measuredWidth = f3;
                    }
                }
                maxText = getMaxText();
                this.mPaint.getTextBounds(maxText, 0, maxText.length(), this.mRectText);
                float f32 = this.mRight;
                if (this.mSectionTextPosition == 1) {
                }
                paddingLeft = f2;
                measuredWidth = f32;
            }
        } else if (this.isShowThumbText && this.mSectionTextPosition == -1) {
            paddingLeft = this.mLeft;
            measuredWidth = this.mRight;
        }
        boolean z2 = this.isShowSectionText;
        if ((!z2 && !this.isShowThumbText) || this.mSectionTextPosition == 0) {
            int i4 = this.mThumbRadiusOnDragging;
            paddingLeft += i4;
            measuredWidth -= i4;
        }
        boolean z3 = z2 && this.mSectionTextPosition == 2;
        if (z3 || this.isShowSectionMark) {
            drawMark(canvas, paddingLeft, paddingTop, z3, true);
        }
        boolean z4 = this.isThumbOnDragging;
        if (!z4) {
            this.mThumbCenterX = ((this.mTrackLength / this.mDelta) * (this.mProgress - this.mMin)) + paddingLeft;
        }
        if (this.isShowThumbText && !z4 && this.isTouchToSeekAnimEnd) {
            drawThumbText(canvas, paddingTop);
        }
        this.mPaint.setColor(this.mSecondTrackColor);
        this.mPaint.setStrokeWidth(this.mSecondTrackSize);
        float f4 = paddingTop;
        float f5 = paddingTop;
        canvas.drawLine(paddingLeft, f4, this.mThumbCenterX, f5, this.mPaint);
        this.mPaint.setColor(this.mTrackColor);
        this.mPaint.setStrokeWidth(this.mTrackSize);
        canvas.drawLine(this.mThumbCenterX, f4, measuredWidth, f5, this.mPaint);
        this.mPaint.setColor(this.mThumbColor);
        if (this.isShowThumbShadow) {
            canvas.drawCircle(this.mThumbCenterX, paddingTop, (this.isThumbOnDragging ? this.mThumbRadiusOnDragging : this.mThumbRadius) * this.mThumbRatio, this.mPaint);
            this.mPaint.setColor(getColorWithAlpha(this.mThumbColor, this.mThumbBgAlpha));
        }
        canvas.drawCircle(this.mThumbCenterX, paddingTop, this.isThumbOnDragging ? this.mThumbRadiusOnDragging : this.mThumbRadius, this.mPaint);
        if (this.isShowSign) {
            drawValueSign(canvas, this.mSignHeight, (int) this.mThumbCenterX);
        }
    }

    private void drawMark(Canvas canvas, float f, float f2, boolean z, boolean z2) {
        float dp2px = (this.mThumbRadiusOnDragging - SignUtils.dp2px(2)) / 2.0f;
        float abs = ((this.mTrackLength / this.mDelta) * Math.abs(this.mProgress - this.mMin)) + this.mLeft;
        this.mPaint.setTextSize(this.mSectionTextSize);
        this.mPaint.getTextBounds("0123456789", 0, "0123456789".length(), this.mRectText);
        float height = this.mRectText.height() + f2 + this.mThumbRadiusOnDragging + this.mTextSpace;
        for (int i = 0; i <= this.mSectionCount; i++) {
            float f3 = i;
            float f4 = f + (this.mSectionOffset * f3);
            this.mPaint.setColor(f4 <= abs ? this.mSecondTrackColor : this.mTrackColor);
            canvas.drawCircle(f4, f2, dp2px, this.mPaint);
            if (z) {
                float f5 = this.mMin + (this.mSectionValue * f3);
                this.mPaint.setColor((!isEnabled() && Math.abs(this.mProgress - f5) > ((float) 0)) ? this.mUnusableColor : this.mSectionTextColor);
                int i2 = this.mSectionTextInterval;
                if (i2 > 1) {
                    if (z2 && i % i2 == 0) {
                        if (this.isSidesLabels) {
                            canvas.drawText(this.mSidesLabels[i], f4, height, this.mPaint);
                        } else {
                            canvas.drawText(this.isFloatType ? float2String(f5) : new StringBuffer().append((int) f5).append("").toString(), f4, height, this.mPaint);
                        }
                    }
                } else if (z2 && i % i2 == 0) {
                    if (this.isSidesLabels) {
                        int i3 = i / i2;
                        String[] strArr = this.mSidesLabels;
                        if (i3 <= strArr.length) {
                            canvas.drawText(strArr[i / i2], f4, height, this.mPaint);
                        }
                    }
                    canvas.drawText(this.isFloatType ? float2String(f5) : new StringBuffer().append((int) f5).append("").toString(), f4, height, this.mPaint);
                }
            }
        }
    }

    private void drawThumbText(Canvas canvas, float f) {
        String str;
        String str2;
        this.mPaint.setColor(this.mThumbTextColor);
        this.mPaint.setTextSize(this.mThumbTextSize);
        this.mPaint.getTextBounds("0123456789", 0, "0123456789".length(), this.mRectText);
        float height = f + this.mRectText.height() + this.mThumbRadiusOnDragging + this.mTextSpace;
        if (!this.isFloatType) {
            if (this.isShowProgressInFloat && this.mSectionTextPosition == 1) {
                float f2 = this.mProgress;
                if (f2 != this.mMin) {
                }
            }
            int progress = getProgress();
            String valueOf = String.valueOf(progress);
            NumberFormat numberFormat = this.mFormat;
            if (numberFormat != null) {
                valueOf = numberFormat.format(progress);
            }
            if (valueOf != null && (str2 = this.unit) != null && !str2.isEmpty()) {
                valueOf = !this.mReverse ? new StringBuffer().append(valueOf).append(String.format("%s", this.unit)).toString() : new StringBuffer().append(String.format("%s", this.unit)).append(valueOf).toString();
            }
            OnValueFormatListener onValueFormatListener = this.mValueFormatListener;
            drawSignText(canvas, onValueFormatListener != null ? onValueFormatListener.format(progress) : valueOf, this.mThumbCenterX, height, this.mPaint);
            return;
        }
        float progressFloat = getProgressFloat();
        String valueOf2 = String.valueOf(progressFloat);
        NumberFormat numberFormat2 = this.mFormat;
        if (numberFormat2 != null) {
            valueOf2 = numberFormat2.format(progressFloat);
        }
        if (valueOf2 != null && (str = this.unit) != null && !str.isEmpty()) {
            valueOf2 = !this.mReverse ? new StringBuffer().append(valueOf2).append(String.format("%s", this.unit)).toString() : new StringBuffer().append(String.format("%s", this.unit)).append(valueOf2).toString();
        }
        OnValueFormatListener onValueFormatListener2 = this.mValueFormatListener;
        drawSignText(canvas, onValueFormatListener2 != null ? onValueFormatListener2.format(progressFloat) : valueOf2, this.mThumbCenterX, height, this.mPaint);
    }

    public void drawSignText(Canvas canvas, String str, float f, float f2, Paint paint) {
        canvas.drawText(str, f, f2, paint);
    }

    private void drawValueSign(Canvas canvas, int i, int i2) {
        this.valueSignBounds.set(i2 - (this.mSignWidth / 2), getPaddingTop(), (this.mSignWidth / 2) + i2, (this.mSignHeight - this.mSignArrowHeight) + getPaddingTop());
        int i3 = 0;
        int i4 = this.isShowSignBorder ? this.mSignBorderSize : 0;
        if (this.valueSignBounds.left < getPaddingLeft()) {
            int paddingLeft = (-this.valueSignBounds.left) + getPaddingLeft() + i4;
            this.roundRectangleBounds.set(this.valueSignBounds.left + paddingLeft, this.valueSignBounds.top, this.valueSignBounds.right + paddingLeft, this.valueSignBounds.bottom);
        } else if (this.valueSignBounds.right > getMeasuredWidth() - getPaddingRight()) {
            int measuredWidth = (this.valueSignBounds.right - getMeasuredWidth()) + getPaddingRight() + i4;
            this.roundRectangleBounds.set(this.valueSignBounds.left - measuredWidth, this.valueSignBounds.top, this.valueSignBounds.right - measuredWidth, this.valueSignBounds.bottom);
        } else {
            this.roundRectangleBounds.set(this.valueSignBounds.left, this.valueSignBounds.top, this.valueSignBounds.right, this.valueSignBounds.bottom);
        }
        RectF rectF = this.roundRectangleBounds;
        int i5 = this.mSignRound;
        canvas.drawRoundRect(rectF, i5, i5, this.signPaint);
        if (this.isShowSignBorder) {
            this.roundRectangleBounds.top += this.mSignBorderSize / 2;
            RectF rectF2 = this.roundRectangleBounds;
            int i6 = this.mSignRound;
            canvas.drawRoundRect(rectF2, i6, i6, this.signborderPaint);
        }
        int i7 = this.isThumbOnDragging ? this.mThumbRadiusOnDragging : this.mThumbRadius;
        this.barRoundingRadius = i7;
        if (i2 - (this.mSignArrowWidth / 2) < i7 + getPaddingLeft() + this.mTextSpace + i4) {
            i3 = (this.barRoundingRadius - i2) + getPaddingLeft() + i4 + this.mTextSpace;
        } else if ((this.mSignArrowWidth / 2) + i2 > (((getMeasuredWidth() - this.barRoundingRadius) - getPaddingRight()) - this.mTextSpace) - i4) {
            i3 = ((((getMeasuredWidth() - this.barRoundingRadius) - i2) - getPaddingRight()) - i4) - this.mTextSpace;
        }
        this.point1.set((i2 - (this.mSignArrowWidth / 2)) + i3, (i - this.mSignArrowHeight) + getPaddingTop());
        this.point2.set((this.mSignArrowWidth / 2) + i2 + i3, (i - this.mSignArrowHeight) + getPaddingTop());
        this.point3.set(i2 + i3, i + getPaddingTop());
        drawTriangle(canvas, this.point1, this.point2, this.point3, this.signPaint);
        if (this.isShowSignBorder) {
            drawTriangleBoder(canvas, this.point1, this.point2, this.point3, this.signborderPaint);
        }
        createValueTextLayout();
        if (this.valueTextLayout != null) {
            canvas.translate(this.roundRectangleBounds.left, (this.roundRectangleBounds.top + (this.roundRectangleBounds.height() / 2)) - (this.valueTextLayout.getHeight() / 2));
            this.valueTextLayout.draw(canvas);
        }
    }

    private void drawTriangle(Canvas canvas, Point point, Point point2, Point point3, Paint paint) {
        this.trianglePath.reset();
        this.trianglePath.moveTo(point.x, point.y);
        this.trianglePath.lineTo(point2.x, point2.y);
        this.trianglePath.lineTo(point3.x, point3.y);
        this.trianglePath.lineTo(point.x, point.y);
        this.trianglePath.close();
        canvas.drawPath(this.trianglePath, paint);
    }

    private void drawTriangleBoder(Canvas canvas, Point point, Point point2, Point point3, Paint paint) {
        this.triangleboderPath.reset();
        this.triangleboderPath.moveTo(point.x, point.y);
        this.triangleboderPath.lineTo(point2.x, point2.y);
        paint.setColor(this.signPaint.getColor());
        int i = this.mSignBorderSize;
        float f = i / 6;
        paint.setStrokeWidth(i + 1.0f);
        canvas.drawPath(this.triangleboderPath, paint);
        this.triangleboderPath.reset();
        paint.setStrokeWidth(this.mSignBorderSize);
        this.triangleboderPath.moveTo(point.x - f, point.y - f);
        this.triangleboderPath.lineTo(point3.x, point3.y);
        this.triangleboderPath.lineTo(point2.x + f, point2.y - f);
        paint.setColor(this.mSignBorderColor);
        canvas.drawPath(this.triangleboderPath, paint);
    }

    public void setUnit(String str) {
        this.unit = str;
        createValueTextLayout();
        invalidate();
        requestLayout();
    }

    public void setProgressWithUnit(float f, String str) {
        setProgress(f);
        this.unit = str;
        createValueTextLayout();
        invalidate();
        requestLayout();
    }

    private void createValueTextLayout() {
        String valueOf;
        String str;
        if (this.isShowProgressInFloat) {
            float progressFloat = getProgressFloat();
            valueOf = String.valueOf(progressFloat);
            NumberFormat numberFormat = this.mFormat;
            if (numberFormat != null) {
                valueOf = numberFormat.format(progressFloat);
            }
        } else {
            int progress = getProgress();
            valueOf = String.valueOf(progress);
            NumberFormat numberFormat2 = this.mFormat;
            if (numberFormat2 != null) {
                valueOf = numberFormat2.format(progress);
            }
        }
        OnValueFormatListener onValueFormatListener = this.mValueFormatListener;
        if (onValueFormatListener == null) {
            if (valueOf != null && (str = this.unit) != null && !str.isEmpty()) {
                valueOf = !this.mReverse ? new StringBuffer().append(valueOf).append(String.format(" <small>%s</small> ", this.unit)).toString() : new StringBuffer().append(String.format(" %s ", this.unit)).append(valueOf).toString();
            }
        } else {
            valueOf = onValueFormatListener.format(Float.parseFloat(valueOf));
        }
        this.valueTextLayout = new StaticLayout(Html.fromHtml(valueOf), this.valueTextPaint, this.mSignWidth, Layout.Alignment.ALIGN_CENTER, 1, 0, false);
    }

    private void drawProgressText(Canvas canvas) {
        String str;
        String valueOf = this.isShowProgressInFloat ? String.valueOf(getProgressFloat()) : String.valueOf(getProgress());
        String stringBuffer = (valueOf == null || (str = this.unit) == null || str.isEmpty()) ? valueOf : new StringBuffer().append(valueOf).append(String.format("%s", this.unit)).toString();
        int i = this.isThumbOnDragging ? this.mThumbRadiusOnDragging : this.mThumbRadius;
        Paint paint = this.mPaint;
        paint.setColor(-16777216);
        paint.setTextSize(25);
        drawCircleText(canvas, paint, this.mThumbCenterX, getPaddingTop() + this.mThumbRadiusOnDragging, i, stringBuffer);
    }

    private void drawCircleText(Canvas canvas, Paint paint, float f, float f2, float f3, String str) {
        Rect rect;
        paint.setTextAlign(Paint.Align.LEFT);
        paint.getTextBounds(str, 0, str.length(), new Rect());
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        float f4 = 2;
        canvas.drawText(str, ((f - f3) + f3) - (rect.width() / 2), ((f2 - f3) + ((((f4 * f3) - fontMetricsInt.bottom) + fontMetricsInt.top) / f4)) - fontMetricsInt.top, paint);
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new Runnable(this) {
            private final SignSeekBar this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void run() {
                this.this$0.requestLayout();
            }
        });
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            switch (motionEvent.getActionMasked()) {
                case 0:
                    getParent().requestDisallowInterceptTouchEvent(true);
                    boolean isThumbTouched = isThumbTouched(motionEvent);
                    this.isThumbOnDragging = isThumbTouched;
                    if (isThumbTouched) {
                        if (this.isSeekBySection && !this.triggerSeekBySection) {
                            this.triggerSeekBySection = true;
                        }
                        invalidate();
                    } else if (this.isTouchToSeek && isTrackTouched(motionEvent)) {
                        this.isThumbOnDragging = true;
                        float x = motionEvent.getX();
                        this.mThumbCenterX = x;
                        float f = this.mLeft;
                        if (x < f) {
                            this.mThumbCenterX = f;
                        }
                        float f2 = this.mThumbCenterX;
                        float f3 = this.mRight;
                        if (f2 > f3) {
                            this.mThumbCenterX = f3;
                        }
                        this.mProgress = (((this.mThumbCenterX - f) * this.mDelta) / this.mTrackLength) + this.mMin;
                        invalidate();
                    }
                    this.dx = this.mThumbCenterX - motionEvent.getX();
                    break;
                case 1:
                case 3:
                    getParent().requestDisallowInterceptTouchEvent(false);
                    if (this.isAutoAdjustSectionMark) {
                        if (this.isTouchToSeek) {
                            postDelayed(new Runnable(this) {
                                private final SignSeekBar this$0;

                                {
                                    this.this$0 = this;
                                }

                                @Override
                                public void run() {
                                    this.this$0.isTouchToSeekAnimEnd = false;
                                    this.this$0.autoAdjustSection();
                                }
                            }, this.isThumbOnDragging ? 0 : 300);
                        } else {
                            autoAdjustSection();
                        }
                    } else if (this.isThumbOnDragging || this.isTouchToSeek) {
                        animate().setDuration(this.mAnimDuration).setStartDelay((this.isThumbOnDragging || !this.isTouchToSeek) ? 0 : 0).setListener(new AnimatorListenerAdapter(this) {
                            private final SignSeekBar this$0;

                            {
                                this.this$0 = this;
                            }

                            @Override
                            public void onAnimationEnd(Animator animator) {
                                this.this$0.isThumbOnDragging = false;
                                this.this$0.invalidate();
                                if (this.this$0.mProgressListener != null) {
                                    OnProgressChangedListener onProgressChangedListener = this.this$0.mProgressListener;
                                    SignSeekBar signSeekBar = this.this$0;
                                    onProgressChangedListener.onProgressChanged(signSeekBar, signSeekBar.getProgress(), this.this$0.getProgressFloat(), true);
                                }
                            }

                            @Override
                            public void onAnimationCancel(Animator animator) {
                                this.this$0.isThumbOnDragging = false;
                                this.this$0.invalidate();
                            }
                        }).start();
                    }
                    OnProgressChangedListener onProgressChangedListener = this.mProgressListener;
                    if (onProgressChangedListener != null) {
                        onProgressChangedListener.getProgressOnActionUp(this, getProgress(), getProgressFloat());
                        break;
                    }
                    break;
                case 2:
                    if (this.isThumbOnDragging) {
                        float x2 = motionEvent.getX() + this.dx;
                        this.mThumbCenterX = x2;
                        float f4 = this.mLeft;
                        if (x2 < f4) {
                            this.mThumbCenterX = f4;
                        }
                        float f5 = this.mThumbCenterX;
                        float f6 = this.mRight;
                        if (f5 > f6) {
                            this.mThumbCenterX = f6;
                        }
                        this.mProgress = (((this.mThumbCenterX - f4) * this.mDelta) / this.mTrackLength) + this.mMin;
                        invalidate();
                        OnProgressChangedListener onProgressChangedListener2 = this.mProgressListener;
                        if (onProgressChangedListener2 != null) {
                            onProgressChangedListener2.onProgressChanged(this, getProgress(), getProgressFloat(), true);
                            break;
                        }
                    }
                    break;
            }
            return this.isThumbOnDragging || this.isTouchToSeek || super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public int getColorWithAlpha(int i, float f) {
        return Color.argb(Math.round(Color.alpha(i) * f), Color.red(i), Color.green(i), Color.blue(i));
    }

    private boolean isThumbTouched(MotionEvent motionEvent) {
        if (isEnabled()) {
            float f = this.isThumbOnDragging ? this.mThumbRadiusOnDragging : this.mThumbRadius;
            float f2 = ((this.mTrackLength / this.mDelta) * (this.mProgress - this.mMin)) + this.mLeft;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            float f3 = this.mLeft;
            return ((motionEvent.getX() - f2) * (motionEvent.getX() - f2)) + ((motionEvent.getY() - measuredHeight) * (motionEvent.getY() - measuredHeight)) <= (f3 + f) * (f3 + f);
        }
        return false;
    }

    private boolean isTrackTouched(MotionEvent motionEvent) {
        return isEnabled() && motionEvent.getX() >= ((float) getPaddingLeft()) && motionEvent.getX() <= ((float) (getMeasuredWidth() - getPaddingRight())) && motionEvent.getY() >= ((float) getPaddingTop()) && motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    public void autoAdjustSection() {
        float f = 0;
        int i = 0;
        while (i <= this.mSectionCount) {
            float f2 = this.mSectionOffset;
            f = (i * f2) + this.mLeft;
            float f3 = this.mThumbCenterX;
            if (f <= f3 && f3 - f <= f2) {
                break;
            }
            i++;
        }
        boolean z = BigDecimal.valueOf((double) this.mThumbCenterX).setScale(1, 4).floatValue() == f;
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimator = null;
        if (!z) {
            float f4 = this.mThumbCenterX;
            float f5 = this.mSectionOffset;
            valueAnimator = f4 - f <= f5 / 2.0f ? ValueAnimator.ofFloat(f4, f) : ValueAnimator.ofFloat(f4, ((i + 1) * f5) + this.mLeft);
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                private final SignSeekBar this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    this.this$0.mThumbCenterX = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    SignSeekBar signSeekBar = this.this$0;
                    signSeekBar.mProgress = (((signSeekBar.mThumbCenterX - this.this$0.mLeft) * this.this$0.mDelta) / this.this$0.mTrackLength) + this.this$0.mMin;
                    this.this$0.invalidate();
                    if (this.this$0.mProgressListener != null) {
                        OnProgressChangedListener onProgressChangedListener = this.this$0.mProgressListener;
                        SignSeekBar signSeekBar2 = this.this$0;
                        onProgressChangedListener.onProgressChanged(signSeekBar2, signSeekBar2.getProgress(), this.this$0.getProgressFloat(), true);
                    }
                }
            });
        }
        if (!z) {
            animatorSet.setDuration(this.mAnimDuration).playTogether(valueAnimator);
        }
        animatorSet.addListener(new AnimatorListenerAdapter(this) {
            private final SignSeekBar this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onAnimationEnd(Animator animator) {
                SignSeekBar signSeekBar = this.this$0;
                signSeekBar.mProgress = (((signSeekBar.mThumbCenterX - this.this$0.mLeft) * this.this$0.mDelta) / this.this$0.mTrackLength) + this.this$0.mMin;
                this.this$0.isThumbOnDragging = false;
                this.this$0.isTouchToSeekAnimEnd = true;
                this.this$0.invalidate();
                if (this.this$0.mProgressListener != null) {
                    OnProgressChangedListener onProgressChangedListener = this.this$0.mProgressListener;
                    SignSeekBar signSeekBar2 = this.this$0;
                    onProgressChangedListener.getProgressOnFinally(signSeekBar2, signSeekBar2.getProgress(), this.this$0.getProgressFloat(), true);
                }
            }

            @Override
            public void onAnimationCancel(Animator animator) {
                SignSeekBar signSeekBar = this.this$0;
                signSeekBar.mProgress = (((signSeekBar.mThumbCenterX - this.this$0.mLeft) * this.this$0.mDelta) / this.this$0.mTrackLength) + this.this$0.mMin;
                this.this$0.isThumbOnDragging = false;
                this.this$0.isTouchToSeekAnimEnd = true;
                this.this$0.invalidate();
            }
        });
        animatorSet.start();
    }

    private String getMinText() {
        return this.isFloatType ? float2String(this.mMin) : String.valueOf((int) this.mMin);
    }

    private String getMaxText() {
        return this.isFloatType ? float2String(this.mMax) : String.valueOf((int) this.mMax);
    }

    public float getMin() {
        return this.mMin;
    }

    public float getMax() {
        return this.mMax;
    }

    public void setProgress(float f) {
        this.mProgress = f;
        OnProgressChangedListener onProgressChangedListener = this.mProgressListener;
        if (onProgressChangedListener != null) {
            onProgressChangedListener.onProgressChanged(this, getProgress(), getProgressFloat(), false);
            this.mProgressListener.getProgressOnFinally(this, getProgress(), getProgressFloat(), false);
        }
        postInvalidate();
    }

    public int getProgress() {
        if (this.isSeekBySection && this.triggerSeekBySection) {
            float f = this.mSectionValue;
            float f2 = f / 2;
            float f3 = this.mProgress;
            float f4 = this.mPreSecValue;
            if (f3 >= f4) {
                if (f3 >= f2 + f4) {
                    float f5 = f4 + f;
                    this.mPreSecValue = f5;
                    return Math.round(f5);
                }
                return Math.round(f4);
            } else if (f3 >= f4 - f2) {
                return Math.round(f4);
            } else {
                float f6 = f4 - f;
                this.mPreSecValue = f6;
                return Math.round(f6);
            }
        }
        return Math.round(this.mProgress);
    }

    public float getProgressFloat() {
        return formatFloat(this.mProgress);
    }

    public void setOnProgressChangedListener(OnProgressChangedListener onProgressChangedListener) {
        this.mProgressListener = onProgressChangedListener;
    }

    public void setValueFormatListener(OnValueFormatListener onValueFormatListener) {
        this.mValueFormatListener = onValueFormatListener;
    }

    public void config(SignConfigBuilder signConfigBuilder) {
        this.mMin = signConfigBuilder.min;
        this.mMax = signConfigBuilder.max;
        this.mProgress = signConfigBuilder.progress;
        this.isFloatType = signConfigBuilder.floatType;
        this.mTrackSize = signConfigBuilder.trackSize;
        this.mSecondTrackSize = signConfigBuilder.secondTrackSize;
        this.mThumbRadius = signConfigBuilder.thumbRadius;
        this.mThumbRadiusOnDragging = signConfigBuilder.thumbRadiusOnDragging;
        this.mTrackColor = signConfigBuilder.trackColor;
        this.mSecondTrackColor = signConfigBuilder.secondTrackColor;
        this.mThumbColor = signConfigBuilder.thumbColor;
        this.mSectionCount = signConfigBuilder.sectionCount;
        this.isShowSectionMark = signConfigBuilder.showSectionMark;
        this.isAutoAdjustSectionMark = signConfigBuilder.autoAdjustSectionMark;
        this.isShowSectionText = signConfigBuilder.showSectionText;
        this.mSectionTextSize = signConfigBuilder.sectionTextSize;
        this.mSectionTextColor = signConfigBuilder.sectionTextColor;
        this.mSectionTextPosition = signConfigBuilder.sectionTextPosition;
        this.mSectionTextInterval = signConfigBuilder.sectionTextInterval;
        this.isShowThumbText = signConfigBuilder.showThumbText;
        this.mThumbTextSize = signConfigBuilder.thumbTextSize;
        this.mThumbTextColor = signConfigBuilder.thumbTextColor;
        this.isShowProgressInFloat = signConfigBuilder.showProgressInFloat;
        this.mAnimDuration = signConfigBuilder.animDuration;
        this.isTouchToSeek = signConfigBuilder.touchToSeek;
        this.isSeekBySection = signConfigBuilder.seekBySection;
        String[] strArr = this.mConfigBuilder.bottomSidesLabels;
        this.mSidesLabels = strArr;
        this.isSidesLabels = strArr != null && strArr.length > 0;
        this.mThumbBgAlpha = this.mConfigBuilder.thumbBgAlpha;
        this.mThumbRatio = this.mConfigBuilder.thumbRatio;
        this.isShowThumbShadow = this.mConfigBuilder.showThumbShadow;
        this.unit = this.mConfigBuilder.unit;
        this.mReverse = this.mConfigBuilder.reverse;
        this.mFormat = this.mConfigBuilder.format;
        this.mSignColor = signConfigBuilder.signColor;
        this.mSignTextSize = signConfigBuilder.signTextSize;
        this.mSignTextColor = signConfigBuilder.signTextColor;
        this.isShowSign = signConfigBuilder.showSign;
        this.mSignArrowWidth = signConfigBuilder.signArrowWidth;
        this.mSignArrowHeight = signConfigBuilder.signArrowHeight;
        this.mSignRound = signConfigBuilder.signRound;
        this.mSignHeight = signConfigBuilder.signHeight;
        this.mSignWidth = signConfigBuilder.signWidth;
        this.isShowSignBorder = signConfigBuilder.showSignBorder;
        this.mSignBorderSize = signConfigBuilder.signBorderSize;
        this.mSignBorderColor = signConfigBuilder.signBorderColor;
        this.isSignArrowAutofloat = signConfigBuilder.signArrowAutofloat;
        init();
        initConfigByPriority();
        createValueTextLayout();
        OnProgressChangedListener onProgressChangedListener = this.mProgressListener;
        if (onProgressChangedListener != null) {
            onProgressChangedListener.onProgressChanged(this, getProgress(), getProgressFloat(), false);
            this.mProgressListener.getProgressOnFinally(this, getProgress(), getProgressFloat(), false);
        }
        this.mConfigBuilder = null;
        requestLayout();
    }

    public SignConfigBuilder getConfigBuilder() {
        if (this.mConfigBuilder == null) {
            this.mConfigBuilder = new SignConfigBuilder(this);
        }
        this.mConfigBuilder.min = this.mMin;
        this.mConfigBuilder.max = this.mMax;
        this.mConfigBuilder.progress = this.mProgress;
        this.mConfigBuilder.floatType = this.isFloatType;
        this.mConfigBuilder.trackSize = this.mTrackSize;
        this.mConfigBuilder.secondTrackSize = this.mSecondTrackSize;
        this.mConfigBuilder.thumbRadius = this.mThumbRadius;
        this.mConfigBuilder.thumbRadiusOnDragging = this.mThumbRadiusOnDragging;
        this.mConfigBuilder.trackColor = this.mTrackColor;
        this.mConfigBuilder.secondTrackColor = this.mSecondTrackColor;
        this.mConfigBuilder.thumbColor = this.mThumbColor;
        this.mConfigBuilder.sectionCount = this.mSectionCount;
        this.mConfigBuilder.showSectionMark = this.isShowSectionMark;
        this.mConfigBuilder.autoAdjustSectionMark = this.isAutoAdjustSectionMark;
        this.mConfigBuilder.showSectionText = this.isShowSectionText;
        this.mConfigBuilder.sectionTextSize = this.mSectionTextSize;
        this.mConfigBuilder.sectionTextColor = this.mSectionTextColor;
        this.mConfigBuilder.sectionTextPosition = this.mSectionTextPosition;
        this.mConfigBuilder.sectionTextInterval = this.mSectionTextInterval;
        this.mConfigBuilder.showThumbText = this.isShowThumbText;
        this.mConfigBuilder.thumbTextSize = this.mThumbTextSize;
        this.mConfigBuilder.thumbTextColor = this.mThumbTextColor;
        this.mConfigBuilder.showProgressInFloat = this.isShowProgressInFloat;
        this.mConfigBuilder.animDuration = this.mAnimDuration;
        this.mConfigBuilder.touchToSeek = this.isTouchToSeek;
        this.mConfigBuilder.seekBySection = this.isSeekBySection;
        this.mConfigBuilder.bottomSidesLabels = this.mSidesLabels;
        this.mConfigBuilder.thumbBgAlpha = this.mThumbBgAlpha;
        this.mConfigBuilder.thumbRatio = this.mThumbRatio;
        this.mConfigBuilder.showThumbShadow = this.isShowThumbShadow;
        this.mConfigBuilder.unit = this.unit;
        this.mConfigBuilder.reverse = this.mReverse;
        this.mConfigBuilder.format = this.mFormat;
        this.mConfigBuilder.signColor = this.mSignColor;
        this.mConfigBuilder.signTextSize = this.mSignTextSize;
        this.mConfigBuilder.signTextColor = this.mSignTextColor;
        this.mConfigBuilder.showSign = this.isShowSign;
        this.mConfigBuilder.signArrowHeight = this.mSignArrowHeight;
        this.mConfigBuilder.signArrowWidth = this.mSignArrowWidth;
        this.mConfigBuilder.signRound = this.mSignRound;
        this.mConfigBuilder.signHeight = this.mSignHeight;
        this.mConfigBuilder.signWidth = this.mSignWidth;
        this.mConfigBuilder.showSignBorder = this.isShowSignBorder;
        this.mConfigBuilder.signBorderSize = this.mSignBorderSize;
        this.mConfigBuilder.signBorderColor = this.mSignBorderColor;
        this.mConfigBuilder.signArrowAutofloat = this.isSignArrowAutofloat;
        return this.mConfigBuilder;
    }

    @Override
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("save_instance", super.onSaveInstanceState());
        bundle.putFloat("progress", this.mProgress);
        return bundle;
    }

    @Override
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.mProgress = bundle.getFloat("progress");
            super.onRestoreInstanceState(bundle.getParcelable("save_instance"));
            setProgress(this.mProgress);
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    private String float2String(float f) {
        return String.valueOf(formatFloat(f));
    }

    private float formatFloat(float f) {
        return BigDecimal.valueOf(f).setScale(1, 4).floatValue();
    }
}
