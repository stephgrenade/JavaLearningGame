# Multi-User System Guide 👥

## Overview

Java Learning Quest now supports **multiple users**! Each person can have their own profile with separate progress, achievements, and learning journey.

---

## ✨ Key Features

### Individual Profiles
- ✅ Separate progress tracking per user
- ✅ Individual XP, levels, and achievements
- ✅ Personal daily streaks
- ✅ Independent skill trees
- ✅ Unique save files

### User Management
- ➕ Create unlimited users
- 🔄 Switch between users anytime
- 🗑️ Delete users and their progress
- 🔄 Reset progress (start over)
- 📊 View all users sorted by recent activity

### Perfect For
- 👨‍👩‍👧‍👦 **Families** - Multiple students in one household
- 🏫 **Study Groups** - Friends learning together
- 👤 **Solo Learners** - Multiple profiles for different paces
- 🔬 **Experimentation** - Test features without affecting main profile

---

## 🚀 Getting Started

### First Launch
When you launch the app for the first time:

1. **User Selection Screen** appears
2. Click **"➕ Create New User"**
3. Enter your information:
   - **Username**: Lowercase, no spaces (e.g., `stephanie`)
   - **Display Name**: How you want to appear (e.g., `Stephanie`)
4. Click **OK**
5. Select your new profile and click **"Play ▶"**

**That's it!** You're ready to learn!

---

## 📋 User Selection Screen

### What You'll See
```
🎓 Java Learning Quest
Select Your Profile

┌─────────────────────────────────────┐
│ Stephanie                           │
│ @stephanie                          │
│ Last played: Nov 16, 2025 at 2:30 PM│
│                           [Play ▶]  │
└─────────────────────────────────────┘

┌─────────────────────────────────────┐
│ Dahlia                              │
│ @dahlia                             │
│ Last played: Nov 15, 2025 at 8:45 PM│
│                           [Play ▶]  │
└─────────────────────────────────────┘

[➕ Create New User] [🗑️ Delete User] [🔄 Reset Progress]

Total Users: 2
```

### Buttons Explained

**➕ Create New User**
- Add a new profile
- Each user starts fresh
- No limit on number of users

**🗑️ Delete User**
- Permanently remove a user
- Deletes all progress
- Cannot be undone!

**🔄 Reset Progress**
- Keep the user but start over
- Clears all XP, achievements, progress
- Use this to replay from scratch

**Play ▶**
- Load this user's profile
- Continue where you left off

---

## 🎮 Using Multiple Users

### Scenario 1: Family Learning

**Mom (Stephanie)**
- Working through Chapters 14-15
- Level 9, 1,300 XP
- 7-day streak
- Focus: JavaFX

**Daughter (Dahlia)**
- Just starting, on Chapter 3
- Level 2, 150 XP
- 2-day streak
- Focus: Fundamentals

Both can learn at their own pace without interfering!

### Scenario 2: Study Partners

**Alice & Bob** share a computer:
- Alice: Morning study sessions
- Bob: Evening study sessions
- Each tracks own progress
- Can compare achievements
- Friendly competition!

### Scenario 3: Solo with Multiple Paths

**You** could create:
- `stephanie_fast` - Speed run through content
- `stephanie_deep` - Detailed, thorough learning
- `stephanie_review` - Refresh old topics

Try different approaches!

---

## 🔄 Switching Users

### During Active Session

1. Click **"Switch User"** in header (top-left area)
2. Your progress auto-saves
3. Returns to user selection
4. Choose different profile
5. That user's progress loads

**Progress is always auto-saved** when:
- ✅ Switching users
- ✅ Closing the app
- ✅ Selecting a different user

You'll never lose progress!

---

## 💾 How Progress is Saved

### File Structure
```
JavaLearningQuest/
├── users/                          # User data folder
│   ├── user_list.dat              # List of all users
│   ├── stephanie_progress.dat     # Stephanie's progress
│   ├── dahlia_progress.dat        # Dahlia's progress
│   └── john_progress.dat          # John's progress
├── JavaLearningApp.java
├── [other files...]
```

