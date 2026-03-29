import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Set;

public class Automate <K,V>{

    private final Map<K,Map<V,K>> transition;
    private final Set<K> etatsFinaux;
    private final K etatInitinal;

    public Automate(K etatInitinal,Set<K>etatsFinaux,Set<Triplet<K,V>> transitions) {
        this.etatsFinaux=etatsFinaux;
        this.etatInitinal=etatInitinal;
        this.transition=new HashMap<K,Map<V,K>>();

        for (Triplet <K,V> trans :transitions) {
            this.ajouter(trans);
        }
    }

    private void ajouter( Triplet<K,V> trans){
        if (!this.transition.containsKey(trans.etatDebut) ){
            this.transition.put(trans.etatDebut,new HashMap<V,K>());
        }
        this.transition.get(trans.etatDebut).put(trans.lettre,trans.etatFin);

    }
    private K transition (K etat, V lettre){
        if(transition.containsKey(etat)){
            return this.transition.get(etat).get(lettre);
        }
        return null;
    }

    public boolean verifier (List<V> mot){
        K etatCourant = this.etatInitinal;
        for(V lettre: mot){
            etatCourant= this.transition(etatCourant,lettre);
        }
        if (etatCourant==null){
            return false;
        }
        return estFinal(etatCourant);
    }

    private boolean estFinal(K etat){
        return this.etatsFinaux.contains(etat);
    }




}


