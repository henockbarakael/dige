#!/bin/bash
echo "Nettoyage des processus sur le port 8080..."
pids=$(lsof -ti :8080)
if [ -n "$pids" ]; then
    kill -9 $pids
    echo "Processus terminés: $pids"
else
    echo "Aucun processus trouvé sur le port 8080"
fi