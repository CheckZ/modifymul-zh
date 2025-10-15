package com.utils;

import java.util.concurrent.ConcurrentHashMap;

/**
 * @ClassName CommonUtils
 * @Description TODO
 * @Author zhaofengwang
 * @Date 2024/6/20 16:03
 * @Version 1.0
 **/
public class CommonUtils {
    private static final ConcurrentHashMap<String, String> DICT_MAP = new ConcurrentHashMap<>();

    static {
        DICT_MAP.put("", "");
        DICT_MAP.put("", "");
        DICT_MAP.put("", "");
        DICT_MAP.put("", "");
        DICT_MAP.put("", "");
    }
}
