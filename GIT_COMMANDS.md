# Git Commands Quick Reference 📋

## One-Time Setup (First Device)

```bash
# Navigate to project folder
cd /path/to/JavaLearningQuest

# Initialize Git
git init

# Add all files
git add .

# First commit
git commit -m "Initial commit: Java Learning Quest v1.0"

# Link to GitHub (replace YOUR_USERNAME)
git remote add origin https://github.com/YOUR_USERNAME/java-learning-quest.git

# Push to GitHub
git push -u origin main
```

**If error about 'master' vs 'main':**
```bash
git branch -M main
git push -u origin main
```

---

## Clone to New Device

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/java-learning-quest.git

# Enter directory
cd java-learning-quest

# Run the app
./run.sh       # Mac/Linux
run.bat        # Windows
```

---

## Daily Workflow

### Before You Start Coding
```bash
# Get latest changes
git pull
```

### After Making Changes
```bash
# See what changed
git status

# Add all changes
git add .

# Commit with message
git commit -m "Added new practice problems for Chapter 14"

# Push to GitHub
git push
```

---

## Specific Scenarios

### Add Specific Files Only
```bash
git add Chapter.java CourseContent.java
git commit -m "Updated chapter content"
git push
```

### Undo Last Commit (Not Pushed)
```bash
git reset --soft HEAD~1
```

### Discard Local Changes
```bash
git checkout -- filename.java
```

### See Commit History
```bash
git log --oneline
```

### Create Branch for Experiments
```bash
git checkout -b experiment-feature
# Make changes
git commit -m "Testing new feature"
git checkout main  # Go back to main
```

---

## Sync Progress Across Devices (Optional)

### Using Dropbox/OneDrive/Google Drive

**Mac/Linux:**
```bash
# Move users folder to cloud
mv users ~/Dropbox/JavaLearningQuest_Users

# Create link
ln -s ~/Dropbox/JavaLearningQuest_Users users
```

**Windows:**
```cmd
# Move users folder
move users "%USERPROFILE%\Dropbox\JavaLearningQuest_Users"

# Create junction
mklink /J users "%USERPROFILE%\Dropbox\JavaLearningQuest_Users"
```

---

## Manual Progress Backup

### Backup Your Progress
```bash
# Backup entire users folder
cp -r users users_backup_$(date +%Y%m%d)

# Or just your profile
cp users/stephanie_progress.dat ~/stephanie_backup.dat
```

### Restore Progress
```bash
# Restore from backup
cp ~/stephanie_backup.dat users/stephanie_progress.dat
```

---

## Troubleshooting

### "Permission denied (publickey)"
```bash
# Use HTTPS instead
git remote set-url origin https://github.com/YOUR_USERNAME/java-learning-quest.git
```

### "Failed to push some refs"
```bash
# Pull first, then push
git pull --rebase
git push
```

### "Untracked files" Warning
```bash
# Make sure .gitignore is in place
# Then add and commit
git add .gitignore
git commit -m "Add gitignore"
git push
```

---

## Common Questions

**Q: Will .class files be committed?**  
A: No, .gitignore prevents this.

**Q: Will my user progress go to GitHub?**  
A: No, .gitignore excludes users/ folder.

**Q: How do I update on all devices?**  
A: Just run `git pull` on each device.

**Q: Can I delete the repo and re-clone?**  
A: Yes! Code is safe on GitHub. Just back up users/ folder first.

---

## Copy-Paste Commands by Task

### Task: Initial GitHub Upload
```bash
cd /path/to/JavaLearningQuest
git init
git add .
git commit -m "Initial commit"
git remote add origin https://github.com/YOUR_USERNAME/java-learning-quest.git
git push -u origin main
```

### Task: Update Code on GitHub
```bash
git add .
git commit -m "Your message here"
git push
```

### Task: Get Latest on Another Device
```bash
git pull
```

### Task: First Time Clone
```bash
git clone https://github.com/YOUR_USERNAME/java-learning-quest.git
cd java-learning-quest
./run.sh
```

---

**Save this file for quick reference!** 📌
