# cordova-plugin-check-notifications-permission

A Cordova plugin for **Android** and **iOS** that checks whether push notification permissions are enabled for the app.

Returns `"true"` if notifications are enabled, or `"false"` if they are not.

## Supported Platforms

- **Android** (Java) — Uses `NotificationManagerCompat` (requires `androidx.core:core:1.6.0`)
- **iOS** (Swift 5) — Uses `UNUserNotificationCenter` + `UserNotifications.framework`

## Installation

```bash
cordova plugin add cordova-plugin-check-notifications-permission
```

Or install from a local path:

```bash
cordova plugin add /path/to/cordova-plugin-check-notifications-permission
```

## Usage

```javascript
CheckNotificationsPermission.isEnabled(
    function (result) {
        // result is "true" or "false" (string)
        if (result === "true") {
            console.log("Push notifications are ENABLED");
        } else {
            console.log("Push notifications are DISABLED");
        }
    },
    function (error) {
        console.error("Error checking notification permission: " + error);
    }
);
```

## API

### `CheckNotificationsPermission.isEnabled(successCallback, errorCallback)`

Checks if the app has push notification permission enabled.

| Parameter         | Type       | Description                                                        |
| ----------------- | ---------- | ------------------------------------------------------------------ |
| `successCallback` | `Function` | Called with `"true"` (enabled) or `"false"` (disabled) as a string |
| `errorCallback`   | `Function` | Called with an error message string if something goes wrong         |

## Platform Details

### Android

- Uses `NotificationManagerCompat.areNotificationsEnabled()` to determine if notifications are enabled.
- Works on all Android versions and accounts for both app-level and channel-level notification settings.
- Requires **AndroidX Core** (`androidx.core:core:1.6.0`), which is automatically included via `plugin.xml`.

### iOS

- Uses `UNUserNotificationCenter.getNotificationSettings()` to query the current authorization status.
- Returns `"true"` if the status is `.authorized` or `.provisional`.
- The plugin includes **hook scripts** that automatically configure Swift support (bridging header, Swift version 5.0, build settings).
- Requires the `UserNotifications.framework`, which is automatically linked via `plugin.xml`.

## Project Structure

```
cordova-plugin-check-notifications-permission/
├── plugin.xml                                  # Plugin configuration
├── package.json                                # NPM metadata
├── README.md                                   # This file
├── www/
│   └── CheckNotificationsPermission.js         # JavaScript bridge
├── src/
│   ├── android/
│   │   └── CheckNotificationsPermission.java   # Android native (Java)
│   └── ios/
│       └── CheckNotificationsPermission.swift  # iOS native (Swift)
└── hooks/
    ├── package.json                            # Hook dependencies
    ├── install_prerequisites.js                # Installs hook Node.js deps
    └── add_swift_support.js                    # Configures Xcode for Swift
```

## Example

```html
<button id="checkBtn">Check Notification Permission</button>
<p id="result"></p>

<script>
    document.getElementById("checkBtn").addEventListener("click", function () {
        CheckNotificationsPermission.isEnabled(
            function (result) {
                document.getElementById("result").textContent =
                    "Notifications enabled: " + result;
            },
            function (error) {
                document.getElementById("result").textContent = "Error: " + error;
            }
        );
    });
</script>
```

## Notes

- On **Android 13+** (API 33), apps must request `POST_NOTIFICATIONS` permission at runtime before notifications can be enabled. This plugin only **checks** the current status — it does not request permission.
- On **iOS**, if the user has never been prompted for notification permission, the result will be `"false"`. Use a separate plugin or native code to request permission first.

## License

MIT
