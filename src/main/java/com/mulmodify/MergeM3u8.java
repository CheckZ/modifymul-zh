package com.mulmodify;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * @ClassName MergeM3u8
 * @Description TODO
 * @Author Check_Z
 * @Date 2023/3/2 9:51
 * @Version 1.0
 */
public class MergeM3u8 {
    public static void main(String[] agrs) {
        Map<String, String> modifyRuleMap = new HashMap<>();

        // 主窗体
        JFrame frmMain = new JFrame("MFM-M3U8视频合成工具");
        // 主窗体设置大小
        frmMain.setSize(800, 300);
        // 主窗体设置位置
        frmMain.setLocation(500, 300);

        //定义标签
        JLabel lblPort = new JLabel("资源内容目录文件夹:");
        JTextField txtSourcePath = new JTextField(20);
        JButton btnSourcePath = new JButton("选择");
        btnSourcePath.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
                int option = fileChooser.showDialog(frmMain, "选择");
                System.out.println(option);
                //此处处理未选择文件夹时报错问题
                if (option==1) return;
                File file = fileChooser.getSelectedFile();
                String sourceFileName = file.getAbsolutePath();
                txtSourcePath.setText(sourceFileName);
                modifyRuleMap.put("SourcePath", sourceFileName);
            }
        });

        JLabel lblBaud = new JLabel("合成视频存放文件夹:");
        JTextField txtTargetPath = new JTextField(20);
        JButton btnTargetPath = new JButton("选择");
        btnTargetPath.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
                int option = fileChooser.showDialog(frmMain, "选择");
                System.out.println(option);
                //此处处理未选择文件夹时报错问题
                if (option==1) return;
                File file = fileChooser.getSelectedFile();
                String targetFileName = file.getAbsolutePath();
                txtTargetPath.setText(targetFileName);
                modifyRuleMap.put("TargetPath", targetFileName);
            }
        });

        lblPort.setHorizontalAlignment(SwingConstants.RIGHT);
        lblBaud.setHorizontalAlignment(SwingConstants.RIGHT);

        //定义面板
        //将北部面板定义为网格布局为1行1列
        JPanel north = new JPanel();
        north.setLayout(new GridLayout(1, 1));

        //将定义左边的面板为网格布局为3行2列
        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new GridLayout(3, 2));
        //定义流布局1 FlowLayout.LEFT ——组件的左对齐方式组件的水平间距为10像素，垂直间距为5像素
        JPanel leftPane1 = new JPanel();
        leftPane1.setBackground(Color.LIGHT_GRAY);
        leftPane1.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        leftPane1.add(lblPort);
        leftPane1.add(txtSourcePath);

        //定义流布局2
        JPanel leftPane2 = new JPanel();
        leftPane2.setBackground(Color.LIGHT_GRAY);
        leftPane2.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        leftPane2.add(lblBaud);
        leftPane2.add(txtTargetPath);

        //定义流布局3
        JPanel leftPane3 = new JPanel();
        leftPane3.setBackground(Color.LIGHT_GRAY);
        leftPane3.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton btnModifyFileName = new JButton("一键格式化文件名");
        btnModifyFileName.setBackground(Color.GREEN);
        leftPane3.add(btnModifyFileName);

        btnModifyFileName.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                File file = new File(modifyRuleMap.get("SourcePath"));
                File[] files = file.listFiles();
                if (files == null) {
                    System.out.println("请选择需修改名称的资源文件夹！");
                    return;
                }
                MulModifyDocName mulModifyDocName = new MulModifyDocName();
                String returnFlag = mulModifyDocName.modifyDocName(modifyRuleMap);
                System.out.println(returnFlag);
            }
        });

        //将3个流布局的面板，添加到3*2网格布局面板上
        left.add(leftPane1);
        left.add(leftPane2);
        left.add(leftPane3);

        //定义右边的面板为网格布局为3行2列
        JPanel right = new JPanel();
        right.setBackground(Color.LIGHT_GRAY);
        right.setOpaque(false);
        right.setLayout(new GridLayout(3, 2));

        //定义流布局1
        JPanel rightPane1 = new JPanel();
        rightPane1.setBackground(Color.LIGHT_GRAY);
        rightPane1.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
        rightPane1.add(btnSourcePath);

        //定义流布2
        JPanel rightPane2 = new JPanel();
        rightPane2.setBackground(Color.LIGHT_GRAY);
        rightPane2.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
        rightPane2.add(btnTargetPath);

        //定义流布局3
        JPanel rightPane3 = new JPanel();
        rightPane3.setBackground(Color.LIGHT_GRAY);
        rightPane2.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
        JButton btnMergeFileName = new JButton("一键合成视频");
        btnMergeFileName.setBackground(Color.YELLOW);
        rightPane3.add(btnMergeFileName);
        //合成视频
        btnMergeFileName.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                File file = new File(modifyRuleMap.get("SourcePath"));
                File[] files = file.listFiles();
                if (files == null) {
                    System.out.println("请选择需合成视频的资源文件夹！");
                    return;
                }
                MulModifyDocContent mulMergeVideo = new MulModifyDocContent();
                String returnFlag = mulMergeVideo.mergeVideo(modifyRuleMap);
                System.out.println(returnFlag);
            }
        });
        //添加三个流布局面板到3*2网络面板上
        right.add(rightPane1);
        right.add(rightPane2);
        right.add(rightPane3);
        //将左右面板添加到北边的面板上
        north.add(left);
        north.add(right);

        frmMain.setLayout(new BorderLayout());
        frmMain.add(north, BorderLayout.CENTER);

        // 关闭窗体的时候，退出程序
        frmMain.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 让窗体变得可见
        frmMain.setVisible(true);

    }
}
