package com.suqi8.oshin.hook.themestore

import android.content.Intent
import com.highcapable.kavaref.KavaRef.Companion.resolve
import com.highcapable.kavaref.condition.type.Modifiers
import com.highcapable.kavaref.extension.JDouble
import com.highcapable.kavaref.extension.JInteger
import com.highcapable.yukihookapi.hook.entity.YukiBaseHooker
import org.luckypray.dexkit.DexKitBridge
import java.lang.reflect.Modifier

class themestore : YukiBaseHooker() {
    override fun onHook() {
        val prefs = prefs("themestore")
        loadApp(name = "com.heytap.themestore") {
            val bridge = DexKitBridge.create(this.appInfo.sourceDir)



            //去广告
            if (prefs.getBoolean("remove_themestore_splash_ads", false)) {
                println("testMe themestore splash ad hook")
                "com.oppo.cdo.card.theme.dto.SplashDto".toClass().resolve().apply {
                    firstMethod {
                        modifiers(Modifiers.PUBLIC)
                        name = "getAdData"
                        emptyParameters()
                        returnType = "com.oppo.cdo.card.theme.dto.AdDataDto"
                    }.hook {
                        after {
                            result = null
                        }
                    }
                }

                "com.oppo.cdo.card.theme.dto.SplashDto".toClass().resolve().apply {
                    firstMethod {
                        modifiers(Modifiers.PUBLIC)
                        name = "getImage"
                        emptyParameters()
                        returnType = String::class
                    }.hook {
                        after {
                            result = null
                        }
                    }
                }

                "com.oppo.cdo.card.theme.dto.SplashDto".toClass().resolve().apply {
                    firstMethod {
                        modifiers(Modifiers.PUBLIC)
                        name = "getStartTime"
                        emptyParameters()
                        returnType = Long::class
                    }.hook {
                        after {
                            result = System.currentTimeMillis() + 86400000
                        }
                    }
                }

                "com.oppo.cdo.card.theme.dto.SplashDto".toClass().resolve().apply {
                    firstMethod {
                        modifiers(Modifiers.PUBLIC)
                        name = "getEndTime"
                        emptyParameters()
                        returnType = Long::class
                    }.hook {
                        after {
                            result = System.currentTimeMillis() - 86400000
                        }
                    }
                }
            }

            //去更新
            if (prefs.getBoolean("remove_themestore_upgrade", false)) {
                println("testMe remove_themestore_upgrade")
                "com.heytap.upgrade.UpgradeSDK".toClass().resolve().apply {
                    firstMethod {
                        modifiers(Modifiers.PUBLIC)
                        name = "checkUpgrade"
                        parameters("com.oplus.aiunit.vision.qv0")
                        returnType = Void.TYPE
                    }.hook{
                        replaceUnit {  }
                    }
                }
            }

        }
    }
}
