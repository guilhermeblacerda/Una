# UNA

O UNA é um site para quem usa a rede pública de saúde do Recife acompanhar consultas, encaminhamentos, exames e receitas. Fizemos como projeto da faculdade, na CESAR School, no fim de 2026.

![Tela inicial do UNA](docs/inicio.png)

Ainda é um MVP. Os dados da paciente são fictícios, mas as unidades de saúde são as de verdade, tiradas do Portal de Dados Abertos da Prefeitura do Recife. O projeto não tem ligação com a Prefeitura.

## O que tem no site

- Consultas marcadas, com opção de confirmar presença ou cancelar
- Encaminhamentos, mostrando em que etapa da fila o pedido está
- Receitas, que dá para baixar em PDF
- Resultados de exame com os valores de referência
- Minha Jornada, que junta tudo isso em uma linha do tempo
- Avisos e lembretes de vacina
- Busca de unidades por bairro ou serviço, começando pelas mais próximas
- Botão para ouvir a página, letra maior, alto contraste e cores para daltonismo

<p>
  <img src="docs/fila.png" width="250" alt="Tela de encaminhamentos">
  <img src="docs/jornada.png" width="250" alt="Tela Minha Jornada">
  <img src="docs/unidades.png" width="250" alt="Tela de unidades">
</p>

## Como rodar

Precisa do Java 21 ou mais novo.

```sh
git clone https://github.com/guilhermeblacerda/Una.git
cd Una/mvp
./mvnw spring-boot:run
```

No Windows, o último comando é `.\mvnw.cmd spring-boot:run`.

Depois é só abrir http://localhost:8080 e entrar com a conta de teste:

- E-mail: `paciente@una.recife.gov.br`
- Senha: `123456`

Se preferir usar o Docker, rode isto na pasta `mvp`:

```sh
docker build -t una .
docker run -p 8080:8080 una
```

## Sobre o código

Usamos Java 21, Spring Boot 4, Spring Security e Thymeleaf. O front é HTML, CSS e JavaScript, sem framework.

Não tem banco de dados. No começo até tinha, mas como a conta de teste é uma só, qualquer pessoa podia mudar alguma coisa e a próxima que entrasse ia ver. Então passamos a guardar tudo na sessão: quem faz login mexe só na própria cópia dos dados, e ela some quando a pessoa sai.

A unidade de referência da paciente não é fixa, o sistema pega a unidade básica mais perto da casa dela. As datas são geradas a partir do dia atual, então sempre tem uma consulta marcada para amanhã.

Na Minha Jornada precisávamos ordenar consultas, encaminhamentos e exames por data, e cada um é uma classe diferente. Para isso criamos a interface `TimelineEvent`, que os três implementam.

## O que falta

- Enviar os avisos de verdade, porque hoje eles só aparecem dentro do site
- Fazer as telas de marcar e remarcar consulta
- Fazer as páginas do rodapé, como Ajuda e Privacidade
- Escrever mais testes, por enquanto só temos o que verifica se a aplicação sobe

## Licença

[GPL-3.0](LICENSE)
