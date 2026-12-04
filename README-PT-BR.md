# NEXUS AI GameForge X

Aplicativo Android para planejamento e prompts de criação de jogos, geração de documentos locais e integração opcional com endpoint HTTPS compatível com OpenAI Chat Completions. Inclui um serviço foreground próprio, com notificação persistente.

## Corrige o erro de SDK no GitHub Actions

O workflow `.github/workflows/build-apk.yml` **não executa `sdkmanager tools`**. Esse comando antigo tenta instalar um pacote genérico obsoleto e não é necessário para compilar o projeto. O workflow instala JDK 17, inicializa o SDK Android, aceita licenças e instala explicitamente `platforms;android-35` e `build-tools;35.0.0`. Em seguida, compila com Gradle 8.9 e verifica que o APK existe.

Se o build falhar, abra Actions > execução com falha > etapa vermelha e leia a primeira mensagem `FAILURE`/`Error`; o texto enviado anteriormente mostra etapas de instalação, mas não contém a linha final da falha.

## Compilar pelo GitHub

1. Extraia este ZIP.
2. Envie o conteúdo do ZIP para a raiz de um repositório GitHub (não envie o ZIP como único arquivo).
3. Abra **Actions** e habilite workflows, se solicitado.
4. Execute **Build NEXUS AI GameForge X APK** ou faça push para `main`/`master`.
5. Quando terminar, abra a execução e baixe o artefato `NEXUS-AI-GameForge-X-debug`.
6. Extraia o artefato para encontrar `app-debug.apk`.

## Recursos

- Estúdio de planejamento de jogos e prompts especializados.
- Templates para HTML/Three.js, Unity, Unreal, Godot, Roblox e Android.
- Editor simples de documentos/rascunhos e exportação de `.txt`/`.md`.
- Integração opcional com endpoint de IA via HTTPS; não inclui chave nem fornece modelo por conta própria.
- Serviço foreground próprio com notificação persistente.
- Atalhos para configurações de bateria, app e permissão de sobreposição.

## Limites Android importantes

Um aplicativo comum não pode forçar outro app a executar sua IA em segundo plano, ignorar o gerenciamento de bateria do sistema, nem conceder permissões por conta própria. O nome de outro app digitado no painel é uma lista de consulta; o ajuste real precisa ser feito nas configurações do Android, se disponível. Não é um controlador universal de outros aplicativos. O serviço mantém apenas o serviço do NEXUS ativo e pode ser parado pelo sistema ou pelo usuário.

## Segurança

- Não publique chaves de API em repositórios GitHub.
- A chave opcional fica no armazenamento local do WebView e não é enviada a nenhum servidor exceto o endpoint que você configurou.
- Para produto público, prefira um backend próprio com gestão segura de segredos e limites de uso.
- O APK de debug é para testes; não é um APK de loja.
