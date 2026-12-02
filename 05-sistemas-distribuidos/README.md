# Sistemas Distribuídos

Quatro práticas: sincronização NTP, virtualização Linux, Docker Swarm e análise de protocolos. Este diretório contém procedimentos de reprodução, não comprovação integral.

## 1. NTP
No Ubuntu moderno, utilize chrony; em versões antigas do roteiro, ntp e ntpq. Veja [ntp-linux.md](ntp-linux.md) e [ntp-windows.md](ntp-windows.md). Utilize máquina de laboratório autorizada.

## 2. Virtualização
Instale VirtualBox e obtenha ISO Ubuntu LTS. Crie VM Linux 64-bit, por exemplo 2 CPUs, 4 GB RAM e disco dinâmico 25 GB, conforme capacidade do hospedeiro. Anexe ISO no armazenamento, inicie, instale e reinicie sem ISO. Registre telas reais das configurações e do sistema instalado.

## 3. Docker Swarm
Veja [docker-swarm.md](docker-swarm.md). Cinco réplicas Apache distribuídas; roteiro menciona três nós no procedimento e cinco no checklist. Preferir cinco nós de laboratório, se disponíveis.

## 4. Wireshark
Veja [wireshark.md](wireshark.md).

## Resultados anteriores e limitações
A atividade anterior registrou cinco instâncias locais de Apache respondendo HTTP 200 e três testes NTP didáticos por UDP local. Esses testes não comprovam Swarm, sincronização com servidor NTP público nem captura Wireshark. A consulta pública falhou por DNS; captura bloqueada por permissões. VM, NTP Windows e Docker Swarm ficaram sem execução comprovada. Não há logs originais anexados a esta versão.

## Referências técnicas
- https://ntp.br/
- https://www.virtualbox.org/
- https://docs.docker.com/engine/swarm/
- https://www.wireshark.org/
