package com.mulmodify;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * @ClassName tes
 * @Description TODO
 * @Author zhaofengwang
 * @Date 2024/6/27 20:31
 * @Version 1.0
 **/
    public class FolderRenamer {
        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> createAndShowGUI());
        }

        private static void createAndShowGUI() {
            JFrame frame = new JFrame("文件夹重命名工具");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 200);

            Container contentPane = frame.getContentPane();
            contentPane.setLayout(new FlowLayout());

            JButton uploadButton = new JButton("上传文件夹");
            JTextField folderPathField = new JTextField(20);
            JTextField renameRuleField = new JTextField(20);
            JButton renameButton = new JButton("批量修改文件夹名称");

            contentPane.add(uploadButton);
            contentPane.add(folderPathField);
            contentPane.add(renameRuleField);
            contentPane.add(renameButton);

            uploadButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JFileChooser fileChooser = new JFileChooser();
                    fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                    int returnValue = fileChooser.showOpenDialog(null);
                    if (returnValue == JFileChooser.APPROVE_OPTION) {
                        folderPathField.setText(fileChooser.getSelectedFile().getAbsolutePath());
                    }
                }
            });

            renameButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String folderPath = folderPathField.getText();
                    String renameRule = renameRuleField.getText();
                    if (!folderPath.isEmpty() && !renameRule.isEmpty()) {
                        renameFolder(folderPath, renameRule);
                    } else {
                        JOptionPane.showMessageDialog(frame, "请输入有效的文件夹路径和重命名规则");
                    }
                }
            });

            frame.setVisible(true);
        }

        private static void renameFolder(String folderPath, String renameRule) {
            File folder = new File(folderPath);
            if (folder.isDirectory()) {
                File[] files = folder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        if (file.isFile()) {
                            String oldName = file.getName();
                            String newName = oldName.replaceAll(renameRule, "");
                            Path sourcePath = Paths.get(folderPath, oldName);
                            Path targetPath = Paths.get(folderPath, newName);
                            try {
                                Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }
                        }
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "请选择一个有效的文件夹");
            }
        }
    }