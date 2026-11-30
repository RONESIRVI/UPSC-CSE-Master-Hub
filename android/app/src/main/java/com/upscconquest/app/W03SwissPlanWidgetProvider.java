package com.upscconquest.app;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

/** DESIGN 03 — Swiss Editorial Minimalist (Light 4×2): Today's Daily Plan */
public class W03SwissPlanWidgetProvider extends CSEPrepWidgetBase {
    @Override
    public void onUpdate(Context context, AppWidgetManager awm, int[] ids) {
        SharedPreferences p = getPrefs(context);
        int done = p.getInt("tasksCompleted", 0);
        int total = p.getInt("tasksTotal", 0);
        String nextTask = p.getString("nextTaskTitle", "No pending tasks");
        String nextRev = p.getString("nextRevisionTopic", "All caught up");
        int revDue = p.getInt("revisionDueCount", 0);

        for (int id : ids) {
            RemoteViews v = new RemoteViews(context.getPackageName(), R.layout.widget_w03_swiss);
            v.setTextViewText(R.id.w03_counter, done + " / " + total + " Done");
            v.setTextViewText(R.id.w03_task_1, nextTask);
            v.setTextViewText(R.id.w03_task_2, revDue > 0 ? "Revision Due: " + nextRev : "Spaced Recall: Up to date");
            v.setOnClickPendingIntent(R.id.w03_root, createDeepLinkPendingIntent(context, "home", 30));
            v.setOnClickPendingIntent(R.id.w03_btn_open, createDeepLinkPendingIntent(context, "revision", 31));
            awm.updateAppWidget(id, v);
        }
    }
}
