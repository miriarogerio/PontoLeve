# PontoLeve
📋 Descrição do projeto

Protótipo funcional de aplicativo Android voltado à busca e organização de receitas para pessoas com restrições alimentares, elaborado no âmbito da atividade de Fundamentos do Desenvolvimento Mobile da Uninter. A solução simula o fluxo completo de navegação, filtragem, cadastro/consulta de receitas e armazenamento local de dados, estruturando a camada de apresentação com Jetpack Compose

🎯 Objetivo
Demonstrar, na prática, como fazer — versionamento estruturado, conteinerização e integração contínua — reduzem gargalos comuns de desenvolvimento, como atrasos nas entregas, conflitos na integração de código e tempo gasto na configuração de ambientes.

🛠️ Tecnologias utilizadas

- Kotlin
- Android Studio
- Jetpack Compose
- Material Design 3
- Navigation Compose


💻 Funcionalidades

 - Atribuir receita
 - Buscar por receitas
 - Adicionar vídeo
 - Filtrar por categoria 

 
📁 Estrutura de pastas

O projeto está organizado em pacotes:

- `dados`: entidades, banco de dados, DAO e repositório.
- `modelo`: modelos e filtros de busca.
- `navegacao`: gerenciamento da navegação entre telas.
- `ui/theme`: temas, componentes e telas do aplicativo.


PontoLeve/
│
├── .github/
│   └── workflows/
│       └── android.yml              # Opcional: integração contínua
│
├── .gitignore
├── README.md
├── LICENSE                           # Se desejar
│
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
│
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
│
├── gradlew
├── gradlew.bat
│
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro            # Se utilizado
    │
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   │
        │   ├── java/
        │   │   └── com/
        │   │       └── example/
        │   │           └── prontoleve/
        │   │               │
        │   │               ├── MainActivity.kt
        │   │               │
        │   │               ├── dados/
        │   │               │   ├── BancoDeDados.kt
        │   │               │   ├── ReceitaDao.kt
        │   │               │   ├── ReceitaEntidade.kt
        │   │               │   ├── ReceitasTemporarias.kt
        │   │               │   └── RepositorioReceitas.kt
        │   │               │
        │   │               ├── modelo/
        │   │               │   └── FiltroBusca.kt
        │   │               │
        │   │               ├── navegacao/
        │   │               │   └── NavegacaoApp.kt
        │   │               │
        │   │               └── ui/
        │   │                   └── theme/
        │   │                       ├── Color.kt
        │   │                       ├── Theme.kt
        │   │                       ├── Type.kt
        │   │                       │
        │   │                       ├── componentes/
        │   │                       │   └── Componentes.kt
        │   │                       │
        │   │                       └── telas/
        │   │                           ├── TelaInicial.kt
        │   │                           ├── TelaBuscar.kt
        │   │                           ├── TelaResultados.kt
        │   │                           ├── TelaAdicionarReceita.kt
        │   │                           ├── TelaAdicionarVideo.kt
        │   │                           ├── TelaDetalhesReceita.kt
        │   │                           └── TelaReceitaSalva.kt
        │   │
        │   └── res/
        │       ├── drawable/
        │       ├── mipmap-anydpi/
        │       ├── mipmap-hdpi/
        │       ├── mipmap-mdpi/
        │       ├── mipmap-xhdpi/
        │       ├── mipmap-xxhdpi/
        │       ├── mipmap-xxxhdpi/
        │       ├── values/
        │       └── xml/
        │
        ├── test/
        │   └── java/
        │       └── com/example/prontoleve/
        │           └── ExampleUnitTest.kt
        │
        └── androidTest/
            └── java/
                └── com/example/prontoleve/
                    └── ExampleInstrumentedTest.kt


⚙️ Instruções de instalação


## Requisitos para instalação

Antes de executar o projeto, é necessário ter instalado:

- **Android Studio:** ambiente de desenvolvimento Android.
- **JDK:** versão compatível com a configuração Gradle do projeto.
- **Android SDK:** versão exigida pelo projeto.
- **Emulador Android** ou dispositivo físico com depuração USB ativada.
- **Git:** para clonar o repositório.


▶️ Instruções de execução


## Como instalar o projeto

### 1. Clonar o repositório

Abra o terminal e execute:

```bash
git clone https://github.com/SEU-USUARIO/PontoLeve.git
```


### 2. Abrir o projeto no Android Studio

1. Abra o Android Studio.
2. Selecione **Open**.
3. Localize a pasta `PontoLeve` que foi baixada.
4. Clique em **OK**.
5. Aguarde a sincronização do Gradle.

### 3. Configurar o Android SDK

1. No Android Studio, acesse **Tools > SDK Manager**.

2. Verifique se a versão do Android SDK exigida pelo projeto está instalada.

3. Instale os componentes solicitados pelo Android Studio, caso necessário.

4. Clique em **Apply** e aguarde a instalação.

### 4. Executar o aplicativo

É possível executar o PontoLeve de duas maneiras:

**Opção A — Emulador Android**

1. Acesse **Tools > Device Manager**.
2. Crie ou selecione um dispositivo virtual.
3. Inicie o emulador.
4. Clique no botão **Run (▶)** no Android Studio.
5. Aguarde a instalação e a abertura do aplicativo.

**Opção B — Dispositivo físico**

1. Ative as opções de desenvolvedor no celular.
2. Ative a depuração USB.
3. Conecte o celular ao computador.
4. Autorize a conexão quando solicitado.
5. Selecione o dispositivo no Android Studio.
6. Clique em **Run (▶)**.


🧪 Rodando os testes

Android Emulator (AVD)


📄 Licença
Este projeto está licenciado sob a licença MIT — veja o arquivo LICENSE para mais detalhes.

👥 Equipe

Bruno Sampaio Sobreira — RU: 5217388
Guilherme Santos Silva — RU: 4603410
Miria Rogerio Mangueira da Silva — RU: 5152333
