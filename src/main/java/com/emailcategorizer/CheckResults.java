package com.emailcategorizer;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.StreamSupport;
import java.util.Spliterators;

/**
 * Simple check script to validate email sorting results
 */
public class CheckResults {
    
    /**
     * Check if emails were sorted correctly into category folders
     */
    private static boolean checkSortingResults() {
        Path outputDir = Paths.get("./sorted_emails");
        
        if (!Files.exists(outputDir)) {
            System.out.println("❌ ERROR: sorted_emails folder not found!");
            System.out.println("   Run the email sorter first: java -jar email-sorter.jar sample_emails");
            return false;
        }
        
        String[] categories = {"Sales", "Marketing", "Other"};
        int totalFiles = 0;
        
        System.out.println("📁 Checking email sorting results...");
        System.out.println("----------------------------------------");
        
        for (String category : categories) {
            Path categoryPath = outputDir.resolve(category);
            if (Files.exists(categoryPath)) {
                try {
                    long fileCount = Files.list(categoryPath)
                        .filter(path -> path.toString().endsWith(".txt"))
                        .count();
                    
                    totalFiles += fileCount;
                    
                    String status = fileCount > 0 ? "✅" : "❌";
                    System.out.println(status + " " + category + ": " + fileCount + " files");
                    
                    // Show file names for verification
                    if (fileCount > 0) {
                        Files.list(categoryPath)
                            .filter(path -> path.toString().endsWith(".txt"))
                            .forEach(file -> System.out.println("   📄 " + file.getFileName()));
                    }
                } catch (IOException e) {
                    System.out.println("❌ " + category + ": error reading folder");
                }
            } else {
                System.out.println("❌ " + category + ": folder not found");
            }
        }
        
        System.out.println("----------------------------------------");
        System.out.println("📊 Total files processed: " + totalFiles);
        
        // Simple validation
        if (totalFiles >= 3) {  // We expect at least 3 sample emails
            System.out.println("✅ SUCCESS: Email sorting appears to be working!");
            return true;
        } else {
            System.out.println("❌ ISSUE: Expected at least 3 files, found " + totalFiles);
            return false;
        }
    }
    
    public static void main(String[] args) {
        checkSortingResults();
    }
}
