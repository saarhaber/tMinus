package com.saarlabs.tminus.android.widget

import android.appwidget.AppWidgetManager
import android.widget.FrameLayout
import android.widget.RemoteViews
import androidx.test.filters.SdkSuppress
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

public class WidgetLayoutTest {
    @Test
    @SdkSuppress(minSdkVersion = 31)
    public fun launcherCanInflateEveryPreviewAndLoadingLayout() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val context = instrumentation.targetContext
        val providers = AppWidgetManager.getInstance(context).installedProviders
            .filter { it.provider.packageName == context.packageName }
        assertEquals(4, providers.size)

        // Ordinary LayoutInflater accepts classes that the launcher rejects in RemoteViews.
        instrumentation.runOnMainSync {
            val host = FrameLayout(context)
            for (provider in providers) {
                for (layout in listOf(provider.previewLayout, provider.initialLayout)) {
                    assertTrue(provider.provider.className, layout != 0)
                    RemoteViews(context.packageName, layout).apply(context, host)
                }
            }
        }
    }
}
