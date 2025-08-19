# Email Categorizer MVP (Java)

A simple Java tool to automatically sort local .txt email files into categories: **Sales**, **Marketing**, and **Other**.

## Quick Start

1. **Double-click** `run_sorter.bat` (Windows) or run `run_sorter.ps1` (PowerShell)
2. The tool will automatically build and process the `sample_emails` folder
3. Check results in the `sorted_emails` folder
4. Run `java -cp out com.emailcategorizer.CheckResults` to validate the sorting

## Manual Usage

```bash
# Build the project
build.bat

# Run the email sorter
java -jar email-sorter.jar <input_folder_path>

# Check results
java -cp out com.emailcategorizer.CheckResults
```

## Project Structure

```
e-mail categarizer/
├── src/main/java/com/emailcategorizer/
│   ├── EmailSorter.java          # Main email sorting logic
│   └── CheckResults.java         # Validation script
├── sample_emails/                # Sample email files for testing
├── build.bat                     # Simple build script
├── run_sorter.bat               # Windows runner
├── run_sorter.ps1               # PowerShell runner
├── manifest.txt                  # JAR manifest
├── pom.xml                      # Maven config (optional)
└── BMAD.md                      # Complete project documentation
```

## Requirements

- Java 8 or higher
- Java JDK (for compilation)

## How It Works

1. **Keyword Analysis**: Analyzes email content using predefined keyword lists
2. **Categorization**: Assigns emails to Sales, Marketing, or Other based on keyword frequency
3. **File Organization**: Creates category folders and copies emails to appropriate locations
4. **Logging**: Provides detailed logging of the sorting process

## Sample Emails

The project includes sample emails to test the categorization:
- `sales_email1.txt` - Contains sales-related keywords
- `marketing_email1.txt` - Contains marketing-related keywords  
- `other_email1.txt` - Contains neither category keywords

## Output

Creates a `sorted_emails` folder with three subfolders:
- `Sales/` - Sales-related emails
- `Marketing/` - Marketing/promotional emails
- `Other/` - Emails that don't fit other categories

## For Complete Documentation

See `BMAD.md` for the complete project breakdown, implementation details, and demo steps.
