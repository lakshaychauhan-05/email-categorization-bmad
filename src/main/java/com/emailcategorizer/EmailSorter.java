package com.emailcategorizer;

import java.io.IOException;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.ConsoleHandler;
import java.util.logging.SimpleFormatter;

/**
 * Email Sorter MVP - Sorts local .txt email files into Sales, Marketing, and Other categories
 */
public class EmailSorter {
    
    private static final Logger logger = Logger.getLogger(EmailSorter.class.getName());
    
    // Define keyword lists for categorization
    private static final List<String> SALES_KEYWORDS = Arrays.asList(
        "purchase", "order", "invoice", "payment", "bill", "receipt", "transaction",
        "sales", "buy", "buying", "purchasing", "cost", "price", "amount",
        "checkout", "cart", "shopping", "product", "service", "delivery"
    );
    
    private static final List<String> MARKETING_KEYWORDS = Arrays.asList(
        "newsletter", "promotion", "offer", "campaign", "discount", "deal",
        "marketing", "advertisement", "ad", "sponsored", "special", "limited time",
        "subscribe", "sign up", "free", "trial", "webinar", "event", "launch"
    );
    
    static {
        // Configure logging
        ConsoleHandler handler = new ConsoleHandler();
        handler.setFormatter(new SimpleFormatter());
        logger.addHandler(handler);
        logger.setLevel(Level.INFO);
    }
    
    /**
     * Categorize email content based on keywords
     */
    private static String categorizeEmail(String content) {
        String contentLower = content.toLowerCase();
        
        // Count keyword matches
        long salesScore = SALES_KEYWORDS.stream()
            .filter(keyword -> contentLower.contains(keyword))
            .count();
        
        long marketingScore = MARKETING_KEYWORDS.stream()
            .filter(keyword -> contentLower.contains(keyword))
            .count();
        
        // Determine category based on highest score
        if (salesScore > marketingScore && salesScore > 0) {
            return "Sales";
        } else if (marketingScore > salesScore && marketingScore > 0) {
            return "Marketing";
        } else {
            return "Other";
        }
    }
    
    /**
     * Create category folders if they don't exist
     */
    private static void createCategoryFolders(Path outputDir) throws IOException {
        List<String> categories = Arrays.asList("Sales", "Marketing", "Other");
        
        for (String category : categories) {
            Path categoryPath = outputDir.resolve(category);
            Files.createDirectories(categoryPath);
            logger.info("Created/verified folder: " + categoryPath);
        }
    }
    
    /**
     * Sort .txt email files into categories
     */
    private static void sortEmails(Path inputDir, Path outputDir) throws IOException {
        // Verify input directory exists
        if (!Files.exists(inputDir)) {
            logger.severe("Input directory does not exist: " + inputDir);
            return;
        }
        
        // Create output directory and category folders
        Files.createDirectories(outputDir);
        createCategoryFolders(outputDir);
        
        // Process all .txt files
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(inputDir, "*.txt")) {
            int fileCount = 0;
            for (Path txtFile : stream) {
                fileCount++;
                try {
                    // Read file content
                    String content = new String(Files.readAllBytes(txtFile), StandardCharsets.UTF_8);
                    
                    // Categorize the email
                    String category = categorizeEmail(content);
                    
                    // Create destination path
                    Path destPath = outputDir.resolve(category).resolve(txtFile.getFileName());
                    
                    // Copy file to category folder
                    Files.copy(txtFile, destPath, StandardCopyOption.REPLACE_EXISTING);
                    
                    logger.info("Sorted '" + txtFile.getFileName() + "' -> " + category);
                    
                } catch (Exception e) {
                    logger.log(Level.SEVERE, "Error processing " + txtFile.getFileName(), e);
                }
            }
            
            if (fileCount == 0) {
                logger.warning("No .txt files found in " + inputDir);
            } else {
                logger.info("Found " + fileCount + " .txt files to process");
            }
        }
    }
    
    /**
     * Main method
     */
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java -jar email-sorter.jar <input_folder_path>");
            System.out.println("Example: java -jar email-sorter.jar ./emails");
            System.exit(1);
        }
        
        String inputDir = args[0];
        String outputDir = "./sorted_emails";
        
        System.out.println("Email Sorter MVP (Java)");
        System.out.println("Input: " + inputDir);
        System.out.println("Output: " + outputDir);
        System.out.println("----------------------------------------");
        
        try {
            sortEmails(Paths.get(inputDir), Paths.get(outputDir));
            System.out.println("----------------------------------------");
            System.out.println("Sorting complete! Check the 'sorted_emails' folder for results.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error during email sorting", e);
            System.exit(1);
        }
    }
}
