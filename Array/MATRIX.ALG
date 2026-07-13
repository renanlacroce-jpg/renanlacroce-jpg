//This program fills a 4x4 matrix and displays a menu that allows the user
//to choose between a complete matrix, main diagonal,upper triangle, lower triangle
//or exiting the program.



algoritmo "MATRIX"
var
   matri: Vetor[1..4,1..4] de Inteiro
   cont1, cont2: Inteiro
   OP: Inteiro
inicio
//-------------------------------------------------------------
   Para cont1 <- 1 ate 4 faca
      Para cont2 <- 1 ate 4 faca
         Escreva("Enter the number for position [ ", cont1,",", cont2," ]: ")
         Leia(matri[cont1,cont2])
      FimPara
   FimPara
   
   Limpatela
//-------------------------------------------------------------
   EscrevaL("OPTIONS MENU")
   EscrevaL("========================")
   EscrevaL("[1] Display the matrix")
   EscrevaL("[2] Main diagonal")
   EscrevaL("[3] Upper triangle")
   EscrevaL("[4] Lower triangle")
   EscrevaL("[5] Exit")
   EscrevaL("========================")
   Escreva("OPTION: ")
   Leia(OP)

   LimpaTela
//-------------------------------------------------------------
   Escolha (OP)

      Caso 1
         EscrevaL("OPTION ", OP)
         EscrevaL("==============")
         Para cont1 <- 1 ate 4 faca
            Para cont2 <- 1 ate 4 faca
               Escreva(matri[cont1,cont2])
            FimPara
            EscrevaL()
         FimPara
         EscrevaL("==============")
//-------------------------------------------------------------
      Caso 2
         EscrevaL("OPTION ", OP)
         Para cont1 <- 1 ate 4 faca
            Para cont2 <- 1 ate 4 faca
               Se ( cont1 = cont2) entao
                  Escreva (matri[cont1,cont2])
               FimSe
            FimPara
            EscrevaL()
         FimPara
//-------------------------------------------------------------
      Caso 3
         EscrevaL("OPTION ", OP)
         Para cont1 <- 1 ate 4 faca
            Para cont2 <- 1 ate 4 faca
               Se (cont1 < cont2) entao
                  Escreva(matri[cont1,cont2]:2)
               senao
                  Escreva("  ")
               Fimse
            Fimpara
            EscrevaL()
         Fimpara
//-------------------------------------------------------------
      Caso 4
         EscrevaL("OPTION ", OP)
         EscrevaL("==============")
         Para cont1 <- 1 ate 4 faca
            Para cont2 <- 1 ate 4 faca
               Se (cont1 > cont2) entao
                  Escreva(matri[cont1,cont2])
               Fimse
            Fimpara
            EscrevaL()
         Fimpara
//-------------------------------------------------------------
      Caso 5
         EscrevaL("Thanks!")
   FimEscolha

fimalgoritmo