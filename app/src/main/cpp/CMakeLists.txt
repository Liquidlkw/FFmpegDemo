cmake_minimum_required(VERSION 3.22.1)
project("ffmpegdemo")

# 设置 FFmpeg 路径
set(FFMPEG_INCLUDE_DIR ${CMAKE_SOURCE_DIR}/include)
set(FFMPEG_LIB_DIR ${CMAKE_SOURCE_DIR}/jniLibs/${ANDROID_ABI})  # 注意目录名

# 打印调试信息
message("CMAKE_SOURCE_DIR: ${CMAKE_SOURCE_DIR}")
message("ANDROID_ABI: ${ANDROID_ABI}")
message("FFMPEG_INCLUDE_DIR: ${FFMPEG_INCLUDE_DIR}")
message("FFMPEG_LIB_DIR: ${FFMPEG_LIB_DIR}")

# 检查目录是否存在
if(EXISTS ${FFMPEG_INCLUDE_DIR})
 include_directories(${FFMPEG_INCLUDE_DIR})
 message("FFMPEG_INCLUDE_DIR found and included")
else()
 message(FATAL_ERROR "FFMPEG_INCLUDE_DIR not found: ${FFMPEG_INCLUDE_DIR}")
endif()

if(EXISTS ${FFMPEG_LIB_DIR})
 message("FFMPEG_LIB_DIR found: ${FFMPEG_LIB_DIR}")
else()
 message(FATAL_ERROR "FFMPEG_LIB_DIR not found: ${FFMPEG_LIB_DIR}")
endif()

add_library(${CMAKE_PROJECT_NAME} SHARED native-lib.cpp)

# 添加静态库
add_library(avcodec STATIC IMPORTED)
set_target_properties(avcodec PROPERTIES IMPORTED_LOCATION ${FFMPEG_LIB_DIR}/libavcodec.a)

add_library(avformat STATIC IMPORTED)
set_target_properties(avformat PROPERTIES IMPORTED_LOCATION ${FFMPEG_LIB_DIR}/libavformat.a)

add_library(avutil STATIC IMPORTED)
set_target_properties(avutil PROPERTIES IMPORTED_LOCATION ${FFMPEG_LIB_DIR}/libavutil.a)

add_library(avfilter STATIC IMPORTED)
set_target_properties(avfilter PROPERTIES IMPORTED_LOCATION ${FFMPEG_LIB_DIR}/libavfilter.a)

add_library(swresample STATIC IMPORTED)
set_target_properties(swresample PROPERTIES IMPORTED_LOCATION ${FFMPEG_LIB_DIR}/libswresample.a)

add_library(swscale STATIC IMPORTED)
set_target_properties(swscale PROPERTIES IMPORTED_LOCATION ${FFMPEG_LIB_DIR}/libswscale.a)

# 链接库
target_link_libraries(${CMAKE_PROJECT_NAME}
        avcodec
        avformat
        avutil
        avfilter
        swresample
        swscale
        android
        log)

# 添加编译选项
target_compile_options(${CMAKE_PROJECT_NAME} PRIVATE -Wall -O2)