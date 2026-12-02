# NTP Windows
Em computador de laboratório autorizado, abra CMD como administrador. Em computador corporativo gerenciado, não altere a política de horário sem aprovação.
```bat
w32tm /query /configuration
w32tm /config /syncfromflags:manual /manualpeerlist:"0.pool.ntp.org,0x8" /update
net stop w32time
net start w32time
w32tm /resync /rediscover
w32tm /query /status
w32tm /query /source
```
Se o serviço já estiver parado, prossiga com net start. Verifique fonte e última sincronização; não declare sucesso sem saída. Registre configuração anterior para restaurá-la, se necessário.
