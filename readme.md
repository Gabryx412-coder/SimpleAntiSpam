# SimpleAntiAlt 🛡️

**SimpleAntiAlt** è un plugin leggero e performante per Paper/Spigot progettato per prevenire l'abuso di account alternativi (alt) sui server Minecraft. Il plugin controlla il numero di connessioni simultanee provenienti dallo stesso indirizzo IP e blocca gli accessi in eccesso.

## ✨ Funzionalità

* **Limite IP Personalizzabile:** Imposta quanti account possono collegarsi contemporaneamente dallo stesso IP.
* **Whitelist IP:** Permetti a specifici indirizzi IP (es. fratelli che giocano insieme o staffer) di ignorare i limiti.
* **Permesso di Bypass:** I giocatori con il permesso `simpleantialt.bypass` non vengono conteggiati nel limite.
* **Logging Avanzato:** Registra ogni tentativo di accesso bloccato in un file dedicato (`blocked_attempts.log`) con timestamp, nome giocatore e IP.
* **Messaggi Custom:** Messaggi di kick completamente personalizzabili con supporto ai codici colore.
* **Compatibilità Estesa:** Supporta tutte le versioni di Minecraft dalla **1.8.9 fino alla 1.21.1**.

## 🚀 Requisiti

* **Java:** 21 o superiore.
* **Server:** Paper, Spigot o Bukkit.

## 🛠️ Installazione

1. Scarica il file `.jar` dalla sezione [Releases](https://github.com/Gabryx412-Coder/SimpleAntiAlt).
2. Trascina il file nella cartella `plugins` del tuo server.
3. Riavvia il server o carica il plugin.
4. Modifica il file `plugins/SimpleAntiAlt/config.yml` secondo le tue esigenze.
5. Usa `/antialt reload` (se implementato) o riavvia per applicare le modifiche.

## 📄 Configurazione

```yaml
# SimpleAntiAlt - Configurazione

# Massimo numero di account consentiti simultaneamente per lo stesso IP
max-accounts-per-ip: 2

# Lista di IP che possono ignorare il limite
whitelisted-ips:
  - "127.0.0.1"

# Messaggi personalizzati
messages:
  kick-message: "&c&lATTENZIONE!&r\n\n&7Hai raggiunto il limite massimo di account\n&7collegati per il tuo indirizzo IP."

# Impostazioni di Logging
logging:
  enabled: true