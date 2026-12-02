# NTP Linux
Em uma VM Ubuntu de laboratório, com internet:
```bash
sudo apt update
sudo apt install chrony
sudo cp /etc/chrony/chrony.conf /etc/chrony/chrony.conf.bak
sudo nano /etc/chrony/chrony.conf
```
Remova ou comente as fontes pool/server padrão que deseja substituir e acrescente `pool pool.ntp.br iburst`. Salve e execute:
```bash
sudo systemctl restart chrony
chronyc sources -v
chronyc tracking
timedatectl status
```
Confirme fonte selecionada, estado sincronizado e registre saída real. Não execute simultaneamente outros serviços de sincronização concorrentes. No Ubuntu antigo com ntp, o equivalente é editar /etc/ntp.conf, reiniciar ntp e consultar ntpq -p.
