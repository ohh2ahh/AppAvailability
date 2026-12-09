/**
 * Removes the trailing and leading whitespace on an URL scheme and verifies it
 * is a non-empty string.
 *
 * @param {String} urlScheme the URL scheme to check.
 * @param {Function} [errorCallback] to call when the urlScheme is empty or not
 * a string. Optional.
 *
 * @returns {String} urlScheme stripped by leading and trailing whitespace or
 * undefined when it was empty or not a string.
 */
function checkUrlScheme(urlScheme, errorCallback) {
    var trimmedUrlScheme = typeof urlScheme === "string" ? urlScheme.trim() : "";
    if (!trimmedUrlScheme) {
        if (typeof errorCallback === "function") {
            errorCallback("empty or invalid urlScheme(\"" + urlScheme + "\") used.");
        }
        return;
    }
    return trimmedUrlScheme;
}

var appAvailability = {

    check: function(urlScheme, successCallback, errorCallback) {
        urlScheme = checkUrlScheme(urlScheme, errorCallback);
        // Only call the native plugin if we have valid urlScheme
        urlScheme && cordova.exec(
            successCallback,
            errorCallback,
            "AppAvailability",
            "checkAvailability",
            [urlScheme]
        );
    },
    
    checkBool: function(urlScheme, callback) {
        urlScheme = checkUrlScheme(urlScheme, function() { callback(false); });
        // Only call the native plugin if we have valid urlScheme
        urlScheme && cordova.exec(
            // Always pass real booleans: Android's native result is an info
            // object on success and "" on failure.
            function() { callback(true); },
            function() { callback(false); },
            "AppAvailability",
            "checkAvailability",
            [urlScheme]
        );
    }
    
};

module.exports = appAvailability;
