package com.android.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
public class Titanic {
    private Animator.AnimatorListener animatorListener;
    private AnimatorSet animatorSet;
    float LEFT = 2000;
    float RIGHT = 0;
    long setDuration = 20000;

    public Animator.AnimatorListener getAnimatorListener() {
        return this.animatorListener;
    }

    public void setAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.animatorListener = animatorListener;
    }

    public void start(TitanicTextView titanicTextView) {
        final AnonymousClass100000001 anonymousClass100000001 = new AnonymousClass100000001(this, titanicTextView);
        if (!titanicTextView.isSetUp()) {
            titanicTextView.setAnimationSetupCallback(new AnimationSetupCallback(this) {
                private final Titanic this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onSetupAnimation(TitanicButton titanicButton) {
                }

                @Override
                public void onSetupAnimation(TitanicTextView titanicTextView2) {
                    anonymousClass100000001.run();
                }
            });
        } else {
            anonymousClass100000001.run();
        }
    }

    class AnonymousClass100000001 implements Runnable {
        private final Titanic this$0;
        private final TitanicTextView val$textView;

        AnonymousClass100000001(Titanic titanic, TitanicTextView titanicTextView) {
            this.this$0 = titanic;
            this.val$textView = titanicTextView;
        }

        @Override
        public void run() {
            this.val$textView.setSinking(true);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.val$textView, "maskX", this.this$0.LEFT, this.this$0.RIGHT);
            ofFloat.setRepeatCount(-1);
            ofFloat.setDuration(this.this$0.setDuration);
            long j = 0;
            ofFloat.setStartDelay(j);
            int height = this.val$textView.getHeight();
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.val$textView, "maskY", height / 2, (-height) / 2);
            ofFloat2.setRepeatCount(-1);
            ofFloat2.setRepeatMode(2);
            ofFloat2.setDuration(10000);
            ofFloat2.setStartDelay(j);
            this.this$0.animatorSet = new AnimatorSet();
            this.this$0.animatorSet.playTogether(ofFloat, ofFloat2);
            this.this$0.animatorSet.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet = this.this$0.animatorSet;
            final TitanicTextView titanicTextView = this.val$textView;
            animatorSet.addListener(new Animator.AnimatorListener(this) {
                private final AnonymousClass100000001 this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onAnimationCancel(Animator animator) {
                }

                @Override
                public void onAnimationRepeat(Animator animator) {
                }

                @Override
                public void onAnimationStart(Animator animator) {
                }

                @Override
                public void onAnimationEnd(Animator animator) {
                    titanicTextView.setSinking(false);
                    titanicTextView.postInvalidateOnAnimation();
                    this.this$0.this$0.animatorSet = null;
                }
            });
            if (this.this$0.animatorListener != null) {
                this.this$0.animatorSet.addListener(this.this$0.animatorListener);
            }
            this.this$0.animatorSet.start();
        }
    }

    public void start(TitanicButton titanicButton) {
        final AnonymousClass100000004 anonymousClass100000004 = new AnonymousClass100000004(this, titanicButton);
        if (!titanicButton.isSetUp()) {
            titanicButton.setAnimationSetupCallback(new AnimationSetupCallback(this) {
                private final Titanic this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onSetupAnimation(TitanicTextView titanicTextView) {
                }

                @Override
                public void onSetupAnimation(TitanicButton titanicButton2) {
                    anonymousClass100000004.run();
                }
            });
        } else {
            anonymousClass100000004.run();
        }
    }

    class AnonymousClass100000004 implements Runnable {
        private final Titanic this$0;
        private final TitanicButton val$Button;

        AnonymousClass100000004(Titanic titanic, TitanicButton titanicButton) {
            this.this$0 = titanic;
            this.val$Button = titanicButton;
        }

        @Override
        public void run() {
            this.val$Button.setSinking(true);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.val$Button, "maskX", this.this$0.LEFT, this.this$0.RIGHT);
            ofFloat.setRepeatCount(-1);
            ofFloat.setDuration(this.this$0.setDuration);
            long j = 0;
            ofFloat.setStartDelay(j);
            int height = this.val$Button.getHeight();
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.val$Button, "maskY", height / 2, (-height) / 2);
            ofFloat2.setRepeatCount(-1);
            ofFloat2.setRepeatMode(2);
            ofFloat2.setDuration(10000);
            ofFloat2.setStartDelay(j);
            this.this$0.animatorSet = new AnimatorSet();
            this.this$0.animatorSet.playTogether(ofFloat, ofFloat2);
            this.this$0.animatorSet.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet = this.this$0.animatorSet;
            final TitanicButton titanicButton = this.val$Button;
            animatorSet.addListener(new Animator.AnimatorListener(this) {
                private final AnonymousClass100000004 this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onAnimationCancel(Animator animator) {
                }

                @Override
                public void onAnimationRepeat(Animator animator) {
                }

                @Override
                public void onAnimationStart(Animator animator) {
                }

                @Override
                public void onAnimationEnd(Animator animator) {
                    titanicButton.setSinking(false);
                    titanicButton.postInvalidateOnAnimation();
                    this.this$0.this$0.animatorSet = null;
                }
            });
            if (this.this$0.animatorListener != null) {
                this.this$0.animatorSet.addListener(this.this$0.animatorListener);
            }
            this.this$0.animatorSet.start();
        }
    }

    public void cancel() {
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
