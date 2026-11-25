# Gestão de colónias espaciais

Projeto de grupo de Programação com Objetos, 2026/2027. Esta versão permite criar uma colónia, registar os seus habitantes e gestores e iniciar sessão com qualquer um dos três perfis.

## Executar

Com um JDK 17 ou superior, abra um terminal na pasta do projeto e execute `make executar`. Na primeira utilização, o programa pede o nome, o email e a palavra-passe do administrador. Use essa conta para criar a primeira colónia e registar os seus membros.

Também pode compilar e executar diretamente com o JDK a partir desta pasta.

```sh
javac --release 17 -encoding UTF-8 -d build/classes -sourcepath src src/frontend/Main.java
java -cp build/classes frontend.Main
```

## Funcionalidades

- O administrador cria, consulta, edita e remove colónias. Cada nome de colónia é único e uma colónia com habitantes ou gestores só pode ser removida depois de ficar vazia.
- O administrador adiciona e remove habitantes e gestores. Ao registar um cientista indica a área científica. Para um engenheiro indica a especialidade técnica.
- O habitante consulta o seu perfil e pode editar o nome e o email institucional. O gestor pode consultar os membros da sua colónia.
- Cada alteração fica guardada em `dados/colonias.dat`. Os IDs são atribuídos automaticamente e o email identifica uma única conta, independentemente das maiúsculas.

As missões, as descobertas e as estatísticas correspondentes ficam para a próxima fase.

## Código e testes

O pacote `backend` contém as entidades, as regras de negócio e a persistência. O pacote `frontend` contém os menus e a leitura de dados da consola.

Execute `make testar` para verificar os fluxos dos três perfis, os dados duplicados e a recuperação entre sessões. Os testes criam o seu próprio ficheiro numa pasta temporária.
