# HamburgueriaZ
Aplicativo Android de pedidos de hambúrguer, com Java e XML. Versão de referência reconstruída para portfólio; não é um projeto Gradle completo.

## Instalação
No Android Studio, crie Empty Views Activity, Java, pacote com.example.hamburgueriaz e minSdk 23. Copie os arquivos de app/src/main/ para os caminhos correspondentes. Mantenha res/values/estilo_texto.xml como arquivo separado e preserve o tema gerado. Se EstiloTexto já existir em themes.xml, remova apenas a definição duplicada. Use o Manifest criado pelo template. Compile e execute no emulador.

## Regras
Hambúrguer R$20; bacon R$2; queijo R$2; onion rings R$3, por unidade. Quantidade nunca negativa. Enviar pedido apresenta resumo e abre aplicativo de e-mail por ACTION_SENDTO, com assunto e corpo preenchidos. Nenhum envio automático ou destinatário predefinido.

## Testes a executar
1. Um hambúrguer sem adicionais: R$20.
2. Dois com todos os adicionais: R$54.
3. Diminuir até zero; impedir negativos.
4. Nome vazio ou quantidade zero: impedir envio.
5. Nome válido: conferir resumo e abertura de cliente de e-mail instalado.
6. Sem cliente de e-mail: mensagem de aviso.

A interface e o estilo foram observados no editor durante a atividade original; compilação integral, execução no emulador e Intent não foram comprovados. Esta versão textual não foi compilada.