### What's Saved Per User
- Current level and XP
- Completed chapters
- Practice problem statistics
- Unlocked achievements
- Daily streak
- Skill points
- Study time
- All progress metrics

### Backup Your Data
Simply copy the **`users/`** folder to back up all profiles!

---

## ⚙️ User Management

### Creating a New User

1. Click **"➕ Create New User"**
2. Dialog appears with two fields:
   - **Username**: `johndoe` → becomes `johndoe`
   - **Display Name**: `John Doe`
3. Username rules:
   - Converted to lowercase
   - Spaces become underscores
   - Must be unique
   - Example: `John Smith` → `john_smith`
4. Display name appears everywhere in the app
5. Click **OK**

**New user starts with**:
- Level 1, 0 XP
- No completed chapters
- No achievements
- Fresh slate!

### Deleting a User

1. Click **"🗑️ Delete User"**
2. Select user from list
3. Confirm deletion
4. User profile deleted
5. Progress file deleted
6. **This cannot be undone!**

**Use cases**:
- Removing old/test accounts
- Cleaning up unused profiles
- Freeing up space

### Resetting Progress

1. Click **"🔄 Reset Progress"**
2. Select user from list
3. Confirm reset
4. User profile kept
5. All progress cleared
6. User can log back in fresh

**Use cases**:
- Want to replay from start
- Made mistakes, want fresh start
- Completed course, want to do again

---

## 🏆 Comparing Progress

### Manual Comparison

Switch between users and compare:
- Which level each person is on
- Total achievements unlocked
- Daily streak length
- Chapters completed
- Accuracy on practice problems

### Leaderboard Ideas (Future)

Could add features like:
- XP leaderboard
- Most achievements
- Longest streak
- Fastest completion
- Highest accuracy

*Currently manual comparison only*

---

## 🎯 Best Practices

### Username Tips
- ✅ Keep it short and simple
- ✅ Use real names or nicknames  
- ✅ Avoid special characters
- ❌ Don't use spaces (they become underscores)
- ❌ Don't make it too long

**Good**: `stephanie`, `john`, `alice123`  
**Avoid**: `stephanie_jane_smith_2025`

### Display Name Tips
- ✅ Use proper capitalization
- ✅ Can include spaces
- ✅ Show nicknames or full names
- ✅ Keep it recognizable

**Examples**: `Stephanie`, `John D.`, `Alice`

### Organization
- Create users BEFORE they start
- Don't create duplicates
- Delete unused test accounts
- Back up the `users/` folder regularly

---

## 🔒 Privacy & Security

### Data Storage
- All data stored **locally** on your computer
- No cloud sync (for privacy)
- No internet connection required
- No login/passwords needed

### File Access
- Anyone with file access can see progress
- Save files are not encrypted
- Keep computer secure if privacy matters

### Recommendations
- Don't share computers with untrusted users
- Back up important progress
- Use computer-level security for sensitive data

---

## 🐛 Troubleshooting

### "User already exists"
**Problem**: Trying to create duplicate username  
**Solution**: Choose different username or use existing profile

### Can't see my user
**Problem**: User list is empty  
**Solution**: Click "Create New User" - you may be first-time user

### Progress not saving
**Problem**: File permission issues  
**Solution**: 
- Check `users/` folder exists
- Ensure write permissions
- Try running as administrator (if needed)

### User deleted by accident
**Problem**: Clicked delete, confirmed  
**Solution**: 
- Cannot undo deletion
- User is permanently removed
- Create new user and start over
- **Prevention**: Be careful with confirmation dialogs!

### Want to transfer progress
**Problem**: Moving to new computer  
**Solution**: 
1. Copy entire `users/` folder
2. Move to new computer
3. Place in same directory as app
4. Launch app - users will appear!

---

## 💡 Advanced Usage

### Sharing Computers

