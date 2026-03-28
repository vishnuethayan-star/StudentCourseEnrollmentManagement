# GitHub Push Instructions for StudentCourseManagement

## Prerequisites
You need Git installed on your machine. Download from: https://git-scm.com/download/win

## Step-by-Step Instructions

### 1. Configure Git (First Time Only)
```
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

### 2. Initialize Repository
```
cd b:\javafile\StudentCourseManagement\StudentCourseMangement
git init
git add .
git commit -m "Initial commit: Student Course Management System"
```

### 3. Create Repository on GitHub
1. Go to https://github.com/new
2. Repository name: StudentCourseManagement
3. Description: A comprehensive Java application for managing students, courses, and enrollments
4. Select "Public"
5. Click "Create Repository"

### 4. Connect Local to GitHub
After creating repository on GitHub, it will show you commands. Use one of these:

**Option A: HTTPS (Easiest)**
```
git remote add origin https://github.com/YOUR_USERNAME/StudentCourseManagement.git
git branch -M main
git push -u origin main
```

**Option B: SSH (If you have SSH keys set up)**
```
git remote add origin git@github.com:YOUR_USERNAME/StudentCourseManagement.git
git branch -M main
git push -u origin main
```

### 5. Verify Push Success
Your repository will be at:
```
https://github.com/YOUR_USERNAME/StudentCourseManagement
```

## Troubleshooting

### If Git is not installed:
Download Git for Windows: https://git-scm.com/download/win
(Check "Add Git to PATH" during installation)

### If authentication fails:
1. GitHub uses Personal Access Tokens now (not passwords)
2. Generate token: https://github.com/settings/tokens
3. When prompted for password, paste the token instead

### If remote already exists:
```
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/StudentCourseManagement.git
```

### If branch exists:
```
git push origin main --force
```

## Commands Summary (Copy & Paste Ready)

Replace YOUR_USERNAME with your GitHub username:

```
cd "b:\javafile\StudentCourseManagement\StudentCourseMangement"
git init
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
git add .
git commit -m "Initial commit: Student Course Management System"
git remote add origin https://github.com/YOUR_USERNAME/StudentCourseManagement.git
git branch -M main
git push -u origin main
```

After successful push, your public repository link:
https://github.com/YOUR_USERNAME/StudentCourseManagement
