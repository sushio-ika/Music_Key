package com.example.music_key

object KeyMapping {
    val KEY_NAMES1: List<String> = listOf(
        "mid1A", "mid1A#", "mid1B", "mid1C", "mid1C#", "mid1D", "mid1D#", "mid1E", "mid1F", "mid1F#", "mid1G", "mid1G#",
        "mid2A", "mid2A#", "mid2B", "mid2C", "mid2C#", "mid2D", "mid2D#", "mid2E", "mid2F", "mid2F#", "mid2G", "mid2G#",
        "hiA", "hiA#", "hiB", "hiC", "hiC#", "hiD", "hiD#", "hiE", "hiF", "hiF#", "hiG", "hiG#",
        "hihiA", "hihiA#", "hihiB", "hihiC", "hihiC#", "hihiD", "hihiD#", "hihiE", "hihiF", "hihiF#", "hihiG", "hihiG#"
    )

    var KEY_NAMES2: List<String> = listOf(
        "A2", "A2#", "B2", "C2", "C2#", "D2", "D2#", "E2", "F2", "F2#", "G2", "G2#",
        "A3", "A3#", "B3", "C3", "C3#", "D3", "D3#", "E3", "F3", "F3#", "G3", "G3#",
        "A4", "A4#", "B4", "C4", "C4#", "D4", "D4#", "E4", "F4", "F4#", "G4", "G4#",
        "A5", "A5#", "B5", "C5", "C5#", "D5", "D5#", "E5", "F5", "F5#", "G5", "G5#"
    )

    fun getKeyName(progress: Int): String
    {
        if (progress >= 0 && progress < KEY_NAMES1.size) {
            return KEY_NAMES1[progress]
        }
        return "N/A" // 範囲外の場合
    }

    fun getProgress(keyName: String): Int
    {
        val index = KEY_NAMES1.indexOf(keyName)
        return if (index != -1) index else KEY_NAMES1.size / 2 // 見つからなければ中央値を返すなど
    }
}
