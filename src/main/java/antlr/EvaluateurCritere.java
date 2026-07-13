package antlr;


import com.exemple.grammar.ExprBaseVisitor;
import com.exemple.grammar.ExprParser;
import com.exemple.grammar.ExprParser.ConditionContext;
import com.exemple.grammar.ExprParser.ConjonctionContext;
import com.exemple.grammar.ExprParser.DisjonctionContext;

public class EvaluateurCritere extends ExprBaseVisitor<Boolean> {

    private final Dossier dossier;

    public EvaluateurCritere(Dossier dossier) {
        super();
        this.dossier = dossier;
    }

    @Override
    public Boolean visitConjonction(ConjonctionContext ctx) {
        return ctx.atome().stream().allMatch(this::visit);
    }

    @Override
    public Boolean visitDisjonction(DisjonctionContext ctx) {
        return ctx.atome().stream().anyMatch(this::visit);
    }

    @Override
    public Boolean visitAtome(ExprParser.AtomeContext ctx) {
        if (ctx.condition() != null) {
            return visit(ctx.condition());
        }
        return visit(ctx.critere()); // le cas parenthésé
    }

    @Override
    public Boolean visitCondition(ConditionContext ctx) {
        if (ctx.JUSTIFICATIF() != null) {
            return dossier.possede(ctx.JUSTIFICATIF().getText());
        }
        double valeur = dossier.propriete(ctx.PROPRIETE().getText());
        double seuil = Double.parseDouble(ctx.NOMBRE().getText());
        return compare(valeur, ctx.OPERATEUR_COMPARAISON().getText(), seuil);
    }

    private boolean compare(double valeur, String operateur, double seuil) {
        return switch (operateur) {
            case ">" -> valeur > seuil;
            case "<" -> valeur < seuil;
            case ">=" -> valeur >= seuil;
            case "<=" -> valeur <= seuil;
            case "=" -> valeur == seuil;
            default -> throw new IllegalArgumentException("Opérateur inconnu : " + operateur);
        };
    }
}