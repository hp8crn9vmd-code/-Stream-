package com.hp8crn9vmd.stream.dex

/** Linux evdev event codes; independent of Android platform API levels. */
internal object EvdevCodes {
    const val EV_SYN = 0
    const val EV_KEY = 1
    const val EV_ABS = 3
    const val BTN_TOUCH = 0x14a
    const val ABS_X = 0
    const val ABS_Y = 1
    const val ABS_MT_SLOT = 0x2f
    const val ABS_MT_POSITION_X = 0x35
    const val ABS_MT_POSITION_Y = 0x36
    const val ABS_MT_TRACKING_ID = 0x39
}
