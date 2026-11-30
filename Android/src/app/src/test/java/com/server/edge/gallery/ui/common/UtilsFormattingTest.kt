package com.server.edge.gallery.ui.common

import org.junit.Assert.assertEquals
import org.junit.Test

class UtilsFormattingTest {
  @Test
  fun humanReadableDuration_formatsChineseUnits() {
    assertEquals("500 毫秒", 500f.humanReadableDuration())
    assertEquals("2.5 秒", 2500f.humanReadableDuration())
    assertEquals("1.5 分钟", 90_000f.humanReadableDuration())
    assertEquals("1.0 小时", 3_600_000f.humanReadableDuration())
  }

  @Test
  fun formatToHourMinSecond_formatsChineseUnits() {
    assertEquals("-", (-1L).formatToHourMinSecond())
    assertEquals("0秒", 0L.formatToHourMinSecond())
    assertEquals("1分5秒", 65_000L.formatToHourMinSecond())
    assertEquals("1小时1分1秒", 3_661_000L.formatToHourMinSecond())
  }

  @Test
  fun humanReadableSize_formatsBytesAndKilobytes() {
    assertEquals("512 B", 512L.humanReadableSize())
    assertEquals("1.5 kB", 1500L.humanReadableSize())
  }
}
