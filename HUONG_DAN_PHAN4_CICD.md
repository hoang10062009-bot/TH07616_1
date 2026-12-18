# Phần 4 - CI/CD (chạy trong thư mục project)

1. Chạy test local:
   mvn clean test

2. Khởi tạo git + commit:
   git init
   git add .
   git commit -m "Add unit tests + GitHub Actions CI"
   git branch -M main

3. Tạo repo mới trên GitHub (github.com/new), KHÔNG tick add README, rồi:
   git remote add origin https://github.com/<username>/<ten-repo>.git
   git push -u origin main

4. Vào tab Actions trên GitHub -> workflow "Java CI" tự chạy -> chụp màn hình dấu tích xanh.
