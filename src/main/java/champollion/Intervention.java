package champollion;
import java.util.Date;

public class Intervention {
    private Date debut;
    private int duree;
    private boolean annulee = false;
    private int heureDebut;
    private UE ueConcerne;
    private TypeIntervention typeIntervention;
    private Salle salle;
    

    public Intervention(Date debut, int duree, int heureDebut, UE ueConcerne, TypeIntervention typeIntervention, Salle salle)
    {
        this.debut = debut;
        this.duree = duree;
        this.heureDebut = heureDebut;
        this.ueConcerne = ueConcerne;
        this.typeIntervention = typeIntervention;
        this.salle = salle;
    }

    public Date getDebut()
    {
        return this.debut;
    }

    public int getDuree()
    {
        return this.duree;
    }

    public int getHeureDebut()
    {
        return this.heureDebut;
    }

    public UE getUeConcerne()
    {
        return this.ueConcerne;
    }

    public Salle getSalle()
    {
        return this.salle;
    }

    public TypeIntervention getType()
    {
        return this.typeIntervention;
    }

    public boolean isAnnulee() { 
        return this.annulee; 
    }

    public void setAnnulee()
    {
        this.annulee = true;
    }

}
