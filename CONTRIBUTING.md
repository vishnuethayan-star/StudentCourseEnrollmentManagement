# Contributing to Student Course Enrollment Management

Thank you for your interest in contributing to this project! This document provides guidelines and instructions for contributing.

## How to Contribute

### 1. Fork the Repository
- Click "Fork" on the GitHub repository
- Clone your fork to your local machine

### 2. Create a Feature Branch
```bash
git checkout -b feature/your-feature-name
```

### 3. Make Your Changes
- Write clean, readable code
- Follow Java naming conventions
- Add meaningful commit messages

### 4. Commit Your Changes
```bash
git add .
git commit -m "Add: Description of your feature"
git commit -m "Fix: Description of bug fix"
git commit -m "Docs: Description of documentation update"
```

### 5. Push to Your Fork
```bash
git push origin feature/your-feature-name
```

### 6. Create a Pull Request
- Go to the original repository
- Click "New Pull Request"
- Select your feature branch
- Fill in the PR description
- Submit for review

---

## Code Guidelines

### Java Coding Standards
- ✅ Use meaningful variable and method names
- ✅ Write methods with single responsibility
- ✅ Add JavaDoc comments for public methods
- ✅ Keep lines under 100 characters
- ✅ Use proper exception handling

### Example of Good Code

```java
/**
 * Validates email format
 * @param email Email address to validate
 * @throws InvalidInputException if email format is invalid
 */
public static void validateEmail(String email) throws InvalidInputException {
    validateNotEmpty(email, "Email");
    if (!EMAIL_PATTERN.matcher(email).matches()) {
        throw new InvalidInputException("Invalid email format: " + email);
    }
}
```

### Commit Message Format

```
Type: Brief description (max 50 chars)

Detailed explanation (optional)
- What was changed
- Why it was changed
- Any related issues
```

**Types:**
- `feat:` New feature
- `fix:` Bug fix
- `docs:` Documentation update
- `refactor:` Code improvement
- `test:` Test addition

---

## PR Checklist

Before submitting a PR, ensure:
- ✅ Code compiles without errors
- ✅ All existing tests pass
- ✅ Added tests for new features
- ✅ Updated documentation
- ✅ No breaking changes to API
- ✅ Follows Java conventions
- ✅ Meaningful commit messages

---

## Types of Contributions Welcome

### Bug Fixes
- Report bugs with reproducible steps
- Include screenshots or error messages
- Propose solutions

### Features
- Suggest new features in Issues first
- Wait for community feedback
- Then implement

### Documentation
- Improve README
- Add code examples
- Fix typos
- Add tutorials

### Code Quality
- Refactor legacy code
- Add JavaDoc comments
- Improve error handling
- Add input validation

---

## Project Structure

```
src/
├── com/airtribe/
│   ├── constants/      # Constants and menu options
│   ├── entity/         # Data models
│   ├── exception/      # Custom exceptions
│   ├── repository/     # Data access layer
│   ├── service/        # Business logic
│   └── util/           # Utility classes
docs/                   # Documentation
├── Setup_Instructions.md
└── JVM_Basics.md
```

---

## Need Help?

- Check existing issues and PRs
- Read the README.md for project overview
- Review existing code for patterns
- Ask questions in your PR comments

---

## Code Review Process

1. **Automated Checks**
   - Code compiles correctly
   - No obvious errors

2. **Maintainer Review**
   - Code quality assessment
   - Functionality verification
   - Documentation check

3. **Feedback & Iteration**
   - Respond to comments
   - Make requested changes
   - Re-request review

4. **Merge**
   - Approved PR gets merged
   - Your contribution is live!

---

## License

By contributing to this project, you agree that your contributions will be licensed under the project's MIT License.

---

Thank you for contributing! 🙌
