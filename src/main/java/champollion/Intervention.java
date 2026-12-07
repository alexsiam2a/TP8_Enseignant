package champollion;
import java.util.Date;
public class Intervention {
    private Salle salle;
    private final UE ue;
    private final Enseignant enseignant;
    private TypeIntervention type;
    private Date debut;
    private int duree;
    private int heureDebut;
    private boolean annulee=false;

    public Intervention(Salle salle,UE ue,Enseignant enseignant,TypeIntervention type,Date debut,int duree,int heureDebut){
        this.salle=salle;
        this.ue=ue;
        this.enseignant=enseignant;
        this.type=type;
        this.debut=debut;
        this.duree=duree;
        this.heureDebut=heureDebut;
    }

    public Salle getSalle(){
        return salle;
    }
    public UE getUE(){
        return ue;
    }
    public Enseignant getEnseignant(){
        return enseignant;
    }
    public TypeIntervention getType(){
        return type;
    }
    public Date getDebut(){
        return debut;
    }
    public int getDuree(){
        return duree;
    }
    public int getHeureDebut(){
        return heureDebut;
    }

    public boolean isAnnulee(){
        return annulee;
    }
    public void annuler(){
        annulee=true;
    }
}