**Scenario**: Computer lab or shared family computer

**Setup**:
1. Create user for each person
2. Each person selects their profile on launch
3. Everyone's progress stays separate
4. Switch users when done

**Tip**: Name users clearly so everyone knows which is theirs!

### Testing Features

**Create a test user** to:
- Try risky changes
- Test new features
- Experiment without consequences
- See how reset works

Then delete when done!

### Course Replay

**Completed the course?**
1. Use "Reset Progress" on your profile
2. Start fresh with same username
3. Try to beat your previous:
   - Completion time
   - Total XP earned
   - Number of achievements
   - Accuracy percentage

---

## 📊 Statistics

### Per-User Stats (Tracked)
- Level and XP
- Chapters completed (which ones)
- Practice problems (total and correct)
- Accuracy percentage
- Study time (total minutes)
- Daily streak
- Achievements unlocked
- Skill points per area

### Global Stats (Viewable)
- Total number of users
- Most recently active user
- (Statistics dialog in app - future feature)

---

## 🎨 UI Features

### User Selection Screen
- Modern, clean design
- Sorted by recent activity
- Shows last login time
- Easy navigation
- Visual user cards

### In-App Indicators
- **Header**: Shows current user name
- **Header**: "Switch User" button
- **Title Bar**: "Java Learning Quest - [Name]"

### Auto-Save Notifications
- Progress saves silently
- No annoying popups
- Confirmation in console/logs

---

## 🔮 Future Enhancements

Possible future features:
- [ ] Profile pictures/avatars
- [ ] User bio/notes
- [ ] Progress comparison charts
- [ ] Shared family leaderboard
- [ ] Export progress reports
- [ ] Import/export individual users
- [ ] Cloud sync option
- [ ] User groups/teams
- [ ] Achievements for multi-user activity

---

## 📝 Quick Reference

### Commands at a Glance

| Action | How To Do It |
|--------|-------------|
| Create user | Click "➕ Create New User" button |
| Select user | Click "Play ▶" on user card |
| Switch user | Click "Switch User" in header |
| Delete user | Click "🗑️ Delete User" button |
| Reset progress | Click "🔄 Reset Progress" button |
| View all users | Shown automatically on selection screen |

### File Locations

| File | Location | Purpose |
|------|----------|---------|
| User list | `users/user_list.dat` | All user profiles |
| User progress | `users/[username]_progress.dat` | Individual progress |
| Users folder | `users/` | Contains all user data |

---

## ✅ Checklist: Setting Up Multiple Users

- [ ] Launch the application
- [ ] Create first user (yourself)
- [ ] Test logging in
- [ ] Create second user (family member/friend)
- [ ] Switch between users
- [ ] Verify separate progress
- [ ] Test "Switch User" button
- [ ] Create backup of `users/` folder
- [ ] Set up regular backup schedule

**You're all set!** 🎉

---

## 🆘 Need Help?

**Issue**: Can't create user  
**Check**: Username requirements, unique name

**Issue**: Lost progress  
**Check**: `users/` folder, backup files

**Issue**: Want to start over  
**Use**: "Reset Progress" feature

**Issue**: Too many users  
**Solution**: Delete unused profiles

---

## 💬 Example Conversation

**Teacher**: "Can multiple students use this on the lab computer?"  
**Answer**: Yes! Each student creates their own profile. Progress stays separate.

**Parent**: "Can my kids each use this?"  
**Answer**: Absolutely! Create a profile for each child. They'll have their own progress.

**Student**: "I want to try speedrunning the course"  
**Answer**: Create a second profile (e.g., `yourname_speed`) and race yourself!

**User**: "I accidentally deleted my user!"  
**Answer**: Unfortunately, deletions are permanent. You'll need to create a new user and start over. (Make backups!)

---

**Enjoy collaborative learning! 🎓👥**

**Version**: Multi-User 2.0  
**Last Updated**: November 2025  
**Compatible with**: Java Learning Quest 1.0+
