package kr.stonecold.stealthcamera.hooks

import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XC_MethodReplacement
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage
import kr.stonecold.stealthcamera.common.Util
import kr.stonecold.stealthcamera.common.XposedUtil

object HookComAndroidCamera {
    private var tag: String = this::class.java.simpleName

    private val methodExistenceMap = mutableMapOf<String, Boolean?>()

    fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        if (lpparam.packageName == "com.android.camera") {
            hookGetCountry(lpparam)
            hookGet1(lpparam)
            hookGet2(lpparam)
            hookGet3(lpparam)
        }
    }

    // 국가 코드로 판단하는 케이스
    private fun hookGetCountry(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "java.util.Locale"
        val methodName = "getCountry"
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

    // ro.miui.region 으로 판단하는 경우 (case1)
    private fun hookGet1(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "android.os.SystemProperties"
        val methodName = "get"
        val parameterTypes = arrayOf<Class<*>>(String::class.java)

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
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    if (param.args[0] == "ro.miui.region") {
                        param.result = "US"
                    }
                }
            }
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }

    // ro.miui.region 으로 판단하는 경우 (case2)
    private fun hookGet2(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "android.os.SystemProperties"
        val methodName = "get"
        val parameterTypes = arrayOf<Class<*>>(String::class.java, String::class.java)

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
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    if (param.args[0] == "ro.miui.region") {
                        param.result = "US"
                    }
                }
            }
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }

    // ro.miui.region 으로 판단하는 경우 (구버전에서 쓰임)
    private fun hookGet3(lpparam: XC_LoadPackage.LoadPackageParam?) {
        if (lpparam == null) {
            return
        }

        val className = "com.xiaomi.camera.util.SystemProperties"
        val methodName = "get"
        val parameterTypes = arrayOf<Class<*>>(String::class.java)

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
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    if (param.args[0] == "ro.miui.region") {
                        param.result = "US"
                    }
                }
            }
        )

        XposedUtil.xposedDebug(tag, "Successfully registered $className.$methodName.")
    }
}
