package com.android.support;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.Html;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.android.support.SignSeekBar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
public class Menu {
    public static final String TAG = "Mod_Menu";
    float MENU_CORNER;
    Context getContext;
    LinearLayout mCollapse;
    RelativeLayout mCollapsed;
    LinearLayout mExpanded;
    RelativeLayout mRootContainer;
    LinearLayout mSettings;
    WindowManager mWindowManager;
    LinearLayout mods;
    boolean overlayRequired;
    FrameLayout rootFrame;
    LinearLayout.LayoutParams scrlLL;
    LinearLayout.LayoutParams scrlLLExpanded;
    ScrollView scrollView;
    ImageView startimage;
    boolean stopChecking;
    WindowManager.LayoutParams vmParams;
    int TEXT_COLOR = Color.parseColor("#FFFFFFFF");
    int TEXT_COLOR_2 = Color.parseColor("#FFFFFFFF");
    int BTN_COLOR = Color.parseColor("#00D9FF");
    int MENU_BG_COLOR = Color.parseColor("#E60A0A1A");
    int MENU_FEATURE_BG_COLOR = Color.parseColor("#E60A0A1A");
    int MENU_WIDTH = 320;
    int MENU_HEIGHT = 130;
    int ICON_SIZE = 45;
    float ICON_ALPHA = 0.85f;
    int HintTxtColor = Color.parseColor("#CCCCCC");
    int ToggleON = Color.parseColor("#00D9FF");
    int ToggleOFF = Color.parseColor("#666666");
    int BtnON = Color.parseColor("#00D9FF");
    int BtnOFF = Color.parseColor("#666666");
    int CategoryBG = Color.parseColor("#1A1A2A");
    int SeekBarColor = Color.parseColor("#00D9FF");
    int SeekBarProgressColor = Color.parseColor("#00D9FF");
    int CheckBoxColor = Color.parseColor("#00D9FF");
    int RadioColor = Color.parseColor("#00D9FF");
    String NumberTxtColor = "#00D9FF";
    int POS_X = 0;
    int POS_Y = 100;

    native String[] GetFeatureList();

    native String Icon();

    native String IconWebViewData();

    native void Init(Context context, TextView textView, TextView textView2);

    native boolean IsGameLibLoaded();

    native String[] SettingsList();

