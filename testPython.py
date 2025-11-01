import mysql.connector
from mysql.connector import Error
import logging
from tqdm import tqdm

# Configuration de la journalisation
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    handlers=[
        logging.FileHandler('update_etablissement_references.log'),
        logging.StreamHandler()
    ]
)

DB_CONFIG = {
    'host': '45.8.132.145',
    'database': 'u787502182_esige_db',
    'user': 'ikm_notes',
    'password': 'Ikm11078087',
    'port': 3387
}

BATCH_SIZE = 100

def validate_record(record):
    try:
        etab_id, province_name, proved_name, sous_proved_name, annee_id = record
        
        # Gestion des valeurs NULL ou non numériques
        if annee_id is None or (isinstance(annee_id, str) and not annee_id.isdigit()):
            logging.warning(f"Valeur annee_id invalide pour l'établissement {etab_id}: {annee_id}")
            return None
        
        return (
            province_name or '',
            proved_name or '',
            sous_proved_name or '',
            int(annee_id),
            etab_id
        )
    except Exception as e:
        logging.error(f"Erreur de validation pour l'enregistrement {record}: {e}")
        return None

def update_etablissement_references():
    conn = None
    cursor = None
    try:
        conn = mysql.connector.connect(**DB_CONFIG)
        cursor = conn.cursor(buffered=True)
        
        logging.info("Début de la mise à jour des références des établissements")
        
        select_query = """
        SELECT 
            e.id,
            p.libelle,
            pr.libelle,
            sp.libelle,
            i.fk_annee_id
        FROM etablissement e
        JOIN identification i ON e.id = i.fk_etab_id
        LEFT JOIN province p ON i.fk_province_id = p.id
        LEFT JOIN proved pr ON i.fk_proved_id = pr.id
        LEFT JOIN sous_proved sp ON i.sous_proved_id = sp.id
        """
        
        cursor.execute(select_query)
        records = cursor.fetchall()
        
        # Préparation des données valides
        valid_records = []
        for record in records:
            validated = validate_record(record)
            if validated:
                valid_records.append(validated)
        
        total = len(valid_records)
        logging.info(f"Enregistrements à traiter: {total} (invalides: {len(records) - total})")
        
        update_query = """
        UPDATE etablissement
        SET province = %s, proved = %s, sousproved = %s, annee_id = %s
        WHERE id = %s
        AND (province IS NULL OR proved IS NULL OR sousproved IS NULL OR annee_id IS NULL)
        """
        
        # Traitement avec suivi de progression
        with tqdm(total=total, desc="Mise à jour") as pbar:
            for i in range(0, total, BATCH_SIZE):
                batch = valid_records[i:i+BATCH_SIZE]
                try:
                    cursor.executemany(update_query, batch)
                    conn.commit()
                    pbar.update(len(batch))
                    logging.info(f"Batch {i}-{i+len(batch)} mis à jour avec succès")
                except Error as e:
                    conn.rollback()
                    logging.error(f"Erreur sur le batch {i}-{i+len(batch)}: {e}")
                    # Réessayer un par un
                    for record in batch:
                        try:
                            cursor.execute(update_query, record)
                            conn.commit()
                            pbar.update(1)
                        except Error as e:
                            conn.rollback()
                            logging.error(f"Échec sur l'établissement {record[4]}: {e}")
        
        logging.info("Mise à jour terminée")
        
    except Error as e:
        logging.error(f"Erreur de connexion: {e}")
    finally:
        if cursor:
            cursor.close()
        if conn:
            conn.close()

if __name__ == "__main__":
    update_etablissement_references()