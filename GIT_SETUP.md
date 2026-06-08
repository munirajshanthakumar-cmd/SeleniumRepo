# Git Repository Setup Guide

This guide will help you initialize and push this Selenium POM Framework to GitHub.

## 📋 Prerequisites

- Git installed on your system
- GitHub account created
- Repository created on GitHub (or ready to create)

## 🚀 Quick Setup (3 Steps)

### Step 1: Initialize Local Git Repository

```bash
# Navigate to project directory
cd selenium-pom-framework

# Initialize git repository
git init

# Add all files to staging
git add .

# Create initial commit
git commit -m "Initial commit: Selenium POM Framework POC with complete test suite"
```

### Step 2: Create GitHub Repository

**Option A: Via GitHub Website**
1. Go to https://github.com
2. Click "+" → "New repository"
3. Name: `selenium-pom-framework`
4. Description: "Selenium automation framework with Page Object Model - POC for GenAI Git repository access"
5. Choose Public or Private
6. **DO NOT** initialize with README (we already have one)
7. Click "Create repository"

**Option B: Via GitHub CLI**
```bash
gh repo create selenium-pom-framework --public --description "Selenium POM Framework POC"
```

### Step 3: Push to GitHub

```bash
# Add remote repository (replace YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/selenium-pom-framework.git

# Verify remote
git remote -v

# Push to GitHub
git branch -M main
git push -u origin main
```

## 📝 Detailed Setup Instructions

### 1. Configure Git (First Time Only)

```bash
# Set your name
git config --global user.name "Your Name"

# Set your email
git config --global user.email "your.email@example.com"

# Verify configuration
git config --list
```

### 2. Initialize Repository

```bash
# Initialize git
git init

# Check status
git status

# Add all files
git add .

# Verify staged files
git status

# Create commit with detailed message
git commit -m "Initial commit: Complete Selenium POM Framework

- Implemented Page Object Model design pattern
- Added 17 comprehensive test scenarios
- Created utility classes for configuration and WebDriver management
- Added comprehensive documentation
- Included test runner scripts for Windows and Mac/Linux
- Ready for GenAI integration demonstration"
```

### 3. Create and Link GitHub Repository

#### Using HTTPS (Recommended for beginners)

```bash
# Add remote
git remote add origin https://github.com/YOUR_USERNAME/selenium-pom-framework.git

# Push to GitHub
git branch -M main
git push -u origin main
```

#### Using SSH (Recommended for frequent use)

```bash
# Generate SSH key (if not already done)
ssh-keygen -t ed25519 -C "your.email@example.com"

# Add SSH key to ssh-agent
eval "$(ssh-agent -s)"
ssh-add ~/.ssh/id_ed25519

# Copy public key and add to GitHub
cat ~/.ssh/id_ed25519.pub
# Go to GitHub → Settings → SSH Keys → Add new

# Add remote with SSH
git remote add origin git@github.com:YOUR_USERNAME/selenium-pom-framework.git

# Push to GitHub
git branch -M main
git push -u origin main
```

## 🏷️ Adding Tags and Releases

### Create Version Tag

```bash
# Create annotated tag
git tag -a v1.0.0 -m "Release v1.0.0: Initial POC release

Features:
- Complete Selenium POM framework
- 17 test scenarios
- Multi-browser support
- Comprehensive documentation"

# Push tag to GitHub
git push origin v1.0.0

# Push all tags
git push --tags
```

### Create GitHub Release

1. Go to your repository on GitHub
2. Click "Releases" → "Create a new release"
3. Choose tag: `v1.0.0`
4. Release title: `v1.0.0 - Initial POC Release`
5. Description:
```markdown
## 🎉 Initial Release - Selenium POM Framework POC

### Features
- ✅ Complete Page Object Model implementation
- ✅ 17 comprehensive test scenarios
- ✅ Multi-browser support (Chrome, Firefox, Edge)
- ✅ Automatic WebDriver management
- ✅ Screenshot capture on failure
- ✅ Detailed test reporting
- ✅ Comprehensive documentation

### Test Coverage
- 8 Login test scenarios
- 9 Dashboard test scenarios

### Documentation
- README.md - Complete setup guide
- QUICKSTART.md - 5-minute quick start
- PLAN.md - Architecture details
- CONTRIBUTING.md - Contribution guidelines

### Quick Start
```bash
git clone https://github.com/YOUR_USERNAME/selenium-pom-framework.git
cd selenium-pom-framework
mvn clean install -DskipTests
mvn clean test
```

### Requirements
- Java 11+
- Maven 3.6+
- Internet connection
```

6. Click "Publish release"

## 📂 Repository Structure on GitHub

After pushing, your repository will have:

