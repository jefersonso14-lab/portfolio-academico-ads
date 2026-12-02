# Super Tech — Redes de computadores

## Arquitetura
Topologia estrela hierárquica: roteador Cisco 2911, switch central 2960 e quatro switches de acesso (Engenharia, Compras, TI Interno, Infraestrutura). Cada departamento possui 20 PCs, 2 servidores e 2 impressoras (96 dispositivos finais no total). Duas VLANs por departamento, 12 equipamentos por VLAN. Router-on-a-stick via 802.1Q.

| VLAN | Departamento | Rede /28 | Gateway | IPs dos dispositivos | Método |
|---|---|---|---|---|---|
| 10 | Engenharia | 192.168.1.0/28 | 192.168.1.1 | .2–.13 | Estático |
| 20 | Engenharia | 192.168.1.16/28 | 192.168.1.17 | .18–.29 | Estático |
| 30 | Compras | 192.168.1.32/28 | 192.168.1.33 | .34–.45 | DHCP |
| 40 | Compras | 192.168.1.48/28 | 192.168.1.49 | .50–.61 | DHCP |
| 50 | TI Interno | 192.168.1.64/28 | 192.168.1.65 | .66–.77 | Estático |
| 60 | TI Interno | 192.168.1.80/28 | 192.168.1.81 | .82–.93 | Estático |
| 70 | Infraestrutura | 192.168.1.96/28 | 192.168.1.97 | .98–.109 | DHCP |
| 80 | Infraestrutura | 192.168.1.112/28 | 192.168.1.113 | .114–.125 | DHCP |

Máscara 255.255.255.240. Portas Fa0/1–12 e Fa0/13–24 de cada switch para as respectivas VLANs. Uplink Gi0/1; switch central Fa0/1–4 para os departamentos, Gi0/1 para roteador Gi0/0. Conferir portas físicas antes de aplicar.

## Reprodução
Aplicar os arquivos .ios nos respectivos dispositivos em modo privilegiado. Usar cabos straight-through nos dispositivos finais e conexão apropriada nos uplinks. Em Engenharia e TI, atribuir endereços estáticos sequencialmente, com gateway da tabela. Em Compras e Infraestrutura, ativar DHCP.

## Validação
Comandos: show vlan brief, show interfaces trunk, show ip interface brief, show ip route, show ip dhcp binding, show ip dhcp pool, show ip dhcp conflict. Testar ping local, gateway e entre VLANs.

Na atividade original, as oito subinterfaces apareceram up/up. O DHCP chegou a 48 concessões (12 em cada pool). Houve conflito registrado em 192.168.1.105, cuja entrada foi limpa e a última concessão foi obtida. O primeiro ping entre departamentos apresentou 25% de perda, com respostas subsequentes; repetição confirmada pelo aluno. O arquivo .pkt e as capturas originais não estão incluídos. As configurações aqui são reconstruídas, não exportações do equipamento.
