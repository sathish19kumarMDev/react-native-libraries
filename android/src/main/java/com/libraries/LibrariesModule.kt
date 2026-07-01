package com.libraries

import com.facebook.react.bridge.ReactApplicationContext

class LibrariesModule(reactContext: ReactApplicationContext) :
  NativeLibrariesSpec(reactContext) {

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  companion object {
    const val NAME = NativeLibrariesSpec.NAME
  }
}
