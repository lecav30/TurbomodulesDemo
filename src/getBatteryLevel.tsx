export function getBatteryLevel(): Promise<number> {
  return Promise.reject(
    new Error('getBatteryLevel is not implemented on this platform')
  );
}
