package com.ohh2ahh.appavailability;

import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import android.content.pm.PackageManager;
import android.content.pm.PackageInfo;
import android.os.Build;

public class AppAvailability extends CordovaPlugin {
    // Passed to the error callback when the package isn't installed (or isn't
    // visible to the app). Same value as on iOS.
    private static final String ERROR_APP_NOT_AVAILABLE = "app_not_available";

    @Override
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if(action.equals("checkAvailability")) {
            String uri = args.getString(0);
            this.checkAvailability(uri, callbackContext);
            return true;
        }
        return false;
    }
    
    // Thanks to http://floresosvaldo.com/android-cordova-plugin-checking-if-an-app-exists
    public PackageInfo getAppPackageInfo(String uri) {
        final PackageManager pm = this.cordova.getActivity().getApplicationContext().getPackageManager();

        // Only versionName and packageName are read, so no extra flags are needed.
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                return pm.getPackageInfo(uri, PackageManager.PackageInfoFlags.of(0));
            }
            return getPackageInfoLegacy(pm, uri);
        }
        catch(PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    // getPackageInfo(String, int) is deprecated since API 33 but is the only
    // option on older devices.
    @SuppressWarnings("deprecation")
    private static PackageInfo getPackageInfoLegacy(PackageManager pm, String uri) throws PackageManager.NameNotFoundException {
        return pm.getPackageInfo(uri, 0);
    }
    
    private void checkAvailability(String uri, CallbackContext callbackContext) {

        PackageInfo info = getAppPackageInfo(uri);

        if(info != null) {
            try {
                callbackContext.success(this.convertPackageInfoToJson(info));
            } 
            catch(JSONException e) {
                callbackContext.error(e.getMessage());
            }
        }
        else {
            callbackContext.error(ERROR_APP_NOT_AVAILABLE);
        }
    }

    private JSONObject convertPackageInfoToJson(PackageInfo info) throws JSONException {
        JSONObject json = new JSONObject();
        json.put("version", info.versionName);
        json.put("appId", info.packageName);

        return json;
    }
}
