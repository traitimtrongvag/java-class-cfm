package com.android.support;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
public class MainActivity extends Activity {
    public static Context context;
    public String GameActivity = "com.unity3d.player.UnityPlayerActivity";
    public boolean hasLaunched = false;

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Start(this);
    }

    public static void Start(Context context2) {
        context = context2;
        Tools.Awake(context2);
        Login(context2);
    }

    public static void Login(final Context context2) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(context2);
            builder.setTitle(Tools.getAppName());
            builder.setCancelable(false);
            final EditText editText = new EditText(context2);
            editText.setPadding(20, 25, 20, 25);
            editText.setMaxLines(1);
            editText.setHint("Nhập Key");
            editText.setTextColor(-16777216);
            editText.setTextSize(15.0f);
            editText.addTextChangedListener(new TextWatcher() {
                @Override
                public void afterTextChanged(Editable editable) {
                }

                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String charSequence2 = charSequence.toString();
                    if (charSequence2.contains("\n")) {
                        charSequence2 = Tools.extractKey(charSequence2);
                        editText.setText(charSequence2.replace("\n", ""));
                        EditText editText2 = editText;
                        editText2.setSelection(editText2.getText().length());
                    }
                    Tools.setSaveData("USER_KEY", charSequence2, "KEY");
                }
            });
            if (Tools.getSaveData("USER_KEY", "KEY").length() > 0) {
                editText.setText(Tools.getSaveData("USER_KEY", "KEY"));
            }
            builder.setView(editText);
            builder.setPositiveButton("Đăng Nhập", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    new Auth(context2).execute(editText.getText().toString());
                }
            });
            builder.setNeutralButton("Đóng", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    System.exit(0);
                }
            });
            builder.setNegativeButton("Dán Key", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    Tools.setSaveData("USER_KEY", Tools.getClipboardText(), "KEY");
                    MainActivity.Login(context2);
                }
            });
            builder.create().show();
        } catch (Exception e) {
            Tools.LogDialog("Login", new StringBuffer().append("Báo cho admin [005]\n").append(e).toString());
        }
    }

    public static void setSaveData(String str, String str2) {
        context.getSharedPreferences("Menu", 0).edit().putString(str, str2).apply();
    }

    public static String getSaveData(String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("Menu", 0);
        return sharedPreferences.contains(str) ? sharedPreferences.getString(str, "") : "";
    }
}
