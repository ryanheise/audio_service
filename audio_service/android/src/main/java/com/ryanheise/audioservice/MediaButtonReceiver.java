package com.ryanheise.audioservice;

import android.content.Context;
import android.content.Intent;

public class MediaButtonReceiver extends androidx.media.session.MediaButtonReceiver {
    public static final String ACTION_NOTIFICATION_DELETE = "com.ryanheise.audioservice.intent.action.ACTION_NOTIFICATION_DELETE";
    public static final String ACTION_NOTIFICATION_ACTION = "com.ryanheise.audioservice.intent.action.ACTION_NOTIFICATION_ACTION";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent != null && AudioService.instance != null) {
            if (ACTION_NOTIFICATION_DELETE.equals(intent.getAction())) {
                AudioService.instance.handleDeleteNotification();
                return;
            } else if (ACTION_NOTIFICATION_ACTION.equals(intent.getAction())) {
                AudioService.instance.handleNotificationAction(
                        intent.getLongExtra(AudioService.EXTRA_NOTIFICATION_ACTION, 0));
                return;
            }
        }
        super.onReceive(context, intent);
    }
}
