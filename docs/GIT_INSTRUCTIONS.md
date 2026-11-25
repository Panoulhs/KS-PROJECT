# Git instructions

How we work with Git: one branch per task, every change reaches `main` through a reviewed pull request (PR).

## Once per laptop
- Your name on commits: `git config --global user.name "Your Full Name"`
- Your email (the one of your GitHub account): `git config --global user.email "you@example.com"`
- Download the repo: `git clone https://github.com/Panoulhs/KS-PROJECT.git`

## 1. Start a task
- Go to the shared copy: `git switch main`
- Bring it up to date: `git pull`
- Create your branch and move onto it: `git switch -c <type>/<short-name>`
- Branch names: `feature/...` (new code) · `fix/...` (bug) · `docs/...` (notes) · e.g. `feature/submit-request`

## 2. Save your work (commit)
- What changed? `git status` · the exact lines: `git diff`
- Choose the files: `git add <file> <file>` (name them, so nothing else slips in)
- Save with a message: `git commit -m "added RequestService"`
- Messages: short, lowercase, past tense, one idea each (`added ...`, `modified ...`, `fixed ...`)

## 3. Send your branch (push)
- First time: `git push -u origin <type>/<short-name>`
- After that, on the same branch: `git push`

## 4. Pull request (on GitHub)
- Open the link Git prints after the push, or the repo → **Pull requests** → **New pull request**
- Check: **base: `main`** ← **compare: your branch**
- **Reviewers**: one person from another area
- Reviewer: **Files changed** → read → **Approve** (or comment) → **Merge**
- Never merge your own PR without an approval

## 5. After the merge: delete the branch
- Back to the shared copy: `git switch main`
- Bring in the merged work: `git pull`
- Delete your branch on your laptop: `git branch -d <type>/<short-name>`
- Delete it on GitHub: `git push origin --delete <type>/<short-name>` (or the **Delete branch** button on the PR)

## When something goes wrong
- `main` changed while you worked: `git switch main` → `git pull` → `git switch <your-branch>` → `git merge main`
- Merge conflict: open the file, keep the right lines, delete `<<<<<<<`, `=======`, `>>>>>>>` → `git add <file>` →
  `git commit`
- Undo your changes to a file (not committed yet): `git restore <file>`
- Take a file out of the next commit: `git restore --staged <file>`
- Which branch am I on? `git branch` (the one with `*`)
- Never: push straight to `main` · `git push --force` on a shared branch · commit `.env`