    public void UIMusic(LinearLayout linearLayout, final Context context) {
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(dp(8), dp(8), dp(8), dp(8));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setGravity(17);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(dp(12), dp(12), dp(12), dp(12));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12));
        gradientDrawable.setStroke(dp(2), Color.parseColor("#00D9FF"));
        gradientDrawable.setColor(Color.parseColor("#1A1A2A"));
        linearLayout3.setBackground(gradientDrawable);
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setGravity(17);
        linearLayout4.setOrientation(0);
        final TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, dp(44), 1.0f);
        layoutParams.setMargins(dp(4), dp(4), dp(4), dp(4));
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setTextSize(Info.TEXT_SIZE);
        textView.setTypeface(null, 1);
        textView.setAllCaps(false);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(dp(8));
        gradientDrawable2.setStroke(dp(2), Color.parseColor("#00D9FF"));
        gradientDrawable2.setColor(Color.parseColor("#0A0A1A"));
        textView.setBackground(gradientDrawable2);
        textView.setPadding(dp(12), dp(10), dp(12), dp(10));
        final String saveData = Tools.getSaveData("mp3", "music");
        final ArrayList arrayList = new ArrayList();
        final MusicManager musicManager = new MusicManager(context, Info.mp3List);
        try {
            if (Info.mp3List != null) {
                JSONArray jSONArray = new JSONArray(Info.mp3List);
                textView.setText(Tools.getFileNameFromURL(jSONArray.getString(0)));
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(Tools.getFileNameFromURL(jSONArray.getString(i)));
                }
            }
            if (!saveData.equals("")) {
                JSONArray jSONArray2 = new JSONArray(saveData);
                if (textView.getText().toString().equals("")) {
                    textView.setText(Tools.getFileNameFromURL(jSONArray2.getString(0)));
                }
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    arrayList.add(Tools.getFileNameFromURL(jSONArray2.getString(i2)));
                    musicManager.addSong(jSONArray2.getString(i2));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        textView.setOnTouchListener(new AnonymousClass100000002(this, textView, context, arrayList, musicManager));
        TextView textView2 = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, dp(44), 1.0f);
        layoutParams2.setMargins(dp(4), dp(4), dp(4), dp(4));
        textView2.setLayoutParams(layoutParams2);
        textView2.setText("Thêm Nhạc");
        textView2.setGravity(17);
        textView2.setTextColor(-1);
        textView2.setTextSize(Info.TEXT_SIZE);
        textView2.setTypeface(null, 1);
        textView2.setAllCaps(false);
        textView2.setSingleLine(true);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(dp(8));
        gradientDrawable3.setStroke(dp(2), Color.parseColor("#00D9FF"));
        gradientDrawable3.setColor(Color.parseColor("#00D9FF"));
        textView2.setBackground(gradientDrawable3);
        textView2.setPadding(dp(12), dp(10), dp(12), dp(10));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                try {
                    final Dialog dialog = new Dialog(context);
                    dialog.requestWindowFeature(1);
                    dialog.setCancelable(true);
                    LinearLayout linearLayout5 = new LinearLayout(context);
                    linearLayout5.setOrientation(1);
                    linearLayout5.setPadding(this.this$0.dp(24), this.this$0.dp(20), this.this$0.dp(24), this.this$0.dp(20));
                    linearLayout5.setBackgroundColor(Color.parseColor("#0A0A1A"));
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setColor(Color.parseColor("#0A0A1A"));
                    gradientDrawable4.setCornerRadius(this.this$0.dp(16));
                    gradientDrawable4.setStroke(this.this$0.dp(2), Color.parseColor("#00D9FF"));
                    linearLayout5.setBackground(gradientDrawable4);
                    TextView textView3 = new TextView(context);
                    textView3.setText("Thêm Nhạc Từ Link");
                    textView3.setTextColor(Color.parseColor("#00D9FF"));
                    textView3.setTextSize(18);
                    Typeface typeface = null;
                    textView3.setTypeface(null, 1);
                    textView3.setGravity(17);
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = this.this$0.dp(20);
                    linearLayout5.addView(textView3, layoutParams3);
                    final EditText editText = new EditText(context);
                    editText.setPadding(this.this$0.dp(16), this.this$0.dp(14), this.this$0.dp(16), this.this$0.dp(14));
                    editText.setMaxLines(1);
                    editText.setHint("Đường Dẫn Bài Hát");
                    editText.setHintTextColor(Color.parseColor("#80FFFFFF"));
                    editText.setTextColor(-1);
                    editText.setTextSize(15.0f);
                    GradientDrawable gradientDrawable5 = new GradientDrawable();
                    gradientDrawable5.setColor(Color.parseColor("#0D1B2A"));
                    gradientDrawable5.setCornerRadius(this.this$0.dp(8));
                    gradientDrawable5.setStroke(this.this$0.dp(2), Color.parseColor("#00D9FF"));
                    editText.setBackground(gradientDrawable5);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                    ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = this.this$0.dp(20);
                    linearLayout5.addView(editText, layoutParams4);
                    LinearLayout linearLayout6 = new LinearLayout(context);
                    linearLayout6.setOrientation(0);
                    linearLayout6.setGravity(8388613);
                    Button button = new Button(context);
                    button.setText("Đóng");
                    button.setTextColor(-1);
                    float f = 14;
                    button.setTextSize(f);
                    Typeface typeface2 = null;
                    button.setTypeface(null, 1);
                    GradientDrawable gradientDrawable6 = new GradientDrawable();
                    gradientDrawable6.setColor(Color.parseColor("#666666"));
                    gradientDrawable6.setCornerRadius(this.this$0.dp(8));
                    gradientDrawable6.setStroke(this.this$0.dp(1), Color.parseColor("#00D9FF"));
                    button.setBackground(gradientDrawable6);
                    button.setPadding(this.this$0.dp(20), this.this$0.dp(10), this.this$0.dp(20), this.this$0.dp(10));
                    button.setOnClickListener(new View.OnClickListener(this) {
                        private final AnonymousClass100000005 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override
                        public void onClick(View view2) {
                            dialog.dismiss();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                    ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin = this.this$0.dp(8);
                    linearLayout6.addView(button, layoutParams5);
                    Button button2 = new Button(context);
                    button2.setText("Thêm Nhạc");
                    button2.setTextColor(-1);
                    button2.setTextSize(f);
                    Typeface typeface3 = null;
                    button2.setTypeface(null, 1);
                    GradientDrawable gradientDrawable7 = new GradientDrawable();
                    gradientDrawable7.setColor(Color.parseColor("#00D9FF"));
                    gradientDrawable7.setCornerRadius(this.this$0.dp(8));
                    gradientDrawable7.setStroke(this.this$0.dp(1), Color.parseColor("#00D9FF"));
                    button2.setBackground(gradientDrawable7);
                    button2.setPadding(this.this$0.dp(20), this.this$0.dp(10), this.this$0.dp(20), this.this$0.dp(10));
                    final String str = saveData;
                    final List list = arrayList;
                    final MusicManager musicManager2 = musicManager;
                    button2.setOnClickListener(new View.OnClickListener(this) {
                        private final AnonymousClass100000005 this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override
                        public void onClick(View view2) {
                            if (editText.getText().toString().equals("")) {
                                Tools.LogDialog("MENU", "Đường Dẫn Đuôi.mp3");
                                return;
                            }
                            if (!str.equals("")) {
                                Tools.setSaveData("mp3", Tools.addLinkToJson(str, editText.getText().toString()), "music");
                            } else {
                                JSONArray jSONArray3 = new JSONArray();
                                jSONArray3.put(editText.getText().toString());
                                Tools.setSaveData("mp3", jSONArray3.toString(), "music");
                            }
                            list.add(Tools.getFileNameFromURL(editText.getText().toString()));
                            musicManager2.addSong(editText.getText().toString());
                            dialog.dismiss();
                        }
                    });
                    linearLayout6.addView(button2);
                    linearLayout5.addView(linearLayout6);
                    dialog.setContentView(linearLayout5);
                    if (dialog.getWindow() != null) {
                        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                        WindowManager.LayoutParams layoutParams6 = new WindowManager.LayoutParams();
                        layoutParams6.copyFrom(dialog.getWindow().getAttributes());
                        ((ViewGroup.LayoutParams) layoutParams6).width = (int) (context.getResources().getDisplayMetrics().widthPixels * 0.85d);
                        ((ViewGroup.LayoutParams) layoutParams6).height = -2;
                        dialog.getWindow().setAttributes(layoutParams6);
                    }
                    dialog.show();
                } catch (Exception e2) {
                    Tools.LogDialog("Menu", new StringBuffer().append("Thêm Nhạc Lỗi\n").append(e2).toString());
                }
            }
        });
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setPadding(dp(12), dp(12), dp(12), dp(12));
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        final TextView textView3 = new TextView(context);
        textView3.setText("00:00");
        textView3.setTextColor(Color.parseColor("#00D9FF"));
        textView3.setTextSize(Info.TEXT_SIZE);
        textView3.setTypeface(null, 1);
        textView3.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) textView3.getLayoutParams();
        layoutParams3.addRule(20);
        layoutParams3.addRule(10);
        textView3.setLayoutParams(layoutParams3);
        final TextView textView4 = new TextView(context);
        textView4.setText("00:00");
        textView4.setTextColor(Color.parseColor("#CCCCCC"));
        textView4.setTextSize(Info.TEXT_SIZE);
        textView4.setTypeface(null, 1);
        textView4.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) textView4.getLayoutParams();
        layoutParams4.addRule(21);
        layoutParams4.addRule(10);
        textView4.setLayoutParams(layoutParams4);
        final SignSeekBar signSeekBar = new SignSeekBar(this.getContext);
        signSeekBar.getConfigBuilder().showSign(false).build();
        signSeekBar.setOnProgressChangedListener(new SignSeekBar.OnProgressChangedListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void getProgressOnActionUp(SignSeekBar signSeekBar2, int i3, float f) {
            }

            @Override
            public void getProgressOnFinally(SignSeekBar signSeekBar2, int i3, float f, boolean z) {
            }

            @Override
            public void onProgressChanged(SignSeekBar signSeekBar2, int i3, float f, boolean z) {
                if (z) {
                    if (musicManager.isPlaying()) {
                        musicManager.seekTo(i3);
                    } else if (musicManager.getCurrentSong() == -1) {
                        musicManager.playSong(0);
                        musicManager.seekTo(i3);
                    } else {
                        musicManager.seekTo(i3);
                        musicManager.playPausedSong();
                    }
                }
            }
        });
        relativeLayout.addView(textView3);
        relativeLayout.addView(textView4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(dp(8), dp(8), dp(8), dp(8));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setCornerRadius(dp(8));
        gradientDrawable4.setColor(Color.parseColor("#1A1A2A"));
        gradientDrawable4.setStroke(dp(1), Color.parseColor("#00D9FF"));
        imageView.setBackground(gradientDrawable4);
        new ImageDownloader(context, imageView).execute("https://hackergammer.online/assets/icon/music-back.png");
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(dp(48), dp(48));
        layoutParams5.setMargins(dp(4), 0, dp(4), 0);
        linearLayout3.addView(imageView, layoutParams5);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                musicManager.playPreviousSong();
            }
        });
        final ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setPadding(dp(8), dp(8), dp(8), dp(8));
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setCornerRadius(dp(8));
        gradientDrawable5.setColor(Color.parseColor("#00D9FF"));
        gradientDrawable5.setStroke(dp(1), Color.parseColor("#00D9FF"));
        imageView2.setBackground(gradientDrawable5);
        new ImageDownloader(context, imageView2).execute("https://hackergammer.online/assets/icon/music-pause.png");
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(dp(56), dp(56));
        layoutParams6.setMargins(dp(8), 0, dp(8), 0);
        linearLayout3.addView(imageView2, layoutParams6);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                musicManager.playPausedSong();
            }
        });
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView3.setPadding(dp(8), dp(8), dp(8), dp(8));
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setCornerRadius(dp(8));
        gradientDrawable6.setColor(Color.parseColor("#1A1A2A"));
        gradientDrawable6.setStroke(dp(1), Color.parseColor("#00D9FF"));
        imageView3.setBackground(gradientDrawable6);
        new ImageDownloader(context, imageView3).execute("https://hackergammer.online/assets/icon/music-next.png");
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(dp(48), dp(48));
        layoutParams7.setMargins(dp(4), 0, dp(4), 0);
        linearLayout3.addView(imageView3, layoutParams7);
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                musicManager.playNextSong();
            }
        });
        final Handler handler = new Handler();
        handler.post(new Runnable(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void run() {
                if (musicManager.isPlaying()) {
                    new ImageDownloader(context, imageView2).execute("https://hackergammer.online/assets/icon/music-pause.png");
                    int currentPosition = musicManager.getCurrentPosition();
                    signSeekBar.setProgress(currentPosition);
                    textView3.setText(this.this$0.formatTime(currentPosition));
                    textView4.setText(this.this$0.formatTime(musicManager.getDuration()));
                    signSeekBar.getConfigBuilder().max(musicManager.getDuration()).build();
                    textView.setText(Tools.getFileNameFromURL(musicManager.getCurrentSongUrl()).equals("null") ? "Chọn Nhạc" : Tools.getFileNameFromURL(musicManager.getCurrentSongUrl()));
                } else {
                    new ImageDownloader(context, imageView2).execute("https://hackergammer.online/assets/icon/music-play.png");
                }
                handler.postDelayed(this, 1000);
            }
        });
        linearLayout4.addView(textView);
        linearLayout4.addView(textView2);
        linearLayout2.addView(linearLayout4);
        linearLayout2.addView(relativeLayout, -1, -2);
        linearLayout2.addView(signSeekBar, -1, -2);
        linearLayout2.addView(linearLayout3, -1, dp(50));
        linearLayout.addView(linearLayout2, -1, -1);
    }

    public class AnonymousClass100000002 implements View.OnTouchListener {
        private final Menu this$0;
        private final TextView val$chonnhac;
        private final Context val$context;
        private final List val$lis;
        private final MusicManager val$musicManager;

        AnonymousClass100000002(Menu menu, TextView textView, Context context, List list, MusicManager musicManager) {
            this.this$0 = menu;
            this.val$chonnhac = textView;
            this.val$context = context;
            this.val$lis = list;
            this.val$musicManager = musicManager;
        }

        @Override
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                Menu.disableAndEnableView(this.val$chonnhac, 500);
                final CustomAdapter customAdapter = new CustomAdapter(this.val$context, 17367048, this.val$lis);
                AlertDialog.Builder builder = new AlertDialog.Builder(this.val$context);
                final MusicManager musicManager = this.val$musicManager;
                final TextView textView = this.val$chonnhac;
                builder.setSingleChoiceItems(customAdapter, 0, new DialogInterface.OnClickListener(this) {
                    private final AnonymousClass100000002 this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        musicManager.playSong(i);
                        textView.setText(customAdapter.getItem(i));
                        dialogInterface.dismiss();
                        this.this$0.this$0.rootFrame.setVisibility(0);
                    }
                });
                builder.setOnCancelListener(new DialogInterface.OnCancelListener(this) {
                    private final AnonymousClass100000002 this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override
                    public void onCancel(DialogInterface dialogInterface) {
                        this.this$0.this$0.rootFrame.setVisibility(0);
                    }
                });
                builder.show();
                this.this$0.rootFrame.setVisibility(8);
            }
            return true;
        }
    }

    public String formatTime(int i) {
        int i2 = (i / 1000) % 60;
        int i3 = (i / 60000) % 60;
        int i4 = (i / 3600000) % 24;
        return i4 > 0 ? String.format("%02d:%02d:%02d", new Integer(i4), new Integer(i3), new Integer(i2)) : String.format("%02d:%02d", new Integer(i3), new Integer(i2));
    }

    public Menu(Context context) {
        float f = 12;
        this.MENU_CORNER = f;
        this.getContext = context;
        Preferences.context = context;
        FrameLayout frameLayout = new FrameLayout(context);
        this.rootFrame = frameLayout;
        frameLayout.setOnTouchListener(onTouchListener());
        this.mRootContainer = new RelativeLayout(context);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.mCollapsed = relativeLayout;
        relativeLayout.setVisibility(0);
        this.mCollapsed.setAlpha(this.ICON_ALPHA);
        LinearLayout linearLayout = new LinearLayout(context);
        this.mExpanded = linearLayout;
        linearLayout.setVisibility(8);
        this.mExpanded.setBackgroundColor(this.MENU_BG_COLOR);
        this.mExpanded.setGravity(17);
        this.mExpanded.setOrientation(1);
        this.mExpanded.setPadding(dp(16), dp(12), dp(16), dp(12));
        this.mExpanded.setLayoutParams(new LinearLayout.LayoutParams(dp(this.MENU_WIDTH), -2));
        new GradientDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp((int) this.MENU_CORNER));
        gradientDrawable.setColor(Color.parseColor("#0A0A1A"));
        gradientDrawable.setStroke(dp(2), Color.parseColor("#00D9FF"));
        this.mExpanded.setBackground(gradientDrawable);
        ImageView imageView = new ImageView(context);
        this.startimage = imageView;
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension = (int) TypedValue.applyDimension(1, Info.ICON_SIZE, context.getResources().getDisplayMetrics());
        this.startimage.getLayoutParams().height = applyDimension;
        this.startimage.getLayoutParams().width = applyDimension;
        this.startimage.setScaleType(ImageView.ScaleType.FIT_XY);
        byte[] decode = Base64.decode(Icon(), 0);
        this.startimage.setImageBitmap(BitmapFactory.decodeByteArray(decode, 0, decode.length));
        ((ViewGroup.MarginLayoutParams) this.startimage.getLayoutParams()).topMargin = convertDipToPixels(10);
        this.startimage.setOnTouchListener(onTouchListener());
        this.startimage.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                this.this$0.mCollapsed.setVisibility(8);
                this.this$0.mExpanded.setVisibility(0);
            }
        });
        WebView webView = new WebView(context);
        webView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        int applyDimension2 = (int) TypedValue.applyDimension(1, Info.ICON_SIZE, context.getResources().getDisplayMetrics());
        webView.getLayoutParams().height = applyDimension2;
        webView.getLayoutParams().width = applyDimension2;
        webView.loadData(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("<html>").append("<head></head>").toString()).append("<body style=\"margin: 0; padding: 0\">").toString()).append("<img src=\"").toString()).append(Info.Icon).toString()).append("\" width=\"").toString()).append(Info.ICON_SIZE).toString()).append("\" height=\"").toString()).append(Info.ICON_SIZE).toString()).append("\" >").toString()).append("</body>").toString()).append("</html>").toString(), "text/html", "utf-8");
        webView.setBackgroundColor(0);
        webView.setAlpha(this.ICON_ALPHA);
        webView.setOnTouchListener(onTouchListener());
        TextView textView = new TextView(context);
        textView.setText(Build.VERSION.SDK_INT >= 23 ? "♪" : "🔧");
        textView.setTextColor(this.TEXT_COLOR);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(20.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new View.OnClickListener(this) {
            boolean settingsOpen;
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                try {
                    boolean z = !this.settingsOpen;
                    this.settingsOpen = z;
                    if (z) {
                        this.this$0.scrollView.removeView(this.this$0.mods);
                        this.this$0.scrollView.addView(this.this$0.mSettings);
                        this.this$0.scrollView.scrollTo(0, 0);
                    } else {
                        this.this$0.scrollView.removeView(this.this$0.mSettings);
                        this.this$0.scrollView.addView(this.this$0.mods);
                    }
                } catch (IllegalStateException e) {
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.mSettings = linearLayout2;
        linearLayout2.setOrientation(1);
        UIMusic(this.mSettings, context);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        relativeLayout2.setPadding(dp(8), dp(8), dp(8), dp(6));
        relativeLayout2.setVerticalGravity(16);
        TextView textView2 = new TextView(context);
        textView2.setText(Info.bidanh);
        textView2.setTextColor(Color.parseColor("#00D9FF"));
        textView2.setTextSize(Info.TEXT_SIZE + 3);
        textView2.setGravity(17);
        textView2.setTypeface(null, 1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        textView2.setLayoutParams(layoutParams2);
        TextView textView3 = new TextView(context);
        textView3.setText(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("KEY: ").append(Auth.KEY).toString()).append(" -> Hạn Sử Dụng: ").toString()).append(Auth.KeyTime).toString());
        textView3.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView3.setMarqueeRepeatLimit(-1);
        textView3.setSingleLine(true);
        textView3.setSelected(true);
        textView3.setGravity(17);
        textView3.setPadding(0, 0, 0, dp(8));
        textView3.setTextColor(Color.parseColor("#CCCCCC"));
        textView3.setTextSize(Info.TEXT_SIZE - 3);
        ScrollView scrollView = new ScrollView(context);
        this.scrollView = scrollView;
        scrollView.setBackgroundColor(0);
        this.scrollView.setPadding(0, dp(4), 0, dp(4));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.mods = linearLayout3;
        linearLayout3.setOrientation(1);
        this.mods.setPadding(0, dp(4), 0, dp(4));
        RelativeLayout relativeLayout3 = new RelativeLayout(context);
        relativeLayout3.setPadding(dp(8), dp(8), dp(8), dp(4));
        relativeLayout3.setVerticalGravity(17);
        new RelativeLayout.LayoutParams(-2, -2).addRule(9);
        Button button = new Button(context);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#666666"));
        gradientDrawable2.setStroke(dp(1), Color.parseColor("#00D9FF"));
        gradientDrawable2.setCornerRadius(dp(8));
        button.setBackground(gradientDrawable2);
        button.setText("HIDE");
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setGravity(17);
        button.setPadding(dp(16), dp(8), dp(16), dp(8));
        button.setTextColor(-1);
        button.setTextSize(f);
        button.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                this.this$0.mCollapsed.setVisibility(0);
                this.this$0.mCollapsed.setAlpha(0);
                this.this$0.mExpanded.setVisibility(8);
                Toast.makeText(view.getContext(), "(-)", 1).show();
            }
        });
        button.setOnLongClickListener(new View.OnLongClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public boolean onLongClick(View view) {
                this.this$0.mCollapsed.setVisibility(0);
                this.this$0.mCollapsed.setAlpha(0);
                this.this$0.mExpanded.setVisibility(8);
                return true;
            }
        });
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        Button button2 = new Button(context);
        button2.setLayoutParams(layoutParams3);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        layoutParams3.setMargins(dp(8), dp(4), 0, dp(4));
        gradientDrawable3.setColor(Color.parseColor("#00D9FF"));
        gradientDrawable3.setStroke(dp(1), Color.parseColor("#00D9FF"));
        gradientDrawable3.setCornerRadius(dp(8));
        button2.setBackground(gradientDrawable3);
        button2.setText("CLOSE");
        button2.setTypeface(Typeface.DEFAULT_BOLD);
        button2.setGravity(17);
        button2.setPadding(dp(16), dp(8), dp(16), dp(8));
        button2.setTextColor(-1);
        button2.setTextSize(f);
        button2.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                this.this$0.mCollapsed.setVisibility(0);
                this.this$0.mCollapsed.setAlpha(this.this$0.ICON_ALPHA);
                this.this$0.mExpanded.setVisibility(8);
            }
        });
        this.mRootContainer.addView(this.mCollapsed);
        this.mRootContainer.addView(this.mExpanded);
        if (Info.Icon == null) {
            this.mCollapsed.addView(this.startimage);
        } else {
            this.mCollapsed.addView(webView);
        }
        relativeLayout2.addView(textView2);
        relativeLayout2.addView(textView);
        this.mExpanded.addView(relativeLayout2);
        this.mExpanded.addView(textView3);
        this.scrollView.addView(this.mods);
        this.mExpanded.addView(this.scrollView, -1, dp(Info.MENU_HEIGHT - 110));
        relativeLayout3.addView(button);
        relativeLayout3.addView(button2);
        this.mExpanded.addView(relativeLayout3);
    }

    public void ShowMenu() {
        this.rootFrame.addView(this.mRootContainer);
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable(this) {
            private final Menu this$0;
            boolean viewLoaded = false;

            {
                this.this$0 = this;
            }

            @Override
            public void run() {
                if (Preferences.loadPref && !this.this$0.IsGameLibLoaded() && !this.this$0.stopChecking) {
                    if (!this.viewLoaded) {
                        Menu menu = this.this$0;
                        menu.Category(menu.mods, "Save preferences was been enabled. Waiting for game lib to be loaded...\n\nForce load menu may not apply mods instantly. You would need to reactivate them again");
                        Menu menu2 = this.this$0;
                        menu2.Button(menu2.mods, -100, "Force load menu");
                        this.viewLoaded = true;
                    }
                    handler.postDelayed(this, 600);
                    return;
                }
                this.this$0.mods.removeAllViews();
                Menu menu3 = this.this$0;
                menu3.featureList(menu3.GetFeatureList(), this.this$0.mods);
            }
        }, 500);
    }

    @SuppressLint("WrongConstant")
    public void SetWindowManagerWindowService() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT >= 26 ? 2038 : 2002, 8, -3);
        this.vmParams = layoutParams;
        layoutParams.gravity = 51;
        this.vmParams.x = this.POS_X;
        this.vmParams.y = this.POS_Y;
        WindowManager windowManager = (WindowManager) this.getContext.getSystemService("window");
        this.mWindowManager = windowManager;
        windowManager.addView(this.rootFrame, this.vmParams);
        this.overlayRequired = true;
    }

    @SuppressLint("WrongConstant")
    public void SetWindowManagerActivity() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, this.POS_X, this.POS_Y, 2, 41943304, -2);
        this.vmParams = layoutParams;
        layoutParams.gravity = 51;
        this.vmParams.x = this.POS_X;
        this.vmParams.y = this.POS_Y;
        WindowManager windowManager = ((Activity) this.getContext).getWindowManager();
        this.mWindowManager = windowManager;
        windowManager.addView(this.rootFrame, this.vmParams);
    }

    private View.OnTouchListener onTouchListener() {
        return new View.OnTouchListener(this) {
            final View collapsedView;
            final View expandedView;
            private float initialTouchX;
            private float initialTouchY;
            private int initialX;
            private int initialY;
            private final Menu this$0;

            {
                this.this$0 = this;
                this.collapsedView = this.mCollapsed;
                this.expandedView = this.mExpanded;
            }

            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        this.initialX = this.this$0.vmParams.x;
                        this.initialY = this.this$0.vmParams.y;
                        this.initialTouchX = motionEvent.getRawX();
                        this.initialTouchY = motionEvent.getRawY();
                        return true;
                    case 1:
                        int rawX = (int) (motionEvent.getRawX() - this.initialTouchX);
                        int rawY = (int) (motionEvent.getRawY() - this.initialTouchY);
                        this.this$0.mExpanded.setAlpha(1.0f);
                        this.this$0.mCollapsed.setAlpha(1.0f);
                        if (rawX < 10 && rawY < 10 && this.this$0.isViewCollapsed()) {
                            try {
                                this.collapsedView.setVisibility(8);
                                this.expandedView.setVisibility(0);
                            } catch (NullPointerException e) {
                            }
                        }
                        return true;
                    case 2:
                        this.this$0.mExpanded.setAlpha(0.5f);
                        this.this$0.mCollapsed.setAlpha(0.5f);
                        this.this$0.vmParams.x = this.initialX + ((int) (motionEvent.getRawX() - this.initialTouchX));
                        this.this$0.vmParams.y = this.initialY + ((int) (motionEvent.getRawY() - this.initialTouchY));
                        this.this$0.mWindowManager.updateViewLayout(this.this$0.rootFrame, this.this$0.vmParams);
                        return true;
                    default:
                        return false;
                }
            }
        };
    }

    public void featureList(String[] strArr, LinearLayout linearLayout) {
        boolean z;
        LinearLayout linearLayout2;
        int i;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < strArr.length; i4++) {
            String str = strArr[i4];
            if (!str.contains("_True")) {
                z = false;
            } else {
                str = str.replaceFirst("_True", "");
                z = true;
            }
            if (!str.contains("CollapseAdd_")) {
                linearLayout2 = linearLayout;
            } else {
                linearLayout2 = this.mCollapse;
                str = str.replaceFirst("CollapseAdd_", "");
            }
            String[] split = str.split("_");
            if (TextUtils.isDigitsOnly(split[0]) || split[0].matches("-[0-9]*")) {
                int parseInt = Integer.parseInt(split[0]);
                str = str.replaceFirst(new StringBuffer().append(split[0]).append("_").toString(), "");
                i = i3 + 1;
                i2 = parseInt;
            } else {
                i2 = i4 - i3;
                i = i3;
            }
            String[] split2 = str.split("_");
            String str2 = split2[0];
            if (str2.equals("Toggle")) {
                Switch(linearLayout2, i2, split2[1], z);
            } else if (str2.equals("SeekBar")) {
                SeekBar(linearLayout2, i2, split2[1], Integer.parseInt(split2[2]), Integer.parseInt(split2[3]));
            } else if (str2.equals("Button")) {
                Button(linearLayout2, i2, split2[1]);
            } else if (str2.equals("ButtonOnOff")) {
                ButtonOnOff(linearLayout2, i2, split2[1], z);
            } else if (str2.equals("Spinner")) {
                TextView(linearLayout2, split2[1]);
                Spinner(linearLayout2, i2, split2[1], split2[2]);
            } else if (str2.equals("InputText")) {
                InputText(linearLayout2, i2, split2[1]);
            } else if (str2.equals("InputValue")) {
                if (split2.length == 3) {
                    InputNum(linearLayout2, i2, split2[2], Integer.parseInt(split2[1]));
                }
                if (split2.length == 2) {
                    InputNum(linearLayout2, i2, split2[1], 0);
                }
            } else if (str2.equals("CheckBox")) {
                CheckBox(linearLayout2, i2, split2[1], z);
            } else if (str2.equals("RadioButton")) {
                RadioButton(linearLayout2, i2, split2[1], split2[2]);
            } else if (str2.equals("Collapse")) {
                Collapse(linearLayout2, split2[1], z);
                i++;
            } else if (str2.equals("ButtonLink")) {
                i++;
                ButtonLink(linearLayout2, split2[1], split2[2]);
            } else if (str2.equals("Category")) {
                i++;
                Category(linearLayout2, split2[1]);
            } else if (str2.equals("RichTextView")) {
                i++;
                TextView(linearLayout2, split2[1]);
            } else if (str2.equals("RichWebView")) {
                i++;
                WebTextView(linearLayout2, split2[1]);
            }
            i3 = i;
        }
    }

    private void Switch(LinearLayout linearLayout, final int i, final String str, boolean z) {
        final Switch r0 = new Switch(this.getContext);
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{16842912}, new int[0]}, new int[]{Color.parseColor("#666666"), this.ToggleON, this.ToggleOFF});
        try {
            r0.getThumbDrawable().setTintList(colorStateList);
            r0.getTrackDrawable().setTintList(colorStateList);
        } catch (NullPointerException e) {
            Log.d("Mod_Menu", String.valueOf(e));
        }
        r0.setText(str);
        r0.setTextColor(-1);
        r0.setPadding(dp(8), dp(6), dp(8), dp(6));
        r0.setTextSize(14);
        r0.setChecked(Preferences.loadPrefBool(str, i, z));
        r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                Preferences.changeFeatureBool(str, i, z2);
                switch (i) {
                    case -3:
                        Preferences.isExpanded = z2;
                        this.this$0.scrollView.setLayoutParams(z2 ? this.this$0.scrlLLExpanded : this.this$0.scrlLL);
                        return;
                    case -2:
                    default:
                        return;
                    case -1:
                        Preferences.with(r0.getContext()).writeBoolean(-1, z2);
                        if (z2) {
                            return;
                        }
                        Preferences.with(r0.getContext()).clear();
                        return;
                }
            }
        });
        linearLayout.addView(r0);
    }

    private void SeekBar(LinearLayout linearLayout, final int i, final String str, final int i2, int i3) {
        int i4;
        int loadPrefInt = Preferences.loadPrefInt(str, i);
        LinearLayout linearLayout2 = new LinearLayout(this.getContext);
        linearLayout2.setPadding(dp(8), dp(6), dp(8), dp(6));
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        final TextView textView = new TextView(this.getContext);
        textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.NumberTxtColor).toString()).append("'>").toString()).append(loadPrefInt == 0 ? i2 : loadPrefInt).toString()));
        textView.setTextColor(-1);
        textView.setTextSize(14);
        textView.setPadding(0, 0, 0, dp(4));
        SeekBar seekBar = new SeekBar(this.getContext);
        seekBar.setPadding(dp(8), dp(8), dp(8), dp(8));
        seekBar.setMax(i3);
        if (Build.VERSION.SDK_INT < 26) {
            i4 = i2;
        } else {
            i4 = i2;
            seekBar.setMin(i4);
        }
        if (loadPrefInt == 0) {
            loadPrefInt = i4;
        }
        seekBar.setProgress(loadPrefInt);
        seekBar.getThumb().setColorFilter(this.SeekBarColor, PorterDuff.Mode.SRC_ATOP);
        seekBar.getProgressDrawable().setColorFilter(this.SeekBarProgressColor, PorterDuff.Mode.SRC_ATOP);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override
            public void onProgressChanged(SeekBar seekBar2, int i5, boolean z) {
                int i6 = i2;
                if (i5 >= i6) {
                    i6 = i5;
                }
                seekBar2.setProgress(i6);
                String str2 = str;
                int i7 = i;
                int i8 = i2;
                if (i5 >= i8) {
                    i8 = i5;
                }
                Preferences.changeFeatureInt(str2, i7, i8);
                TextView textView2 = textView;
                StringBuffer append = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.this$0.NumberTxtColor).toString()).append("'>").toString());
                int i9 = i2;
                if (i5 < i9) {
                    i5 = i9;
                }
                textView2.setText(Html.fromHtml(append.append(i5).toString()));
            }
        });
        linearLayout2.addView(textView);
        linearLayout2.addView(seekBar);
        linearLayout.addView(linearLayout2);
    }

    public void Button(LinearLayout linearLayout, final int i, final String str) {
        Button button = new Button(this.getContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(6), dp(4), dp(6), dp(4));
        button.setLayoutParams(layoutParams);
        button.setTextColor(-1);
        button.setAllCaps(false);
        button.setText(Html.fromHtml(str));
        button.setTextSize(14);
        button.setTypeface(null, 1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.BTN_COLOR);
        gradientDrawable.setCornerRadius(dp(8));
        gradientDrawable.setStroke(dp(1), Color.parseColor("#00D9FF"));
        button.setBackground(gradientDrawable);
        button.setPadding(dp(12), dp(10), dp(12), dp(10));
        button.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                switch (i) {
                    case -100:
                        this.this$0.stopChecking = true;
                        break;
                    case -6:
                        this.this$0.scrollView.removeView(this.this$0.mSettings);
                        this.this$0.scrollView.addView(this.this$0.mods);
                        break;
                }
                Preferences.changeFeatureInt(str, i, 0);
            }
        });
        linearLayout.addView(button);
    }

    private void ButtonLink(LinearLayout linearLayout, String str, final String str2) {
        Button button = new Button(this.getContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(6), dp(4), dp(6), dp(4));
        button.setLayoutParams(layoutParams);
        button.setAllCaps(false);
        button.setTextColor(-1);
        button.setText(Html.fromHtml(str));
        button.setTextSize(14);
        button.setTypeface(null, 1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.BTN_COLOR);
        gradientDrawable.setCornerRadius(dp(8));
        gradientDrawable.setStroke(dp(1), Color.parseColor("#00D9FF"));
        button.setBackground(gradientDrawable);
        button.setPadding(dp(12), dp(10), dp(12), dp(10));
        button.setOnClickListener(new View.OnClickListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(268435456);
                intent.setData(Uri.parse(str2));
                this.this$0.getContext.startActivity(intent);
            }
        });
        linearLayout.addView(button);
    }

    private void ButtonOnOff(LinearLayout linearLayout, int i, String str, boolean z) {
        Button button = new Button(this.getContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(6), dp(4), dp(6), dp(4));
        button.setLayoutParams(layoutParams);
        button.setTextColor(-1);
        button.setAllCaps(false);
        button.setTextSize(14);
        boolean z2 = true;
        button.setTypeface(null, 1);
        String replace = str.replace("OnOff_", "");
        boolean loadPrefBool = Preferences.loadPrefBool(str, i, z);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(8));
        gradientDrawable.setStroke(dp(1), Color.parseColor("#00D9FF"));
        if (loadPrefBool) {
            button.setText(Html.fromHtml(new StringBuffer().append(replace).append(": ON").toString()));
            gradientDrawable.setColor(this.BtnON);
            z2 = false;
        } else {
            button.setText(Html.fromHtml(new StringBuffer().append(replace).append(": OFF").toString()));
            gradientDrawable.setColor(this.BtnOFF);
        }
        button.setBackground(gradientDrawable);
        button.setPadding(dp(12), dp(10), dp(12), dp(10));
        button.setOnClickListener(new View.OnClickListener(this, z2, replace, i, button) {
            boolean isOn;
            private final Menu this$0;
            private final Button val$button;
            private final int val$featNum;
            private final boolean val$finalIsOn;
            private final String val$finalfeatName;

            {
                this.this$0 = this;
                this.val$finalIsOn = z2;
                this.val$finalfeatName = replace;
                this.val$featNum = i;
                this.val$button = button;
                this.isOn = z2;
            }

            @Override
            public void onClick(View view) {
                Preferences.changeFeatureBool(this.val$finalfeatName, this.val$featNum, this.isOn);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(this.this$0.dp(8));
                gradientDrawable2.setStroke(this.this$0.dp(1), Color.parseColor("#00D9FF"));
                if (this.isOn) {
                    this.val$button.setText(Html.fromHtml(new StringBuffer().append(this.val$finalfeatName).append(": ON").toString()));
                    gradientDrawable2.setColor(this.this$0.BtnON);
                    this.isOn = false;
                } else {
                    this.val$button.setText(Html.fromHtml(new StringBuffer().append(this.val$finalfeatName).append(": OFF").toString()));
                    gradientDrawable2.setColor(this.this$0.BtnOFF);
                    this.isOn = true;
                }
                this.val$button.setBackground(gradientDrawable2);
            }
        });
        linearLayout.addView(button);
    }

    private void Spinner(LinearLayout linearLayout, final int i, String str, String str2) {
        Log.d("Mod_Menu", new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("spinner ").append(i).toString()).append(" ").toString()).append(str).toString()).append(" ").toString()).append(str2).toString());
        LinkedList linkedList = new LinkedList(Arrays.asList(str2.split(",")));
        LinearLayout linearLayout2 = new LinearLayout(this.getContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(6), dp(4), dp(6), dp(4));
        linearLayout2.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.BTN_COLOR);
        gradientDrawable.setCornerRadius(dp(8));
        gradientDrawable.setStroke(dp(1), Color.parseColor("#00D9FF"));
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setPadding(dp(4), dp(4), dp(4), dp(4));
        linearLayout2.setLayoutParams(layoutParams);
        final Spinner spinner = new Spinner(this.getContext, 1);
        spinner.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        spinner.getBackground().setColorFilter(1, PorterDuff.Mode.SRC_ATOP);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.getContext, 17367049, linkedList);
        arrayAdapter.setDropDownViewResource(17367049);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setSelection(Preferences.loadPrefInt(str, i));
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                Preferences.changeFeatureInt(spinner.getSelectedItem().toString(), i, i2);
                if (adapterView.getChildAt(0) != null) {
                    ((TextView) adapterView.getChildAt(0)).setTextColor(-1);
                }
            }
        });
        linearLayout2.addView(spinner);
        linearLayout.addView(linearLayout2);
    }

    private void InputNum(LinearLayout linearLayout, int i, String str, int i2) {
        LinearLayout linearLayout2 = new LinearLayout(this.getContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(6), dp(4), dp(6), dp(4));
        Button button = new Button(this.getContext);
        int loadPrefInt = Preferences.loadPrefInt(str, i);
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer append = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.NumberTxtColor).toString()).append("'>").toString());
        if (loadPrefInt == 0) {
            loadPrefInt = 1;
        }
        button.setText(Html.fromHtml(stringBuffer.append(append.append(loadPrefInt).toString()).append("</font>").toString()));
        button.setAllCaps(false);
        button.setLayoutParams(layoutParams);
        button.setTextColor(-1);
        button.setTextSize(14);
        button.setTypeface(null, 1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.BTN_COLOR);
        gradientDrawable.setCornerRadius(dp(8));
        gradientDrawable.setStroke(dp(1), Color.parseColor("#00D9FF"));
        button.setBackground(gradientDrawable);
        button.setPadding(dp(12), dp(10), dp(12), dp(10));
        button.setOnClickListener(new AnonymousClass100000027(this, i2, button, str, i));
        linearLayout2.addView(button);
        linearLayout.addView(linearLayout2);
    }

    public class AnonymousClass100000027 implements View.OnClickListener {
        private final Menu this$0;
        private final Button val$button;
        private final String val$featName;
        private final int val$featNum;
        private final int val$maxValue;

        AnonymousClass100000027(Menu menu, int i, Button button, String str, int i2) {
            this.this$0 = menu;
            this.val$maxValue = i;
            this.val$button = button;
            this.val$featName = str;
            this.val$featNum = i2;
        }

        @Override
        public void onClick(View view) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.this$0.getContext);
            final EditText editText = new EditText(this.this$0.getContext);
            if (this.val$maxValue != 0) {
                editText.setHint(new StringBuffer().append("Max value: ").append(this.val$maxValue).toString());
            }
            editText.setInputType(2);
            editText.setKeyListener(DigitsKeyListener.getInstance("0123456789-"));
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                private final AnonymousClass100000027 this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onFocusChange(View view2, boolean z) {
                    InputMethodManager inputMethodManager = (InputMethodManager) this.this$0.this$0.getContext.getSystemService("input_method");
                    if (z) {
                        inputMethodManager.toggleSoftInput(2, 1);
                    } else {
                        inputMethodManager.toggleSoftInput(1, 0);
                    }
                }
            });
            editText.requestFocus();
            builder.setTitle("Input number");
            builder.setView(editText);
            LinearLayout linearLayout = new LinearLayout(this.this$0.getContext);
            linearLayout.setOrientation(1);
            linearLayout.addView(editText);
            builder.setView(linearLayout);
            final int i = this.val$maxValue;
            final Button button = this.val$button;
            final String str = this.val$featName;
            final int i2 = this.val$featNum;
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener(this) {
                private final AnonymousClass100000027 this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onClick(DialogInterface dialogInterface, int i3) {
                    int i4;
                    try {
                        i4 = Integer.parseInt(TextUtils.isEmpty(editText.getText().toString()) ? "0" : editText.getText().toString());
                        int i5 = i;
                        if (i5 != 0 && i4 >= i5) {
                            i4 = i5;
                        }
                    } catch (NumberFormatException e) {
                        i4 = i;
                        if (i4 == 0) {
                            i4 = 2147483640;
                        }
                    }
                    button.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.this$0.this$0.NumberTxtColor).toString()).append("'>").toString()).append(i4).toString()).append("</font>").toString()));
                    Preferences.changeFeatureInt(str, i2, i4);
                    editText.setFocusable(false);
                }
            });
            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) {
                private final AnonymousClass100000027 this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onClick(DialogInterface dialogInterface, int i3) {
                    ((InputMethodManager) this.this$0.this$0.getContext.getSystemService("input_method")).toggleSoftInput(1, 0);
                }
            });
            if (this.this$0.overlayRequired) {
                AlertDialog create = builder.create();
                create.getWindow().setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                create.show();
                return;
            }
            builder.show();
        }
    }

    private void InputText(LinearLayout linearLayout, int i, String str) {
        LinearLayout linearLayout2 = new LinearLayout(this.getContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(6), dp(4), dp(6), dp(4));
        Button button = new Button(this.getContext);
        button.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.NumberTxtColor).toString()).append("'>").toString()).append(Preferences.loadPrefString(str, i)).toString()).append("</font>").toString()));
        button.setAllCaps(false);
        button.setLayoutParams(layoutParams);
        button.setTextColor(-1);
        button.setTextSize(14);
        button.setTypeface(null, 1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.BTN_COLOR);
        gradientDrawable.setCornerRadius(dp(8));
        gradientDrawable.setStroke(dp(1), Color.parseColor("#00D9FF"));
        button.setBackground(gradientDrawable);
        button.setPadding(dp(12), dp(10), dp(12), dp(10));
        button.setOnClickListener(new AnonymousClass100000031(this, button, str, i));
        linearLayout2.addView(button);
        linearLayout.addView(linearLayout2);
    }

    public class AnonymousClass100000031 implements View.OnClickListener {
        private final Menu this$0;
        private final Button val$button;
        private final String val$featName;
        private final int val$featNum;

        AnonymousClass100000031(Menu menu, Button button, String str, int i) {
            this.this$0 = menu;
            this.val$button = button;
            this.val$featName = str;
            this.val$featNum = i;
        }

        @Override
        public void onClick(View view) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.this$0.getContext);
            final EditText editText = new EditText(this.this$0.getContext);
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                private final AnonymousClass100000031 this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onFocusChange(View view2, boolean z) {
                    InputMethodManager inputMethodManager = (InputMethodManager) this.this$0.this$0.getContext.getSystemService("input_method");
                    if (z) {
                        inputMethodManager.toggleSoftInput(2, 1);
                    } else {
                        inputMethodManager.toggleSoftInput(1, 0);
                    }
                }
            });
            editText.requestFocus();
            builder.setTitle("Input text");
            builder.setView(editText);
            LinearLayout linearLayout = new LinearLayout(this.this$0.getContext);
            linearLayout.setOrientation(1);
            linearLayout.addView(editText);
            builder.setView(linearLayout);
            final Button button = this.val$button;
            final String str = this.val$featName;
            final int i = this.val$featNum;
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener(this) {
                private final AnonymousClass100000031 this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onClick(DialogInterface dialogInterface, int i2) {
                    String obj = editText.getText().toString();
                    button.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.this$0.this$0.NumberTxtColor).toString()).append("'>").toString()).append(obj).toString()).append("</font>").toString()));
                    Preferences.changeFeatureString(str, i, obj);
                    editText.setFocusable(false);
                }
            });
            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener(this) {
                private final AnonymousClass100000031 this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onClick(DialogInterface dialogInterface, int i2) {
                    ((InputMethodManager) this.this$0.this$0.getContext.getSystemService("input_method")).toggleSoftInput(1, 0);
                }
            });
            if (this.this$0.overlayRequired) {
                AlertDialog create = builder.create();
                create.getWindow().setType(Build.VERSION.SDK_INT >= 26 ? 2038 : 2002);
                create.show();
                return;
            }
            builder.show();
        }
    }

    private void CheckBox(LinearLayout linearLayout, final int i, final String str, boolean z) {
        final CheckBox checkBox = new CheckBox(this.getContext);
        checkBox.setText(str);
        checkBox.setTextColor(-1);
        checkBox.setTextSize(14);
        checkBox.setPadding(dp(8), dp(6), dp(8), dp(6));
        checkBox.setButtonTintList(ColorStateList.valueOf(this.CheckBoxColor));
        checkBox.setChecked(Preferences.loadPrefBool(str, i, z));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(4), dp(2), dp(4), dp(2));
        checkBox.setLayoutParams(layoutParams);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) {
            private final Menu this$0;

            {
                this.this$0 = this;
            }

            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                if (checkBox.isChecked()) {
                    Preferences.changeFeatureBool(str, i, z2);
                } else {
                    Preferences.changeFeatureBool(str, i, z2);
                }
            }
        });
        linearLayout.addView(checkBox);
    }

    private void RadioButton(LinearLayout linearLayout, final int i, final String str, String str2) {
        LinkedList linkedList = new LinkedList(Arrays.asList(str2.split(",")));
        final TextView textView = new TextView(this.getContext);
        textView.setText(new StringBuffer().append(str).append(":").toString());
        textView.setTextColor(-1);
        float f = 14;
        textView.setTextSize(f);
        textView.setPadding(dp(8), dp(4), dp(8), dp(4));
        final RadioGroup radioGroup = new RadioGroup(this.getContext);
        radioGroup.setPadding(dp(8), dp(6), dp(8), dp(6));
        boolean z = true;
        radioGroup.setOrientation(1);
        radioGroup.addView(textView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(4), dp(2), dp(4), dp(2));
        radioGroup.setLayoutParams(layoutParams);
        int i2 = 0;
        while (i2 < linkedList.size()) {
            final RadioButton radioButton = new RadioButton(this.getContext);
            final String str3 = (String) linkedList.get(i2);
            int i3 = i2;
            View.OnClickListener onClickListener = new View.OnClickListener(this) {
                private final Menu this$0;

                {
                    this.this$0 = this;
                }

                @Override
                public void onClick(View view) {
                    textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.this$0.NumberTxtColor).toString()).append("'>").toString()).append(str3).toString()));
                    Preferences.changeFeatureInt(str, i, radioGroup.indexOfChild(radioButton));
                }
            };
            System.out.println((String) linkedList.get(i3));
            radioButton.setText((String) linkedList.get(i3));
            radioButton.setTextColor(-1);
            radioButton.setTextSize(f);
            radioButton.setPadding(dp(4), dp(4), dp(4), dp(4));
            radioButton.setButtonTintList(ColorStateList.valueOf(this.RadioColor));
            radioButton.setOnClickListener(onClickListener);
            radioGroup.addView(radioButton);
            i2 = i3 + 1;
            z = true;
        }
        int loadPrefInt = Preferences.loadPrefInt(str, i);
        if (loadPrefInt > 0) {
            textView.setText(Html.fromHtml(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(str).append(": <font color='").toString()).append(this.NumberTxtColor).toString()).append("'>").toString()).append((String) linkedList.get(loadPrefInt - 1)).toString()));
            ((RadioButton) radioGroup.getChildAt(loadPrefInt)).setChecked(z);
        }
        linearLayout.addView(radioGroup);
    }

    private void Collapse(LinearLayout linearLayout, String str, boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 5, 0, 0);
        LinearLayout linearLayout2 = new LinearLayout(this.getContext);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setVerticalGravity(16);
        linearLayout2.setOrientation(1);
        LinearLayout linearLayout3 = new LinearLayout(this.getContext);
        linearLayout3.setVerticalGravity(16);
        linearLayout3.setPadding(0, 5, 0, 5);
        linearLayout3.setOrientation(1);
        linearLayout3.setBackgroundColor(Color.parseColor("#90000000"));
        linearLayout3.setVisibility(8);
        this.mCollapse = linearLayout3;
        TextView textView = new TextView(this.getContext);
        textView.setBackgroundColor(this.CategoryBG);
        textView.setText(new StringBuffer().append(new StringBuffer().append("▽ ").append(str).toString()).append(" ▽").toString());
        textView.setGravity(17);
        textView.setTextColor(this.TEXT_COLOR_2);
        textView.setTypeface(null, 1);
        textView.setPadding(0, 20, 0, 20);
        if (z) {
            linearLayout3.setVisibility(0);
            textView.setText(new StringBuffer().append(new StringBuffer().append("△ ").append(str).toString()).append(" △").toString());
        }
        textView.setOnClickListener(new View.OnClickListener(this, z, linearLayout3, textView, str) {
            boolean isChecked;
            private final Menu this$0;
            private final LinearLayout val$collapseSub;
            private final boolean val$expanded;
            private final String val$text;
            private final TextView val$textView;

            {
                this.this$0 = this;
                this.val$expanded = z;
                this.val$collapseSub = linearLayout3;
                this.val$textView = textView;
                this.val$text = str;
                this.isChecked = z;
            }

            @Override
            public void onClick(View view) {
                boolean z2 = !this.isChecked;
                this.isChecked = z2;
                if (z2) {
                    this.val$collapseSub.setVisibility(0);
                    this.val$textView.setText(new StringBuffer().append(new StringBuffer().append("△ ").append(this.val$text).toString()).append(" △").toString());
                    return;
                }
                this.val$collapseSub.setVisibility(8);
                this.val$textView.setText(new StringBuffer().append(new StringBuffer().append("▽ ").append(this.val$text).toString()).append(" ▽").toString());
            }
        });
        linearLayout2.addView(textView);
        linearLayout2.addView(linearLayout3);
        linearLayout.addView(linearLayout2);
    }

    public void Category(LinearLayout linearLayout, String str) {
        TextView textView = new TextView(this.getContext);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.CategoryBG);
        gradientDrawable.setCornerRadius(dp(6));
        gradientDrawable.setStroke(dp(1), Color.parseColor("#00D9FF"));
        textView.setBackground(gradientDrawable);
        textView.setText(Html.fromHtml(str));
        textView.setGravity(17);
        textView.setTextColor(Color.parseColor("#00D9FF"));
        textView.setTypeface(null, 1);
        textView.setTextSize(15);
        textView.setPadding(dp(8), dp(8), dp(8), dp(8));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(4), dp(6), dp(4), dp(4));
        textView.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
    }

    private void TextView(LinearLayout linearLayout, String str) {
        TextView textView = new TextView(this.getContext);
        textView.setText(Html.fromHtml(str));
        textView.setTextColor(-1);
        textView.setTextSize(14);
        textView.setPadding(dp(8), dp(6), dp(8), dp(6));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(4), dp(2), dp(4), dp(2));
        textView.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
    }

    private void WebTextView(LinearLayout linearLayout, String str) {
        WebView webView = new WebView(this.getContext);
        webView.loadData(str, "text/html", "utf-8");
        webView.setBackgroundColor(0);
        webView.setPadding(0, 5, 0, 5);
        linearLayout.addView(webView);
    }

    public boolean isViewCollapsed() {
        return this.rootFrame == null || this.mCollapsed.getVisibility() == 0;
    }

    private int convertDipToPixels(int i) {
        return (int) ((i * this.getContext.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public int dp(int i) {
        return (int) TypedValue.applyDimension(1, i, this.getContext.getResources().getDisplayMetrics());
    }

    public void setVisibility(int i) {
        FrameLayout frameLayout = this.rootFrame;
        if (frameLayout != null) {
            frameLayout.setVisibility(i);
        }
    }

    public void onDestroy() {
        FrameLayout frameLayout = this.rootFrame;
        if (frameLayout != null) {
            this.mWindowManager.removeView(frameLayout);
        }
    }

    public static void disableAndEnableView(final View view, long j) {
        view.setEnabled(false);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                view.setEnabled(true);
            }
        }, j);
    }
}
