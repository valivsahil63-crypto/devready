# Judge0 CE – Setup Guide

This guide explains how to install and configure Judge0 Community Edition (CE) for DevReady.

Judge0 is used by DevReady to compile and execute coding submissions in supported programming languages.

## 1. Requirements

Before starting, install:

- Windows 10/11
- WSL 2
- Ubuntu
- Docker Desktop or Docker Engine
- Internet connection

## 2. Install Docker in Ubuntu

Open Ubuntu (WSL) and run:

```bash
sudo apt update
sudo apt install -y docker.io docker-compose-v2 curl unzip openssl
sudo systemctl enable --now docker
sudo docker compose version
```

## 3. Download Judge0 CE

Download the pinned Judge0 CE version:

```bash
mkdir -p ~/devready-judge
cd ~/devready-judge

curl -fLO https://github.com/judge0/judge0/releases/download/v1.13.1/judge0-v1.13.1.zip

unzip -q judge0-v1.13.1.zip
cd judge0-v1.13.1
```

## 4. Configure Judge0

Generate private database and Redis passwords:

```bash
sed -i "s/^POSTGRES_PASSWORD=.*/POSTGRES_PASSWORD=$(openssl rand -hex 32)/" judge0.conf

sed -i "s/^REDIS_PASSWORD=.*/REDIS_PASSWORD=$(openssl rand -hex 32)/" judge0.conf
```

Bind Judge0 to the local machine:

```bash
sed -i 's/"2358:2358"/"127.0.0.1:2358:2358"/' docker-compose.yml
```

Enable per-process resource limits:

```bash
sed -i \
-e 's/^ENABLE_PER_PROCESS_AND_THREAD_TIME_LIMIT=.*/ENABLE_PER_PROCESS_AND_THREAD_TIME_LIMIT=true/' \
-e 's/^ENABLE_PER_PROCESS_AND_THREAD_MEMORY_LIMIT=.*/ENABLE_PER_PROCESS_AND_THREAD_MEMORY_LIMIT=true/' \
-e 's/^MEMORY_LIMIT=.*/MEMORY_LIMIT=512000/' \
judge0.conf
```

Keep the generated passwords safe. They are needed when reusing the same Docker volumes.

## 5. Start Judge0

```bash
sudo docker compose config --quiet

sudo docker compose up -d db redis

sudo docker compose up -d
```

Check the running services:

```bash
sudo docker compose ps
```

## 6. Configure DevReady

Open `backend/.env` in the DevReady project.

Configure the Judge0 URL:

```env
JUDGE0_URL=http://127.0.0.1:2358
```

Configure the programming language IDs according to your Judge0 installation.

The local setup uses:

| Language | Judge0 Language ID |
|---|---:|
| Java | 62 |
| Python | 71 |
| C++ | 54 |

Keep your environment file private. Do not commit it to GitHub.

## 7. Verify Judge0

From Windows PowerShell, check the Judge0 API:

```powershell
Invoke-RestMethod 'http://127.0.0.1:2358/about'
```

Test a Python submission:

```powershell
$sample = @{
    language_id = 71
    source_code = 'print(42)'
    expected_output = '42'
}

$result = Invoke-RestMethod `
    -Method Post `
    -ContentType 'application/json' `
    -Uri 'http://127.0.0.1:2358/submissions?wait=true&fields=status,stdout,message' `
    -Body ($sample | ConvertTo-Json)

$result | ConvertTo-Json
```

The expected result is an `Accepted` status with output `42`.

## 8. Daily Startup

Whenever you want to use coding practice, open Ubuntu and run:

```bash
cd ~/devready-judge/judge0-v1.13.1
sudo docker compose up -d
sudo docker compose ps
```

Keep the service running while using DevReady.

## 9. Troubleshooting

| Problem | Possible solution |
|---|---|
| Judge0 connection refused | Check whether Docker services are running. |
| Judge0 API is unavailable | Verify that port 2358 is accessible. |
| Submission remains in queue | Check Judge0 workers and Docker service logs. |
| Docker service fails | Check Docker status and Judge0 configuration. |
| Wrong programming language ID | Verify IDs using the Judge0 `/languages` endpoint. |

View service logs:

```bash
sudo docker compose logs --tail=100
```

## Reference

- [Judge0 GitHub Repository](https://github.com/judge0/judge0)
- [Judge0 CE v1.13.1 Release](https://github.com/judge0/judge0/releases/tag/v1.13.1)
