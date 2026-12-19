package com.saarlabs.tminus.android.widget

import com.saarlabs.tminus.model.response.MbtaAlertSummary
import org.junit.Assert.assertEquals
import org.junit.Test

public class AlertsForWidgetTest {
    @Test
    public fun disruptionsStayVisibleEvenWhenNoticesFillTheWidget() {
        val notices = (1..9).map { MbtaAlertSummary("n$it", "Parking", "NOTICE") }
        val delay = MbtaAlertSummary("d", "Delayed", "DELAY")
        val closure = MbtaAlertSummary("c", "Closed", "STATION_CLOSURE")

        assertEquals(listOf(delay, closure) + notices.take(6), alertsForWidget(notices + listOf(delay, delay, closure)))
    }
}
