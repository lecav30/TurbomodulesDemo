package com.mybatterymodule

import com.facebook.react.bridge.ReactApplicationContext

class MyBatteryModuleModule(reactContext: ReactApplicationContext) :
  NativeMyBatteryModuleSpec(reactContext) {

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  companion object {
    const val NAME = NativeMyBatteryModuleSpec.NAME
  }
}
