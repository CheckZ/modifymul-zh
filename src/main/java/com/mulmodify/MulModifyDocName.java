package com.mulmodify;

import java.io.File;
import java.util.Map;

/**
 * @ClassName MulModifyDocName
 * @Description TODO
 * @Author Check_Z
 * @Date 2023/2/19 16:32
 * @Version 1.0
 */
public class MulModifyDocName {
    public String modifyDocName(Map<String, String> modifyRuleMap) {
        String returnFlag = "FAIL";
        String sourcePath = modifyRuleMap.get("SourcePath");
        String targetPath = modifyRuleMap.get("TargetPath");
        //查询目录下所有文件
        String folferName = sourcePath;
//        String folferName = "D:\\test";

        try {
            File file = new File(folferName);
            File[] files = file.listFiles();
            //遍历获取文件夹内所有文件名称
            for (int i = 0; i < files.length; i++) {
                String fileName = files[i].getName();
                fileName = fileName.replace(" ","").replace("《","").replace("》","");
                File fileAfter = null;
                String fileNameL = "";
                String fileNameR = "";
                String fi0leNameLa = "";
                if (files[i].isDirectory()) {
                    String fileAfterDir = "";
                    if (fileName.contains(".m3u8")) {
                        fileAfterDir = fileName.substring(0, fileName.indexOf("."));
                        fileAfter = new File(folferName + "\\" + fileAfterDir);
                    } else if (fileName.contains("在线播放")) {
                        fileName = fileName.replace("-","");
                        fileAfterDir = fileName.substring(0, fileName.indexOf("在线播放"));
                        fileAfter = new File(folferName + "\\" + fileAfterDir);
                    } else if (fileName.contains("在线观看")) {
                        fileName = fileName.replace("-","");
                        fileAfterDir = fileName.substring(0, fileName.indexOf("在线观看"));
                        fileAfter = new File(folferName + "\\" + fileAfterDir);
                    } else {
                        fileAfterDir = fileName;
                        fileAfter = new File(folferName + "\\" + fileAfterDir);
                    }
                } else {
                    fileNameL = fileName.substring(0, fileName.indexOf("."));
                    if (".vdat".equals(fileName.substring(fileName.lastIndexOf(".")))){
                        fileNameR = ".m3u8";
                    } else {
                        fileNameR = fileName.substring(fileName.lastIndexOf("."));
                    }
                    //按照自定义规则截取文件名称
                    fi0leNameLa = fileNameL.replace(" ","").replace("-","");
                    //将文件拆分为文件名和文件尾缀
                    if (fileNameL.contains("详情介绍")) {
                        fi0leNameLa = fileNameL.substring(0, fileName.indexOf("详情介绍"));
                    } else if (fileNameL.contains("在线播放")) {
                        fi0leNameLa = fileNameL.substring(0, fileName.indexOf("在线播放"));
                    } else if (fileNameL.contains("在线观看")) {
                        fi0leNameLa = fileNameL.substring(0, fileName.indexOf("在线观看"));
                    }
                    fileAfter = new File(folferName + "\\" + fi0leNameLa + fileNameR);
                }
                files[i].renameTo(fileAfter);
            }
            returnFlag = "SUCCESS";
        } catch (Exception e) {
            returnFlag = "FAIL";
            e.printStackTrace();
        }
        return returnFlag;
    }

}
