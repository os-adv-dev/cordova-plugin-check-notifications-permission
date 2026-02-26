package com.nichesoft.checknotificationspermission;

import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import androidx.core.app.NotificationManagerCompat;
import android.os.Build;
import android.content.pm.PackageManager;
import androidx.core.content.ContextCompat;

public class CheckNotificationsPermission extends CordovaPlugin {

    @Override
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if ("isEnabled".equals(action)) {
            this.isNotificationEnabled(callbackContext);
            return true;
        }
        return false;
    }

    private void isNotificationEnabled(CallbackContext callbackContext) {
        try {
            boolean enabled;
    
            if (Build.VERSION.SDK_INT >= 33) {
                enabled = ContextCompat.checkSelfPermission(
                    cordova.getActivity(),
                    "android.permission.POST_NOTIFICATIONS"
                ) == PackageManager.PERMISSION_GRANTED;
            } else {
                NotificationManagerCompat nm =
                    NotificationManagerCompat.from(cordova.getActivity());
                enabled = nm.areNotificationsEnabled();
            }
    
            callbackContext.sendPluginResult(
                new PluginResult(PluginResult.Status.OK, enabled)
            );
    
        } catch (Exception e) {
            callbackContext.error("Error checking notification permission: " + e.getMessage());
        }
    }
}
