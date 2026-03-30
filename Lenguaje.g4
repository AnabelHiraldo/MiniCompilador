grammar Lenguaje;

prog: (sentencia)+ ;

sentencia
    : declaracion
    | asignacion
    | ifStmt
    | whileStmt
    ;

declaracion: 'int' ID '=' expr ';' ;
asignacion: ID '=' expr ';' ;

ifStmt: 'if' '(' expr ')' bloque ;
whileStmt: 'while' '(' expr ')' bloque ;

bloque: '{' (sentencia)* '}' ;

expr: expr op=('*'|'/') expr
    | expr op=('+'|'-') expr
    | expr op=('>'|'<'|'==') expr
    | NUM
    | ID
    ;

ID: [a-zA-Z]+ ;
NUM: [0-9]+ ;
WS: [ \t\r\n]+ -> skip ;