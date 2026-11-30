/*
 * Copyright 2025 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.server.edge.gallery.ui.llmsingleturn

import androidx.compose.ui.graphics.Brush.Companion.linearGradient
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle

enum class PromptTemplateInputEditorType {
  SINGLE_SELECT
}

enum class RewriteToneType(val label: String) {
  FORMAL(label = "正式"),
  CASUAL(label = "随性"),
  FRIENDLY(label = "友好"),
  POLITE(label = "礼貌"),
  ENTHUSIASTIC(label = "热情"),
  CONCISE(label = "简洁"),
}

enum class SummarizationType(val label: String) {
  KEY_BULLET_POINT(label = "要点列表（3-5 条）"),
  SHORT_PARAGRAPH(label = "简短段落（1-2 句）"),
  CONCISE_SUMMARY(label = "精简摘要（约 50 字）"),
  HEADLINE_TITLE(label = "标题/概要"),
  ONE_SENTENCE_SUMMARY(label = "一句话总结"),
}

enum class LanguageType(val label: String) {
  CPP(label = "C++"),
  JAVA(label = "Java"),
  JAVASCRIPT(label = "JavaScript"),
  KOTLIN(label = "Kotlin"),
  PYTHON(label = "Python"),
  SWIFT(label = "Swift"),
  TYPESCRIPT(label = "TypeScript"),
}

enum class InputEditorLabel(val label: String) {
  TONE(label = "语气"),
  STYLE(label = "风格"),
  LANGUAGE(label = "语言"),
}

open class PromptTemplateInputEditor(
  open val label: String,
  open val type: PromptTemplateInputEditorType,
  open val defaultOption: String = "",
)

/** Single select that shows options in bottom sheet. */
class PromptTemplateSingleSelectInputEditor(
  override val label: String,
  val options: List<String> = listOf(),
  override val defaultOption: String = "",
) :
  PromptTemplateInputEditor(
    label = label,
    type = PromptTemplateInputEditorType.SINGLE_SELECT,
    defaultOption = defaultOption,
  )

data class PromptTemplateConfig(val inputEditors: List<PromptTemplateInputEditor> = listOf())

private val GEMINI_GRADIENT_STYLE =
  SpanStyle(
    brush = linearGradient(colors = listOf(Color(0xFF4285f4), Color(0xFF9b72cb), Color(0xFFd96570)))
  )

@Suppress("ImmutableEnum")
enum class PromptTemplateType(
  val label: String,
  val config: PromptTemplateConfig,
  val genFullPrompt: (userInput: String, inputEditorValues: Map<String, Any>) -> AnnotatedString =
    { _, _ ->
      AnnotatedString("")
    },
  val examplePrompts: List<String> = listOf(),
) {
  FREE_FORM(
    label = "自由提问",
    config = PromptTemplateConfig(),
    genFullPrompt = { userInput, _ -> AnnotatedString(userInput) },
    examplePrompts =
      listOf(
        "为一个关于“20 多岁时的友情”的播客推荐 3 个主题。",
        "列出一份基础 Logo 设计需求文档应包含的核心章节。",
        "购买智能手表前需要考虑的 3 个优点和 3 个缺点。",
        "写一句关于科技未来的简短乐观格言。",
        "为一款帮助用户识别植物的手机应用取 3 个候选名字。",
        "用两句话解释人工智能与机器学习的区别。",
        "创作一首关于小猫在阳光下打盹的简短俳句。",
        "列出 3 种用常见厨房食材让泡面更好吃的做法。",
      ),
  ),
  REWRITE_TONE(
    label = "语气改写",
    config =
      PromptTemplateConfig(
        inputEditors =
          listOf(
            PromptTemplateSingleSelectInputEditor(
              label = InputEditorLabel.TONE.label,
              options = RewriteToneType.entries.map { it.label },
              defaultOption = RewriteToneType.FORMAL.label,
            )
          )
      ),
    genFullPrompt = { userInput, inputEditorValues ->
      val tone = inputEditorValues[InputEditorLabel.TONE.label] as String
      buildAnnotatedString {
        withStyle(GEMINI_GRADIENT_STYLE) {
          append("请用${tone}的语气改写以下文本：")
        }
        append(userInput)
      }
    },
    examplePrompts =
      listOf(
        "各位同事，提醒一下明天上午 10 点开会，记得准时参加！",
        "我们的新版软件修复了若干缺陷并提升了运行性能。",
        "由于天气不好，我们决定把活动延期举办。",
        "随附您请求的文档，请查收并审阅。",
        "欢迎加入团队，请查阅入职引导资料。",
      ),
  ),
  SUMMARIZE_TEXT(
    label = "文本总结",
    config =
      PromptTemplateConfig(
        inputEditors =
          listOf(
            PromptTemplateSingleSelectInputEditor(
              label = InputEditorLabel.STYLE.label,
              options = SummarizationType.entries.map { it.label },
              defaultOption = SummarizationType.KEY_BULLET_POINT.label,
            )
          )
      ),
    genFullPrompt = { userInput, inputEditorValues ->
      val style = inputEditorValues[InputEditorLabel.STYLE.label] as String
      buildAnnotatedString {
        withStyle(GEMINI_GRADIENT_STYLE) {
          append("请按「${style}」的方式总结以下内容：")
        }
        append(userInput)
      }
    },
    examplePrompts =
      listOf(
        "新款 Pixel 手机配备了先进的相机系统，大幅提升了暗光拍摄表现与 AI 图像编辑能力。屏幕更加明亮且能效更高，搭载最新 Tensor 芯片，带来更快的处理速度与更强的安全防护，同时电池续航也得到延长，可满足大多数用户全天使用。",
        "自本周五（1 月 24 日）起，大熊猫“宝力”和“青宝”正式在史密森尼国家动物园与保护生物学研究所（NZCBI）向公众亮相。这对 3 岁的大熊猫于去年十月抵达华盛顿，在完成隔离检疫后迎来首秀。根据 NZCBI 与中国野生动物保护协会的新协议，“青宝”和“宝力”将在美国旅居十年至 2034 年 4 月。它们目前尚未成年，大熊猫通常在 4 至 7 岁之间进入性成熟期。",
      ),
  ),
  CODE_SNIPPET(
    label = "代码片段",
    config =
      PromptTemplateConfig(
        inputEditors =
          listOf(
            PromptTemplateSingleSelectInputEditor(
              label = InputEditorLabel.LANGUAGE.label,
              options = LanguageType.entries.map { it.label },
              defaultOption = LanguageType.JAVASCRIPT.label,
            )
          )
      ),
    genFullPrompt = { userInput, inputEditorValues ->
      val language = inputEditorValues[InputEditorLabel.LANGUAGE.label] as String
      buildAnnotatedString {
        withStyle(GEMINI_GRADIENT_STYLE) { append("编写一段 $language 代码实现以下需求：") }
        append(userInput)
      }
    },
    examplePrompts =
      listOf(
        "创建一个弹出“Hello, World!”的提示框。",
        "声明一个名为 appName 的不可变变量，赋值为 \"AI Gallery\"。",
        "使用 for 循环打印数字 1 到 5。",
        "编写一个返回输入整数平方的函数。",
      ),
  ),
}
