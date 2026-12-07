package champollion;
import java.util.List;
import java.util.LinkedList;
/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    // TODO : rajouter les autres méthodes présentes dans le diagramme UML
    private final List<ServicePrevu> mesServices = new LinkedList<>();    
    private final List<Intervention> interventionsPlanifiees = new LinkedList<>();    
    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues() {
        double total=0;
        for (ServicePrevu s : mesServices){
            total=total+s.getVolumeCM()*1.5+s.getVolumeTD()+s.getVolumeTP()*0.75;
        }
        return (int) Math.round(total); 
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue) {

        double total=0;
        for (ServicePrevu s : mesServices){
            if(s.getUE().equals(ue)){
                total=total+s.getVolumeCM()*1.5+s.getVolumeTD()+s.getVolumeTP()*0.75;
            }
        }
        return (int) Math.round(total);       
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        // 1. On remplit la fiche
        ServicePrevu service = new ServicePrevu(ue,volumeCM,volumeTD,volumeTP);
            // 2. On la range dans le classeur de cet enseignant
        mesServices.add(service);
        
    }

    public boolean enSousService(){
        if(heuresPrevues()<192)return true;
        else return false;
    }

   private int volumePrevu(UE ue, TypeIntervention type) {
    int total = 0;
    for (ServicePrevu s : mesServices) {
        if (s.getUE().equals(ue)) {          // c'est la fiche de la bonne UE
            if (type == TypeIntervention.CM) {
                total += s.getVolumeCM();    // on lit la case CM
            }
            if (type == TypeIntervention.TD) {
                total += s.getVolumeTD();    // on lit la case TD
            }
            if (type == TypeIntervention.TP) {
                total += s.getVolumeTP();    // on lit la case TP
            }
        }
    }
    return total;
}


    /**
     * Calcule le volume horaire déjà planifié pour cette UE et ce type d'intervention
     * (les interventions annulées ne sont pas comptées)
     */
    private int volumePlanifie(UE ue, TypeIntervention type) {
        int total = 0;
        for (Intervention inter : interventionsPlanifiees) {
            if (inter.getUE().equals(ue) && inter.getType() == type && !inter.isAnnulee()) {
                total += inter.getDuree();
            }
        }
        return total;
    }

    /**
     * Calcule le volume horaire restant à planifier pour cette UE et ce type d'intervention
     *
     * @param ue l'UE concernée
     * @param type le type d'intervention
     * @return le nombre d'heures prévues moins le nombre d'heures déjà planifiées
     */
    public int resteAPlanifier(UE ue, TypeIntervention type) {
        return volumePrevu(ue, type) - volumePlanifie(ue, type);
    }

    /**
     * Ajoute une intervention planifiée pour cet enseignant
     *
     * @param inter l'intervention à ajouter
     * @throws IllegalArgumentException si l'intervention dépasse le service prévu
     */
    public void ajouteIntervention(Intervention inter) {
        if (inter.getDuree() > resteAPlanifier(inter.getUE(), inter.getType())) {
            throw new IllegalArgumentException("L'intervention dépasse le service prévu pour cette UE et ce type");
        }
        interventionsPlanifiees.add(inter);
    }
}

