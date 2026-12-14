# HackGuard V1

Created by Melalf for Cyborg.

## How to Create Repo & Push inside Termux:
```bash
pkg update && pkg install git gh -y
termux-setup-storage
cd ~/storage/downloads
unzip hackguard_V1.zip -d hackguard
cd hackguard
git init
git add .
git commit -m "Initial commit: HackGuard Android App"
gh auth login
gh repo create hackguard_V1 --public --source=. --push
```

## How to Update Later in Termux:
```bash
cd ~/storage/downloads/hackguard
git add .
git commit -m "Update app features"
git push origin main
```