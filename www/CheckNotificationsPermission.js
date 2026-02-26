var exec = require('cordova/exec');

var CheckNotificationsPermission = {
    isEnabled: function (successCallback, errorCallback) {
        exec(successCallback, errorCallback, 'CheckNotificationsPermission', 'isEnabled', []);
    }
};

module.exports = CheckNotificationsPermission;
