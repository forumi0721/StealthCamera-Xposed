package kr.stonecold.stealthcamera.hooks

import de.robv.android.xposed.XC_MethodReplacement
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage
import kr.stonecold.stealthcamera.common.Util
import kr.stonecold.stealthcamera.common.XposedUtil

object HookComLenovoTabCamera {
    private var tag: String = this::class.java.simpleName

    private val methodExistenceMap = mutableMapOf<String, Boolean?>()

    fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        if (lpparam.packageName == "com.lenovotab.camera") {
            hookGetCountryCode(lpparam)
        }
    }

    private fun hookGetCountryCode(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "com.lenovotab.camera.common.utils.CameraUtil"
        val methodName = "getCountryCode"
        val parameterTypes = emptyArray<Class<*>>()

        val methodKey = Util.buildMethodKey(className, methodName, *parameterTypes)
        if (methodExistenceMap[methodKey] == null) {
            Util.doesMethodExist(className, lpparam.classLoader, methodName, *parameterTypes).also {
                methodExistenceMap[methodKey] = it
                XposedUtil.xposedInfo(tag, "Method existence check for $className.$methodName: $it")
            }
        }
        if (methodExistenceMap[methodKey] != true) {
            return
        }

        XposedHelpers.findAndHookMethod(
            className,
            lpparam.classLoader,
            methodName,
            *parameterTypes,
            XC_MethodReplacement.returnConstant("US")
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }
}
