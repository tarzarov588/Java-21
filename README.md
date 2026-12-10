# Java-21

Repositório de suporte e configuração para **Java 21** (LTS) em IDEs, com foco especial no **Android Studio** e IntelliJ IDEA.

Java 21 foi lançado em setembro de 2023 e é uma das versões LTS mais usadas atualmente (antes do Java 25).

---

## Conteúdo

- Configuração recomendada para **Android Studio**
- Configuração para **IntelliJ IDEA**
- Exemplos de `build.gradle` / `build.gradle.kts` com Toolchain Java 21
- Exemplo Maven (`pom.xml`)
- Configurações para VS Code
- Dicas de instalação do JDK 21
- `.sdkmanrc` e `.gitignore`

---

## 1. Instalar o JDK 21

### Opções recomendadas

| Distribuição | Link |
|--------------|------|
| **Eclipse Temurin** (recomendado) | [Adoptium](https://adoptium.net/temurin/releases/?version=21) |
| Oracle JDK 21 | [Oracle](https://www.oracle.com/java/technologies/downloads/#java21) |
| Amazon Corretto | [Amazon](https://aws.amazon.com/corretto/) |
| Microsoft Build of OpenJDK | [Microsoft](https://learn.microsoft.com/en-us/java/openjdk/download) |

### Com SDKMAN (Linux / macOS / WSL)

```bash
sdk install java 21-tem
sdk default java 21-tem
java -version
```

Ou use o `.sdkmanrc` deste repositório:

```bash
sdk env
```

---

## 2. Android Studio

### Configurar o JDK do Gradle

1. Vá em **File → Settings** (ou **Android Studio → Settings** no macOS)
2. **Build, Execution, Deployment → Build Tools → Gradle**
3. Em **Gradle JDK**, selecione ou adicione o JDK 21

O valor fica salvo em `.idea/gradle.xml`.

### Configuração no projeto (módulo app)

#### Kotlin DSL (`build.gradle.kts`)

```kotlin
plugins {
    id("com.android.application")
}

android {
    compileSdk = 35

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

// Toolchain (recomendado)
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}
```

#### Groovy DSL (`build.gradle`)

```groovy
android {
    compileOptions {
        sourceCompatibility JavaVersion.VERSION_21
        targetCompatibility JavaVersion.VERSION_21
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
```

> **Nota**: No Android, `VERSION_17` ainda é a escolha mais segura para `targetCompatibility` na maioria dos apps (por causa do desugaring). Use `VERSION_21` quando você controla melhor o ambiente ou precisa de recursos mais novos.

Veja o exemplo completo em `examples/android/`.

---

## 3. IntelliJ IDEA

1. **File → Project Structure → Project**
   - **SDK**: selecione JDK 21
   - **Language level**: `21`

2. **Settings → Build, Execution, Deployment → Compiler → Java Compiler**
   - Project bytecode version: 21

3. Para Gradle: **Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JVM** → JDK 21

---

## 4. VS Code

Use o arquivo de exemplo em `examples/vscode/settings.json` ou crie/edite `.vscode/settings.json`:

```json
{
  "java.configuration.runtimes": [
    {
      "name": "JavaSE-21",
      "path": "/caminho/para/jdk-21",
      "default": true
    }
  ],
  "java.jdt.ls.java.home": "/caminho/para/jdk-21"
}
```

---

## 5. Maven

Exemplo completo em `examples/maven/pom.xml`:

```xml
<properties>
    <maven.compiler.release>21</maven.compiler.release>
</properties>
```

---

## 6. Arquivos deste repositório

| Caminho | Descrição |
|---------|-----------|
| `examples/plain-java/` | Projeto Java puro (Gradle + toolchain 21 + Main.java) |
| `examples/android/` | Estrutura completa de projeto Android com Java 21 |
| `examples/maven/pom.xml` | Projeto Maven configurado para Java 21 |
| `examples/vscode/settings.json` | Configuração VS Code |
| `.sdkmanrc` | Define `java=21-tem` para SDKMAN |
| `.gitignore` | Padrão Java / Gradle / Android |
| `LICENSE` | MIT |

---

## Requisitos

- **Gradle**: 8.5+ (suporte oficial a Java 21); recomenda-se versões mais recentes
- **Android Gradle Plugin**: verifique a tabela de compatibilidade da sua versão
- IDEs atualizadas (Android Studio / IntelliJ)

---

## Links úteis

- [JDK 21 – OpenJDK](https://openjdk.java.net/projects/jdk/21/)
- [Java versions in Android builds](https://developer.android.com/build/jdks)
- [Gradle Toolchains](https://docs.gradle.org/current/userguide/toolchains.html)
- [Gradle Compatibility Matrix](https://docs.gradle.org/current/userguide/compatibility.html)

---

Feito para facilitar o suporte a Java 21 em projetos e IDEs. Contribuições são bem-vindas!
