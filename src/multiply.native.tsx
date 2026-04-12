import MyBatteryModule from './NativeMyBatteryModule';

export function multiply(a: number, b: number): number {
  return MyBatteryModule.multiply(a, b);
}
