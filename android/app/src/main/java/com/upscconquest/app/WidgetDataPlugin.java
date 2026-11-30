package com.upscconquest.app;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "WidgetData")
public class WidgetDataPlugin extends Plugin {
    public static final String PREFS_NAME = "CSEPrepWidgetPrefs";

    @PluginMethod
    public void updateWidgetData(PluginCall call) {
        Context context = getContext();
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        JSObject data = call.getData();
        editor.putString("userName", data.getString("userName", "Aspirant"));
        editor.putString("targetExam", data.getString("targetExam", "UPSC CSE"));
        editor.putInt("todayMinutes", data.optInt("todayMinutes", 0));
        editor.putInt("dailyGoalHours", data.optInt("dailyGoalHours", 8));
        editor.putInt("studyStreak", data.optInt("studyStreak", 0));
        editor.putInt("daysToPrelims", data.optInt("daysToPrelims", 0));
        editor.putInt("healthPercent", data.optInt("healthPercent", 0));
        editor.putInt("syllabusPercent", data.optInt("syllabusPercent", 0));
        editor.putInt("syllabusMastered", data.optInt("syllabusMastered", 0));
        editor.putInt("syllabusTotal", data.optInt("syllabusTotal", 0));
        editor.putInt("revisionDueCount", data.optInt("revisionDueCount", 0));
        editor.putString("nextRevisionTopic", data.getString("nextRevisionTopic", "All caught up"));
        editor.putInt("tasksCompleted", data.optInt("tasksCompleted", 0));
        editor.putInt("tasksTotal", data.optInt("tasksTotal", 0));
        editor.putString("nextTaskTitle", data.getString("nextTaskTitle", "No pending tasks"));
        editor.putBoolean("timerRunning", data.optBoolean("timerRunning", false));
        editor.putInt("timerSeconds", data.optInt("timerSeconds", 0));
        editor.putString("currentSubject", data.getString("currentSubject", "General Studies"));
        editor.putString("weakAreaSubject", data.getString("weakAreaSubject", "None"));
        editor.putString("topperQuote", data.getString("topperQuote", "Consistency beats intensity."));
        editor.putLong("lastUpdated", System.currentTimeMillis());
        editor.apply();

        CSEPrepWidgetBase.refreshAllWidgets(context);

        JSObject result = new JSObject();
        result.put("synced", true);
        call.resolve(result);
    }

    @PluginMethod
    public void getPendingDeepLink(PluginCall call) {
        String target = null;
        if (getActivity() != null && getActivity().getIntent() != null) {
            Intent intent = getActivity().getIntent();
            target = intent.getStringExtra("widget_target");
            if (target == null && intent.getData() != null) {
                Uri uri = intent.getData();
                if ("upscconquest".equals(uri.getScheme())) {
                    target = uri.getQueryParameter("target");
                }
            }
            if (target != null && !target.isEmpty()) {
                intent.removeExtra("widget_target");
                intent.setData(null);
            }
        }
        JSObject result = new JSObject();
        result.put("target", target != null ? target : "");
        call.resolve(result);
    }
}
