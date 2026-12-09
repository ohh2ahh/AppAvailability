// cordova-ios 8+ warns when importing <Cordova/CDV.h>; older versions may
// not expose <Cordova/Cordova.h> to plugins, so fall back to CDV.h there.
#if __has_include(<Cordova/Cordova.h>)
#import <Cordova/Cordova.h>
#else
#import <Cordova/CDV.h>
#endif

@interface AppAvailability : CDVPlugin

- (void)checkAvailability:(CDVInvokedUrlCommand*)command;

@end