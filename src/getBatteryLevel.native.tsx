import MyBatteryModule from './NativeMyBatteryModule';

export function getBatteryLevel(): Promise<number> {
  return MyBatteryModule.getBatteryLevel();
}
