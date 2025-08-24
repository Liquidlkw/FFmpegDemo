package com.example.ffmpegdemo


class FFMediaPlayer {
    companion object {
        init {
            System.loadLibrary("ffmpegdemo")
        }

        fun getFFmpegVersion(): String {
            return nativeGetFFmpegVersion()
        }

        private external fun nativeGetFFmpegVersion(): String
    }
}