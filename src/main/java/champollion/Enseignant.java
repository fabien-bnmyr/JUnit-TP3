package champollion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    private final Map<UE, ServicePrevu> services;
    private final List<Intervention> interventions;   // import java.util.List et java.util.ArrayList


    // TODO : rajouter les autres méthodes présentes dans le diagramme UML

    public Enseignant(String nom, String email) {
        super(nom, email);
        this.services = new HashMap<>();
        this.interventions = new ArrayList<>();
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
        double total = 0;
        for (ServicePrevu s : services.values()) {
            total += s.getVolumeCM() * 1.5 + s.getVolumeTD() + s.getVolumeTP() * 0.75;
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
        double total = 0;
        ServicePrevu s = services.get(ue);
        if (s == null) {
            return 0; 
        }
        total += s.getVolumeCM() * 1.5 + s.getVolumeTD() + s.getVolumeTP() * 0.75;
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
        if(services.get(ue) == null)
        {
            services.put(ue, new ServicePrevu(volumeCM, volumeTD, volumeTP));

        }
        else{
            ServicePrevu s = services.get(ue);
            s.ajoute(volumeCM, volumeTD, volumeTP);
        }
    }

    public boolean enSousService()
    {
        if(heuresPrevues() < 192)
        {
            return true;
        }
        return false;
    }

    public int resteAPlanifier(UE ue, TypeIntervention type) {
        ServicePrevu s = services.get(ue);
        if (s == null) {
            return 0;
        }

        int prevu;
        switch (type) {
            case CM:
                prevu = s.getVolumeCM();
                break;
            case TD:
                prevu = s.getVolumeTD();
                break;
            default:
                prevu = s.getVolumeTP();
                break;
        }

        int planifie = 0;
        for (Intervention i : this.interventions) {
            if (i.getUeConcerne() == ue && i.getType() == type && !i.isAnnulee()) {
                planifie += i.getDuree();
            }
        }

        return prevu - planifie;
    }
    
    public void ajouteIntervention(Intervention inter) {
        int reste = resteAPlanifier(inter.getUeConcerne(), inter.getType());
        if (inter.getDuree() > reste) {
            throw new IllegalArgumentException(
                "Le volume horaire prévu pour cette UE et ce type est dépassé."
            );
        }
        interventions.add(inter);
    }
}