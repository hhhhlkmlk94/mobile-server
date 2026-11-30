package com.server.edge.gallery.ui.llmchat

import com.server.edge.gallery.data.ChatMessage
import org.junit.Assert.assertEquals
import org.junit.Test

class ChatSessionConvertersTest {
  @Test
  fun generateChatTitle_returnsLocalizedDefaultWhenEmpty() {
    assertEquals("新对话", generateChatTitle(emptyList()))
  }

  @Test
  fun generateChatTitle_returnsDefaultWhenOnlyAssistantMessages() {
    val messages = listOf(ChatMessage(id = "0", role = "assistant", text = "你好"))
    assertEquals("新对话", generateChatTitle(messages))
  }

  @Test
  fun generateChatTitle_truncatesAndStripsNewlines() {
    val longText = "第一行内容\n第二行内容超过三十个字符的测试文本用于验证截断行为是否正确"
    val messages = listOf(ChatMessage(id = "0", role = "user", text = longText))
    assertEquals(longText.take(30).replace("\n", " "), generateChatTitle(messages))
  }
}