```
selenium-pom-framework/
├── .gitignore
├── CONTRIBUTING.md
├── GIT_SETUP.md
├── PLAN.md
├── PROJECT_SUMMARY.md
├── QUICKSTART.md
├── README.md
├── pom.xml
├── run-tests.bat
├── run-tests.sh
└── src/
    ├── main/java/com/automation/
    │   ├── pages/
    │   └── utils/
    └── test/
        ├── java/com/automation/tests/
        └── resources/
```

## 🔧 Common Git Commands

### Daily Workflow

```bash
# Check status
git status

# Add specific file
git add filename.java

# Add all changes
git add .

# Commit changes
git commit -m "Description of changes"

# Push to GitHub
git push

# Pull latest changes
git pull
```

### Branch Management

```bash
# Create new branch
git checkout -b feature/new-feature

# Switch branches
git checkout main

# List branches
git branch -a

# Merge branch
git checkout main
git merge feature/new-feature

# Delete branch
git branch -d feature/new-feature
```

### Viewing History

```bash
# View commit history
git log

# View compact history
git log --oneline

# View specific file history
git log -- filename.java

# View changes
git diff
```

## 📋 GitHub Repository Settings

### Recommended Settings

1. **Branch Protection** (Settings → Branches)
   - Protect `main` branch
   - Require pull request reviews
   - Require status checks to pass

2. **Topics** (About section)
   - `selenium`
   - `automation`
   - `page-object-model`
   - `testng`
   - `java`
   - `maven`
   - `genai`
   - `poc`

3. **Description**
   ```
   Selenium automation framework with Page Object Model - POC demonstrating GenAI integration with Git repositories
   ```

4. **Website**
   - Link to documentation or demo

5. **Issues**
   - Enable issues for bug tracking

6. **Wiki**
   - Enable wiki for additional documentation

## 🤝 Collaboration Setup

### For Team Projects

```bash
# Clone repository
git clone https://github.com/YOUR_USERNAME/selenium-pom-framework.git

# Create feature branch
git checkout -b feature/your-feature

# Make changes and commit
git add .
git commit -m "Add: Your feature description"

# Push feature branch
git push origin feature/your-feature

# Create Pull Request on GitHub
```

### Code Review Process

1. Create feature branch
2. Make changes
3. Push to GitHub
4. Create Pull Request
5. Request review
6. Address feedback
7. Merge to main

## 📊 GitHub Actions (Optional)

Create `.github/workflows/maven.yml`:

```yaml
name: Java CI with Maven

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v3
    - name: Set up JDK 11
      uses: actions/setup-java@v3
      with:
        java-version: '11'
        distribution: 'temurin'
    - name: Build with Maven
      run: mvn clean install -DskipTests
    - name: Run tests
      run: mvn test
```

## 🔒 Security Best Practices

### What NOT to Commit

- ❌ Passwords or API keys
- ❌ Personal access tokens
- ❌ Database credentials
- ❌ Private configuration files
- ❌ Large binary files

### Use .gitignore

Already included in the project:
- `target/` - Maven build directory
- `*.class` - Compiled files
- `*.log` - Log files
- `.idea/` - IDE files
- `screenshots/` - Test screenshots

## 📞 Troubleshooting

### Common Issues

**Issue**: `fatal: remote origin already exists`
```bash
# Solution: Remove and re-add
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/selenium-pom-framework.git
```

**Issue**: `Permission denied (publickey)`
```bash
# Solution: Check SSH key
ssh -T git@github.com
# If fails, regenerate SSH key and add to GitHub
```

**Issue**: `Updates were rejected`
```bash
# Solution: Pull first, then push
git pull origin main --rebase
git push origin main
```

**Issue**: Large files rejected
```bash
# Solution: Use Git LFS or remove large files
git rm --cached large-file.zip
git commit -m "Remove large file"
```

## ✅ Verification Checklist

After setup, verify:

- [ ] Repository visible on GitHub
- [ ] All files pushed successfully
- [ ] README.md displays correctly
- [ ] .gitignore working (target/ not pushed)
- [ ] Repository description added
- [ ] Topics/tags added
- [ ] License added (if applicable)
- [ ] Branch protection configured (optional)

## 🎉 Success!

Your Selenium POM Framework is now on GitHub and ready for:
- ✅ Collaboration
- ✅ Version control
- ✅ GenAI integration
- ✅ Continuous Integration
- ✅ Community contributions

## 📚 Additional Resources

- [GitHub Docs](https://docs.github.com)
- [Git Documentation](https://git-scm.com/doc)
- [GitHub CLI](https://cli.github.com/)
- [Git Cheat Sheet](https://education.github.com/git-cheat-sheet-education.pdf)

---

**Ready to share your framework with the world! 🚀**