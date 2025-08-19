# BMAD Plan

## B — Break Down
**Problem (one-liner):** Sort local .txt email files into categories (Sales, Marketing, Other) automatically using Java
**Inputs:** Local .txt email files in a directory
**Outputs:** Categorized emails sorted into Sales, Marketing, and Other folders
**Constraints:** Must work with .txt files only, simple keyword-based sorting, Java implementation
**Assumptions:** Emails are stored as .txt files locally, basic English text content, Java 8+ available
**Tasks (checkboxes):**
- [x] Create Java project structure with proper package organization
- [x] Implement EmailSorter.java main class
- [x] Create keyword-based categorization logic in Java
- [x] Implement file reading and processing using Java NIO
- [x] Create category folder creation and file copying
- [x] Add logging using Java logging framework
- [x] Create main method with command-line interface
- [x] Build executable JAR file using simple build script
- [x] Test with sample .txt email files

## M — Make MVP
**Scope of v0 (must-have only):** Basic .txt file reading, keyword matching, and file sorting into 3 folders using Java
**Definition of Done:** Can process a folder of .txt emails and sort them into Sales/Marketing/Other folders using Java
**Files to create / modify:** EmailSorter.java, CheckResults.java, build.bat, sample emails folder
**Project code location:** `project/email_categorization/`
**How to run:** `java -jar email-sorter.jar input_folder_path` (run from inside `project/email_categorization/`)

## A — Automate
**What to automate (1 small thing now):**
- [x] Simple run scripts for easy execution
- [x] Basic validation check for results
**Checks/Lint/Tests (if any):**
- `run_sorter.bat` - Windows batch script with Java detection and auto-build
- `run_sorter.ps1` - PowerShell script with better error handling and auto-build
- `CheckResults.java` - Simple validation to verify sorting worked correctly
- `build.bat` - Simple build script for compiling and creating JAR

## D — Document & Demo
**README section to add:**
# Email Categorizer MVP (Java)

A simple Java tool to automatically sort local .txt email files into categories: **Sales**, **Marketing**, and **Other**.

## Quick Start
1. Open a terminal and `cd project/email_categorization/`
2. Double-click `run_sorter.bat` (Windows) or run `run_sorter.ps1` (PowerShell)
3. The tool will automatically build and process the `sample_emails` folder
4. Check results in the `sorted_emails` folder
5. Validate: `java -cp out com.emailcategorizer.CheckResults`

## Manual Usage
```bash
# From repo root
cd project/email_categorization

# Build the project
build.bat

# Run the email sorter
java -jar email-sorter.jar <input_folder_path>

# Check results
java -cp out com.emailcategorizer.CheckResults
```

## Files Created
- `sorted_emails/Sales/` - Sales-related emails
- `sorted_emails/Marketing/` - Marketing/promotional emails  
- `sorted_emails/Other/` - Emails that don't fit other categories

**Demo steps/commands:**
1. **Setup Demo:**
   - Show the project structure: `dir` or `ls`
   - Point out the 3 sample emails in `sample_emails/`
   - Show Java source files and build configuration

2. **Build Demo:**
   - Run: `build.bat`
   - Show the generated JAR file and compiled classes
   - Explain the simple build process

3. **Run Demo:**
   - Double-click `run_sorter.bat` 
   - Watch the console output showing file processing
   - Show the created `sorted_emails` folder structure

4. **Validate Demo:**
   - Run: `java -cp out com.emailcategorizer.CheckResults`
   - Show the validation results with file counts
   - Open each category folder to display sorted files

5. **Custom Demo:**
   - Add a new .txt email to `sample_emails/`
   - Re-run the sorter to show it processes new files
   - Verify the new email appears in the correct category

**Next iteration ideas:**
- Add more sophisticated keyword detection (machine learning)
- Support for other file formats (.eml, .msg)
- Email metadata extraction (sender, date, subject)
- Custom category definitions via config file
- Batch processing of multiple folders
- Email content preview in results
- Spring Boot web interface
- Database storage for categorization history
