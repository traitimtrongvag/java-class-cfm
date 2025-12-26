package com.android.support;

import android.graphics.Color;
import android.widget.Toast;
import org.json.JSONException;
import org.json.JSONObject;
public class Info {
    public static String Icon;
    public static String gameName;
    public static String mp3List;
    public static String phienban;
    public static String TAG = "INFO";
    public static boolean isAwake = false;
    public static String Telegram = "@channelhoanmegame";
    public static String Daimon = "hmgteam.net";
    public static String User = "vipadmin";
    public static String Package = "";
    public static String bidanh = "HACK";
    public static int BODER = 10;
    public static int TEXT_SIZE = 12;
    public static int ICON_SIZE = 60;
    public static int MENU_WIDTH = 350;
    public static int MENU_HEIGHT = 300;
    public static int BACKGROUND1_COLOR = -16777216;
    public static int BACKGROUND2_COLOR = -11382190;
    public static int COLOR_TITLE = -1;
    public static int TOGGLE_TEXT_COLOR = -1;

    public static void Awake(JSONObject jSONObject) {
        try {
            bidanh = jSONObject.getString("bidanh");
            gameName = jSONObject.getString("gameName");
            phienban = jSONObject.getString("phienban");
            Icon = jSONObject.getString("icon");
            mp3List = jSONObject.getString("mp3");
            try {
                BODER = Integer.parseInt(jSONObject.getString("boder"));
                ICON_SIZE = Integer.parseInt(jSONObject.getString("icon_size"));
                TEXT_SIZE = Integer.parseInt(jSONObject.getString("text_size"));
                MENU_WIDTH = Integer.parseInt(jSONObject.getString("menu_width"));
                MENU_HEIGHT = Integer.parseInt(jSONObject.getString("menu_height"));
            } catch (Exception e) {
                Tools.LogDialog(TAG, new StringBuffer().append("").append(e).toString());
            }
            try {
                BACKGROUND1_COLOR = Color.parseColor(new StringBuffer().append("#").append(jSONObject.getString("background1_color")).toString());
                BACKGROUND2_COLOR = Color.parseColor(new StringBuffer().append("#").append(jSONObject.getString("background2_color")).toString());
                COLOR_TITLE = Color.parseColor(new StringBuffer().append("#").append(jSONObject.getString("color_title")).toString());
                TOGGLE_TEXT_COLOR = Color.parseColor(new StringBuffer().append("#").append(jSONObject.getString("toggle_text_color")).toString());
            } catch (Exception e2) {
                Tools.LogDialog(TAG, new StringBuffer().append("").append(e2).toString());
            }
        } catch (JSONException e3) {
            Toast.makeText(Tools.context, new StringBuffer().append("").append(e3).toString(), 0).show();
        }
    }
}
