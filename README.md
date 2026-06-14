# Counter App - CI/CD Pipeline with GitHub Actions

Aplikasi Java Maven sederhana yang mendemonstrasikan implementasi CI/CD pipeline lengkap menggunakan GitHub Actions.

## Deskripsi Project

Project ini adalah aplikasi **Counter** yang menyediakan operasi-operasi dasar:
- `increment()` / `decrement()` - naik/turun 1
- `increaseBy(n)` / `decreaseBy(n)` - naik/turun sejumlah n
- `multiplyBy(n)` - kali n
- `triple()` - kali 3
- `powerBy(n)` - pangkat n
- `square()` - kuadrat
- `isCountEven()` - cek apakah nilai genap
- `reset()` - kembali ke 0

## Komponen CI/CD Pipeline

| Komponen | Tool | Job | Penanggung Jawab |
|---|---|---|---|
| Continuous Integration | Maven Compile & JAR | `build` | Anggota 1 |
| Continuous Testing | JUnit 4 + JaCoCo | `test` | Anggota 1 |
| Continuous Inspection | Checkstyle + PMD | `inspect` | Anggota 2 |
| Continuous Deployment | Docker Hub | `deploy` | Anggota 3 |

## Cara Menjalankan Lokal

```bash
mvn clean compile
mvn test
mvn package
java -jar target/counter-app-1.0.0.jar
```

## Setup GitHub Secrets yang Diperlukan

| Secret | Kegunaan |
|---|---|
| `DOCKERHUB_USERNAME` | Username Docker Hub |
| `DOCKERHUB_TOKEN` | Access Token Docker Hub (Read & Write) |

## Trigger Pipeline

- **Push ke `main`/`master`** → semua 4 job berjalan (termasuk deploy)
- **Pull Request ke `main`/`master`** → job build, test, inspect (deploy di-skip)
