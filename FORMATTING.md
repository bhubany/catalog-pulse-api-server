# 🧹 Project Code Formatting & Git Commit Guidelines

This project enforces **consistent Java code formatting** using **Spotless (Maven)** and a **Git pre-commit hook**.
The goal is to ensure clean commits, readable diffs, and consistent code style across all developers, regardless of IDE.

---

## 🔧 Tools We Use

- **Spotless (Maven Plugin)** – automatically formats Java code using a shared standard (Google Java Format).
- **Git Pre-commit Hook** – runs Spotless automatically **before every commit**.
- **IDE Independent** – works the same for IntelliJ, VS Code, or terminal users.
- **EditorConfig** – basic rules for indentation, line endings, and file endings, supported by most IDEs.

---

## 🚀 One-Time Setup (Mandatory)

After cloning the repository, run the following **once**:

```bash
git config core.hooksPath githooks
```

✅ This tells Git to use the project’s shared hooks.  
✅ Needs to be done only once per repository clone.

> Optional: Make sure pre-commit hook is executable:

```bash
chmod +x githooks/pre-commit
```

---

## 🔄 What Happens on `git commit`

When you run:

```bash
git commit -m "your message"
```

The pre-commit hook will:

1. Execute Spotless to format code:
   ```bash
   mvn spotless:apply
   ```
2. If any files are reformatted:
   - Commit is stopped
   - You are prompted to review changes and commit again
3. If no changes are needed:
   - Commit succeeds normally

This ensures **only properly formatted code** enters the repository.

---

## 🛠 Manual Formatting (Optional)

You can run Spotless manually anytime:

- **Apply formatting automatically**:

  ```bash
  mvn spotless:apply
  ```

- **Check formatting only (no changes applied)**:
  ```bash
  mvn spotless:check
  ```

> Optional: Run Spotless only on changed files for faster processing:

```bash
mvn spotless:apply -DspotlessFilesChanged
```

---

## ⚠️ How to Bypass Formatting (Emergency Only)

Sometimes urgent fixes are required. You can bypass Spotless in two ways:

### ✅ Option 1: Bypass All Git Hooks (Recommended)

```bash
git commit -m "urgent hotfix" --no-verify
```

- Skips **all Git hooks**
- Use **only in emergencies**

### ✅ Option 2: Controlled Bypass Using Environment Variable

```bash
SKIP_SPOTLESS=true git commit -m "urgent fix"
```

- Skips **Spotless only**
- Useful for controlled situations

---

## 🔒 CI Enforcement

Even if hooks are bypassed locally, **CI pipelines will enforce formatting**:

```bash
mvn spotless:check
```

❌ Build fails if formatting is incorrect  
✅ Ensures `main` / `develop` branches remain clean

---

## 🧠 Best Practices

- Run the **one-time hook setup** after cloning the repo
- Let Spotless handle formatting — **do not rely on IDE settings**
- Avoid bypassing unless truly urgent
- Commit only after Spotless has applied formatting
- Always review reformatted code before committing

---

## ❓ Troubleshooting

- **Formatting changed my files and commit failed**  
  👉 Review changes and commit again:

  ```bash
  git commit -m "formatted code"
  ```

- **Pre-commit hook not running**  
  👉 Ensure hooks are configured:

  ```bash
  git config core.hooksPath githooks
  ```

- **IDE formatting differs**  
  👉 Ignore IDE formatter; Spotless will reformat during commit.

---

## ✅ Summary

| Action              | Required        |
| ------------------- | --------------- |
| One-time hook setup | ✅ Yes          |
| Manual formatting   | ❌ Optional     |
| IDE configuration   | ❌ Not required |
| Bypass available    | ✅ Yes          |
| CI enforcement      | ✅ Yes          |

---

This setup ensures:

- Consistent formatting across the team
- Cleaner Git history and diffs
- IDE independence
- Safe emergency bypass when required
- CI enforcement prevents unformatted code from merging

---

## 📄 Optional: New Developer Quick Setup Script

Create `setup-hooks.sh` in the root of the project:

```bash
#!/bin/sh
# Make pre-commit hook executable and configure Git to use it
chmod +x githooks/pre-commit
git config core.hooksPath githooks

echo "✅ Pre-commit hook setup complete. Spotless will run automatically on commit."
```

Run:

```bash
./setup-hooks.sh
```

This makes onboarding **one-command ready** for new developers.

---

## 🔗 References

- [Spotless Maven Plugin](https://github.com/diffplug/spotless/tree/main/plugin-maven)
- [Google Java Format](https://github.com/google/google-java-format)
- [Git Hooks Documentation](https://git-scm.com/book/en/v2/Customizing-Git-Git-Hooks)
- [EditorConfig](https://editorconfig.org/)

---

**End of Formatting Guidelines**
