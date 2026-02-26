import Foundation
import UserNotifications

@objc(CheckNotificationsPermission)
class CheckNotificationsPermission: CDVPlugin {

    @objc(isEnabled:)
    func isEnabled(command: CDVInvokedUrlCommand) {
       UNUserNotificationCenter.current().getNotificationSettings { settings in
            let isEnabled =
                settings.authorizationStatus == .authorized ||
                settings.authorizationStatus == .provisional

            DispatchQueue.main.async {
                let pluginResult = CDVPluginResult(
                    status: .ok,
                    messageAs: isEnabled
                )
                self.commandDelegate.send(pluginResult, callbackId: command.callbackId)
            }
        }
    }
}
