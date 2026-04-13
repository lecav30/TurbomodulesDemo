#import "MyBatteryModule.h"

@implementation MyBatteryModule
- (void)getBatteryLevel:(RCTPromiseResolveBlock)resolve
                 reject:(RCTPromiseRejectBlock)reject
{
  UIDevice.currentDevice.batteryMonitoringEnabled = YES;
  float level = UIDevice.currentDevice.batteryLevel * 100;

  resolve(@(level));
}

- (std::shared_ptr<facebook::react::TurboModule>)getTurboModule:
    (const facebook::react::ObjCTurboModule::InitParams &)params
{
    return std::make_shared<facebook::react::NativeMyBatteryModuleSpecJSI>(params);
}

+ (NSString *)moduleName
{
  return @"MyBatteryModule";
}

@end
