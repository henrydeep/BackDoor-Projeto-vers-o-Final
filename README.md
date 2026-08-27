\# BackDoor-Projeto Aula Sala 207F



\## Alunos

Henry Vieira Rabêlo - 202410765
João Pedro de Oliveira Assunção Trench Gomes - 202620437



\## Compilação e Execução

```bash
gcc -o backdoor\\\_server src/backdoor\\\_server.c
gcc -o backdoor\\\_client src/backdoor\\\_client.c
./backdoor\\\_server
./backdoor\\\_client 127.0.0.1






\## Demonstração de uso

> ls

backdoor\_server  backdoor\_client

> whoami

seu\_usuario

> exit

Encerrando conexão



\## Análise Teórica de Segurança

Este projeto implementa um backdoor Bind Shell que permite execução remota de comandos.



Uma equipe de defesa pode detectar através de:



Monitoramento de portas abertas (netstat -an)



Análise de processos suspeitos



Regras de firewall bloqueando portas não autorizadas



Sistemas de detecção de intrusão (IDS)



Análise de logs do sistema

