grammar Expr;

program : critere EOF ;

critere : conjonction
        | disjonction
        | atome
        ;

conjonction : atome (ET atome)+ ;   // chaîne pure de ET
disjonction : atome (OU atome)+ ;   // chaîne pure de OU

atome : condition
      | '(' critere ')' ;

condition : JUSTIFICATIF
          | ENTITE PROPRIETE OPERATEUR_COMPARAISON NOMBRE
          ;

JUSTIFICATIF: 'CNI' | 'PASSEPORT' | 'TITRE_SEJOUR' | 'DOMICILE' | 'CONTRAT_TRAVAIL' | 'ATT_IMPOTS' ;
ET          : 'ET' ;
OU          : 'OU' ;
ENTITE      : 'DEMANDEUR' ;
PROPRIETE   : 'AGE' | 'REVENU' ;
OPERATEUR_COMPARAISON : '>' | '<' | '>=' | '<=' | '=' ;
NOMBRE      : [0-9]+ ;
WS          : [ \t\r\n]+ -> skip ;