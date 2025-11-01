#!/bin/bash
echo "Nettoyage des processus sur le port 8082..."
pids=$(lsof -ti :8082)
if [ -n "$pids" ]; then
    kill -9 $pids
    echo "Processus terminés: $pids"
else
    echo "Aucun processus trouvé sur le port 8082"
fi