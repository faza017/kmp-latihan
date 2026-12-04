package com.example.laporkampus.platform

import java.awt.Toolkit

actual fun vibrate() {
    runCatching {
        Toolkit.getDefaultToolkit().beep()
    }
}
