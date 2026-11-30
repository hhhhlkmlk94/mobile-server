package com.server.edge.gallery

import com.server.edge.gallery.data.ConfigKeys
import com.server.edge.gallery.ui.benchmark.Aggregation
import com.server.edge.gallery.ui.llmsingleturn.InputEditorLabel
import com.server.edge.gallery.ui.llmsingleturn.PromptTemplateType
import com.server.edge.gallery.ui.llmsingleturn.RewriteToneType
import com.server.edge.gallery.ui.llmsingleturn.SummarizationType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ConfigKeysAndLocalizationTest {
  @Test
  fun allConfigKeysHaveResourceLabelsAndPreserveInternalKeys() {
    val keys =
      listOf(
        ConfigKeys.MAX_TOKENS,
        ConfigKeys.TOPK,
        ConfigKeys.TOPP,
        ConfigKeys.TEMPERATURE,
        ConfigKeys.DEFAULT_MAX_TOKENS,
        ConfigKeys.DEFAULT_TOPK,
        ConfigKeys.DEFAULT_TOPP,
        ConfigKeys.DEFAULT_TEMPERATURE,
        ConfigKeys.SUPPORT_IMAGE,
        ConfigKeys.SUPPORT_AUDIO,
        ConfigKeys.SUPPORT_TINY_GARDEN,
        ConfigKeys.SUPPORT_MOBILE_ACTIONS,
        ConfigKeys.SUPPORT_THINKING,
        ConfigKeys.ENABLE_THINKING,
        ConfigKeys.MAX_RESULT_COUNT,
        ConfigKeys.USE_GPU,
        ConfigKeys.ACCELERATOR,
        ConfigKeys.VISION_ACCELERATOR,
        ConfigKeys.COMPATIBLE_ACCELERATORS,
        ConfigKeys.WARM_UP_ITERATIONS,
        ConfigKeys.BENCHMARK_ITERATIONS,
        ConfigKeys.ITERATIONS,
        ConfigKeys.THEME,
        ConfigKeys.NAME,
        ConfigKeys.MODEL_TYPE,
        ConfigKeys.MODEL,
        ConfigKeys.RESET_CONVERSATION_TURN_COUNT,
        ConfigKeys.PREFILL_TOKENS,
        ConfigKeys.DECODE_TOKENS,
        ConfigKeys.NUMBER_OF_RUNS,
      )

    for (key in keys) {
      assertNotNull("Missing labelResId for ${key.id}", key.labelResId)
    }
    // Verify internal map keys used by OpenAiServer remain unchanged.
    assertEquals("Temperature", ConfigKeys.TEMPERATURE.label)
    assertEquals("TopP", ConfigKeys.TOPP.label)
    assertEquals("TopK", ConfigKeys.TOPK.label)
    assertEquals("Max tokens", ConfigKeys.MAX_TOKENS.label)
  }

  @Test
  fun benchmarkAggregationAndPromptTemplateLabelsAreLocalized() {
    assertEquals("平均值", Aggregation.AVG.label)
    assertEquals("中位数", Aggregation.MEDIAN.label)
    assertEquals("最小值", Aggregation.MIN.label)
    assertEquals("最大值", Aggregation.MAX.label)

    assertEquals("自由提问", PromptTemplateType.FREE_FORM.label)
    assertEquals("语气改写", PromptTemplateType.REWRITE_TONE.label)
    assertEquals("文本总结", PromptTemplateType.SUMMARIZE_TEXT.label)
    assertEquals("代码片段", PromptTemplateType.CODE_SNIPPET.label)

    assertEquals("语气", InputEditorLabel.TONE.label)
    assertEquals("风格", InputEditorLabel.STYLE.label)
    assertEquals("语言", InputEditorLabel.LANGUAGE.label)

    assertTrue(RewriteToneType.entries.all { it.label.isNotBlank() })
    assertTrue(SummarizationType.entries.all { it.label.isNotBlank() })
  }
}
