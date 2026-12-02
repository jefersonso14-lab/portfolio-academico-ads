# Apache em Docker Swarm
Use VMs Linux com Docker Engine e rede privada de laboratório. Configure 1 manager e 4 workers (ou 2 workers, conforme disponibilidade). Permita entre nós TCP 2377, TCP/UDP 7946 e UDP 4789. Não exponha portas de administração à internet.

No manager, substitua IP_DO_MANAGER pelo IPv4 privado real:
```bash
docker swarm init --advertise-addr IP_DO_MANAGER
docker swarm join-token worker
```
Execute o comando join exibido em cada worker. Não publique o token.
```bash
docker node ls
docker service create --name WEB --publish 80:80 --replicas 5 httpd
docker service ls
docker service ps WEB
```
Confirme 5/5 réplicas e os nós em que rodam. Acesse http://IP_DE_CADA_NO/ ou use curl; pela routing mesh, um nó sem réplica também pode responder. Registre saída e página Apache. Ao terminar, remova o serviço com docker service rm WEB e desfaça o swarm somente no ambiente de laboratório.
