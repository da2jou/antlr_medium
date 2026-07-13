package antlr;

import com.exemple.grammar.ExprLexer;
import com.exemple.grammar.ExprParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.util.EnumSet;


public class TestAntlr {
    public static void main(String[] args) {

        // 1. Le dossier réel à évaluer
        Dossier dossier = new Dossier(
                EnumSet.of(Dossier.Justificatif.CNI, Dossier.Justificatif.DOMICILE),
                65,
                18000
        );

        // 2. La règle, sous forme de texte
        String regle = "(CNI OU PASSEPORT OU TITRE_SEJOUR) ET DEMANDEUR AGE > 60 ET (DOMICILE OU CONTRAT_TRAVAIL OU ATT_IMPOTS)";

        // 3. Lexer + Parser -> arbre syntaxique
        ExprLexer lexer = new ExprLexer(CharStreams.fromString(regle));
        ExprParser parser = new ExprParser(new CommonTokenStream(lexer));
        ExprParser.ProgramContext arbre = parser.program();

        // 4. Visitor construit avec LE dossier à évaluer
        EvaluateurCritere evaluateur = new EvaluateurCritere(dossier);

        // 5. On visite l'arbre -> Boolean
        boolean eligible = evaluateur.visit(arbre.critere());

        System.out.println("Éligible : " + eligible);
    }

}
