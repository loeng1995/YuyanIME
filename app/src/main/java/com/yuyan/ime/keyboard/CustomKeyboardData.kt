package com.yuyan.ime.keyboard

import android.view.KeyEvent
import com.yuyan.imemodule.prefs.behavior.SkbStyleMode

/**
 * 自定义 T9 键盘布局数据 - 百度风格
 * 
 * 布局结构：3 行 x 5 列
 * 
 * 第 1 行：符号 (，) + 分词 + abc + def + 删除
 * 第 2 行：符号 (.) + ghi + jkl + mno + 回车
 * 第 3 行：符号 (?) + pqrs + tuv + wxyz + 表情
 * 
 * 注意：不修改 SDK 源码，在 app 模块中定义自定义布局
 */
object CustomKeyboardData {
    
    /**
     * 百度风格 T9 布局
     * 使用 KeyCode 数组定义按键位置
     */
    val layoutT9Baidu: Map<SkbStyleMode, ArrayList<Array<Int>>> = linkedMapOf(
        SkbStyleMode.Yuyan to arrayListOf(
            // 第 1 行
            arrayOf(
                KeyEvent.KEYCODE_COMMA,        // ， 逗号 (左侧符号)
                KeyEvent.KEYCODE_APOSTROPHE,   // 分词 (')
                KeyEvent.KEYCODE_A,            // abc
                KeyEvent.KEYCODE_D,            // def
                KeyEvent.KEYCODE_DEL           // 删除
            ),
            // 第 2 行
            arrayOf(
                KeyEvent.KEYCODE_PERIOD,       // . 句号 (左侧符号)
                KeyEvent.KEYCODE_G,            // ghi
                KeyEvent.KEYCODE_J,            // jkl
                KeyEvent.KEYCODE_M,            // mno
                KeyEvent.KEYCODE_ENTER         // 回车
            ),
            // 第 3 行
            arrayOf(
                KeyEvent.KEYCODE_SLASH,        // ? 问号 (左侧符号)
                KeyEvent.KEYCODE_P,            // pqrs
                KeyEvent.KEYCODE_T,            // tuv
                KeyEvent.KEYCODE_W,            // wxyz
                KeyEvent.KEYCODE_SYM           // 表情/符号
            )
        )
    )
    
    /**
     * 获取百度风格的 T9 布局
     * @return KeyCode 数组
     */
    fun getBaiduT9Layout(): ArrayList<Array<Int>> {
        return layoutT9Baidu[SkbStyleMode.Yuyan]!!
    }
}
