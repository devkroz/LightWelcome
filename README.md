# LightWelcome

Plugin de boas-vindas leve para servidores **Paper 1.21+**, escrito em **Java 25** com **Maven**.

## Funcionalidades

- Mensagem de boas-vindas **personalizada** na primeira vez que o jogador entra.
- Mensagem de **bem-vindo de volta** para quem já jogou antes.
- Comando `/lightwelcome reload` (com alias `/lw`) e permissão `lightwelcome.admin`.
- Tudo configurável via `config.yml`: **prefixo**, **mensagens** e **ativar/desativar** as mensagens de entrada.

## Requisitos

- JDK 25
- Maven 3.9+
- Paper 1.21+ (servidor)

## Compilação

```bash
cd LightWelcome
mvn clean package
```

O `.jar` final será gerado em `target/LightWelcome-1.0.0.jar`.

## Instalação

Copie o `LightWelcome-1.0.0.jar` para a pasta `plugins/` do servidor Paper e reinicie.

## Estrutura

```
src/main/java/io/github/lightwelcome/
├── LightWelcome.java          (classe principal / bootstrap)
├── command/
│   └── ReloadCommand.java     (comando /lightwelcome reload)
├── listener/
│   └── JoinListener.java      (PlayerJoinEvent)
├── manager/
│   ├── ConfigManager.java     (carrega e expõe config.yml)
│   └── MessageManager.java    (compõe mensagens com prefixo e placeholders)
└── util/
    └── ColorUtil.java         (parsing de cores legacy & placeholders)
src/main/resources/
├── plugin.yml
└── config.yml
```

## Configuração (`config.yml`)

```yaml
enabled: true

prefix: "&6LightBux &8»"

messages:
  first-join: "&aBem-vindo ao servidor, &f<player>&a!"
  welcome-back: "&aBem-vindo de volta, &f<player>&a!"
  no-permission: "&cVocê não tem permissão para usar este comando."
  reload: "&aConfiguração recarregada com sucesso!"
```

O placeholder `<player>` é substituído pelo nome do jogador nas mensagens de entrada.

## Permissões

| Permissão            | Descrição                                          |
|----------------------|----------------------------------------------------|
| `lightwelcome.admin` | Permite executar o comando `/lightwelcome reload`. |

## Comandos

| Comando                  | Descrição                              |
|--------------------------|----------------------------------------|
| `/lightwelcome reload`   | Recarrega a configuração sem reiniciar |
| `/lw reload`             | Alias do comando acima                 |
