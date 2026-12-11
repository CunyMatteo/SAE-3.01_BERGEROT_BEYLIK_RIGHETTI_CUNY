package analyse;

import model.Association;
import model.Classe;
import model.Heritage;
import model.Implementation;
import model.Relation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DetecteurRelation {

    public List<Relation> detecterRelations(Class<?> cls, Map<Class<?>, Classe> classesConnues) {
        List<Relation> relations = new ArrayList<>();

        // On recupere la Classe du modele correspondant a la classe qu'on analyse
        Classe source = classesConnues.get(cls);
        if (source == null) {
            return relations;
        }

        // Heritage
        Class<?> superCls = cls.getSuperclass();
        // Eviter les classes nulles et Object
        if (superCls != null && superCls != Object.class) {
            Classe cible = classesConnues.get(superCls);
            if (cible != null) {
                relations.add(new Heritage(source, cible));
            }
        }

        // Implementations
        for (Class<?> inter : cls.getInterfaces()) {
            Classe cible = classesConnues.get(inter);
            if (cible != null) {
                relations.add(new Implementation(source, cible));
            }
        }

        // Associations via les attributs
        for (Field champ : cls.getDeclaredFields()) {
            // Ignorer les champs synthetiques (generes par le compilateur)
            if (champ.isSynthetic()) {
                continue;
            }
            Classe cible = classesConnues.get(champ.getType());
            if (cible != null) {
                relations.add(new Association(source, cible));
            }
        }
        return relations;
    }
}
