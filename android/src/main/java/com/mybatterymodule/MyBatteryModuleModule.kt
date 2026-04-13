package com.mybatterymodule

import com.facebook.react.bridge.ReactApplicationContext

class MyBatteryModuleModule(reactContext: ReactApplicationContext) :
  NativeMyBatteryModuleSpec(reactContext) {

  override fun getBatteryLevel(promise: Promise) {
    val batteryStatus = reactApplicationContext.registerReceiver(
      null,
      IntentFilter(Intent.ACTION_BATTERY_CHANGED)
    )

    val level = batteryStatus?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
    val scale = batteryStatus?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1

    val percentage = level * 100 / scale.toFloat()

    promise.resolve(percentage)
  }

  companion object {
    const val NAME = NativeMyBatteryModuleSpec.NAME
  }
}
