package com.mulmodify;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Map;

/**
 * @ClassName MulModifyDocContent
 * @Description TODO
 * @Author Check_Z
 * @Date 2023/2/19 17:45
 * @Version 1.0
 */
public class MulModifyDocContent {
    public String mergeVideo(Map<String, String> modifyRuleMap) {
        String returnFlag = "FAIL";
        String sourcePath = modifyRuleMap.get("SourcePath");
        String targetPath = modifyRuleMap.get("TargetPath");
        try {
            //查询目录下所有文件
            String folferName = sourcePath;
            File file = new File(folferName);
            File[] files = file.listFiles();
            //遍历获取文件夹内所有文件名称
            for (int i = 0; i < files.length; i++) {
                String fileName = files[i].getName();
                File fileAfter = null;
                String fileNameL = "";
                String fileNameR = "";
                String fi0leNameLa = "";
                if (files[i].isFile()&&files[i].getName().contains(".m3u8")) {
                    fileNameL = fileName.substring(0, fileName.indexOf("."));
                    fileNameR = fileName.substring(fileName.indexOf("."));
                    //按照自定义规则截取文件名称
                    fi0leNameLa = fileNameL;
                }

                //修改.m3u8文件内容，目录改为自己设定的目录地址
                File fileCon = new File(folferName + "\\" + fi0leNameLa + fileNameR);
                if (".m3u8".equals(fileNameR)) {
                    StringBuilder sb = new StringBuilder();
                    String enter = System.getProperty("line.separator");
                    PrintWriter pw = null;
                    int cnt = 0;
                    int rowLine = 0;
                    try {
                        BufferedReader br = new BufferedReader(new FileReader(fileCon));
                        String line;
                        for (line = br.readLine(); line != null; line = br.readLine()) {
                            rowLine++;
                            if (line.contains("file:///storage/emulated/0/Quark/Download/") || line.contains("file:///sdcard/Quark/Download/")) {
                                line = line.replace(line.substring(0, line.lastIndexOf("/")), folferName + "\\" + fi0leNameLa).replace("\\","/");
                                cnt++;
                            } else if (line.contains(":/")){
                                line = line.replace(line.substring(0, line.lastIndexOf("/")), folferName + "\\" + fi0leNameLa).replace("\\","/");
                            }
                            if (rowLine == 1) {
                                sb.append(line);
                            } else {
                                sb.append(enter).append(line);
                            }
                        }
                        pw = new PrintWriter(new FileWriter(fileCon));
                        pw.print(sb);
                    } catch (Exception e) {
                        e.printStackTrace();
                    } finally {
                        if (pw!=null){
                            pw.close();
                        }
                    }
                    runCmd(fi0leNameLa, targetPath);
                    returnFlag = "SUCCESS";
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return returnFlag;
        }
    }

    /**
     * @Author zhaofw
     * @Description //执行cmd命令
     * @Date 20:16 2023/2/19
     * @Param []
     * @return void
     **/
    public static void runCmd(String mergeFileName, String targetPath) throws Exception {
        String mergeM3u8 = " ffmpeg -allowed_extensions ALL -protocol_whitelist \"file,http,crypto,tcp\" -i " + mergeFileName + ".m3u8 -c copy " + mergeFileName + ".mp4";
        String[] commands = {"cmd.exe", "/c", " cd " + targetPath +" && " + mergeM3u8};

        ProcessBuilder simBuilder = new ProcessBuilder(commands);
        simBuilder.redirectErrorStream(true);
        Process simulation = simBuilder.start();

        BufferedReader reader = new BufferedReader(new InputStreamReader(simulation.getInputStream()));
        String line;
        while (true) {
            line = reader.readLine();
            if (line == null) {
                break;
            }
            System.out.println(line);
        }
        reader.close();
        //关闭cmd窗口
        simulation.destroy();
        String closeCom = "cmd.exe /C start wmic process where name='cmd.exe' call terminate";
        Runtime.getRuntime().exec(closeCom);
    }

}
