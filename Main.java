import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("UNIFAN - Centro Universitário Alfredo Nasser\n" +
                "Professor: Brenno Pimenta\n" +
                "Aluno: \n" +
                "Turma ESN2A\n\n" +
                "Quiz de Conhecimentos sobre\n" +
                "a Arte Barroca\n\n");

        ArrayList<Questao> listaQuestoes = new ArrayList<>();

        Questao q1 = new Questao();
        Questao q2 = new Questao();
        Questao q3 = new Questao();
        Questao q4 = new Questao();
        Questao q5 = new Questao();
        Questao q6 = new Questao();
        Questao q7 = new Questao();
        Questao q8 = new Questao();
        Questao q9 = new Questao();
        Questao q10 = new Questao();
        Questao q11 = new Questao();
        Questao q12 = new Questao();
        Questao q13 = new Questao();
        Questao q14 = new Questao();
        Questao q15 = new Questao();

        listaQuestoes.add(q1);
        listaQuestoes.add(q2);
        listaQuestoes.add(q3);
        listaQuestoes.add(q4);
        listaQuestoes.add(q5);
        listaQuestoes.add(q6);
        listaQuestoes.add(q7);
        listaQuestoes.add(q8);
        listaQuestoes.add(q9);
        listaQuestoes.add(q10);
        listaQuestoes.add(q11);
        listaQuestoes.add(q12);
        listaQuestoes.add(q13);
        listaQuestoes.add(q14);
        listaQuestoes.add(q15);

        // QUESTÕES FÁCEIS

        q1.pergunta = "Q1) Em qual período histórico surgiu a arte barroca?";
        q1.opcaoA = "A) Idade Média";
        q1.opcaoB = "B) Renascimento";
        q1.opcaoC = "C) Século XVII";
        q1.opcaoD = "D) Século XX";
        q1.opcaoE = "E) Antiguidade";
        q1.correta = "C";

        q2.pergunta = "Q2) Qual é uma das principais características da arte barroca?";
        q2.opcaoA = "A) Simplicidade e ausência de detalhes";
        q2.opcaoB = "B) Exagero, dramaticidade e riqueza de detalhes";
        q2.opcaoC = "C) Uso exclusivo de formas geométricas";
        q2.opcaoD = "D) Ausência de sentimentos";
        q2.opcaoE = "E) Representações apenas abstratas";
        q2.correta = "B";

        q3.pergunta = "Q3) Qual religião teve grande influência na arte barroca?";
        q3.opcaoA = "A) Budismo";
        q3.opcaoB = "B) Hinduísmo";
        q3.opcaoC = "C) Islamismo";
        q3.opcaoD = "D) Cristianismo";
        q3.opcaoE = "E) Judaísmo";
        q3.correta = "D";

        q4.pergunta = "Q4) Qual elemento visual é muito utilizado nas pinturas barrocas?";
        q4.opcaoA = "A) Contraste entre luz e sombra";
        q4.opcaoB = "B) Ausência de cores";
        q4.opcaoC = "C) Linhas simples e retas";
        q4.opcaoD = "D) Figuras sem profundidade";
        q4.opcaoE = "E) Apenas tons de cinza";
        q4.correta = "A";

        q5.pergunta = "Q5) Em qual país europeu a arte barroca teve grande desenvolvimento?";
        q5.opcaoA = "A) Japão";
        q5.opcaoB = "B) México";
        q5.opcaoC = "C) Brasil";
        q5.opcaoD = "D) Egito";
        q5.opcaoE = "E) Itália";
        q5.correta = "E";


        // QUESTÕES DE DIFICULDADE MÉDIA

        q6.pergunta = "Q6) Qual artista é considerado um dos grandes nomes da pintura barroca?";
        q6.opcaoA = "A) Leonardo da Vinci";
        q6.opcaoB = "B) Caravaggio";
        q6.opcaoC = "C) Pablo Picasso";
        q6.opcaoD = "D) Vincent van Gogh";
        q6.opcaoE = "E) Claude Monet";
        q6.correta = "B";

        q7.pergunta = "Q7) Qual foi um dos principais objetivos da arte barroca religiosa?";
        q7.opcaoA = "A) Criticar todas as religiões";
        q7.opcaoB = "B) Representar apenas a vida cotidiana";
        q7.opcaoC = "C) Emocionar os fiéis e fortalecer a fé católica";
        q7.opcaoD = "D) Eliminar a arte das igrejas";
        q7.opcaoE = "E) Valorizar somente a ciência";
        q7.correta = "C";

        q8.pergunta = "Q8) Como ficou conhecido o estilo barroco desenvolvido no Brasil?";
        q8.opcaoA = "A) Barroco Mineiro";
        q8.opcaoB = "B) Barroco Romano";
        q8.opcaoC = "C) Barroco Francês";
        q8.opcaoD = "D) Barroco Gótico";
        q8.opcaoE = "E) Barroco Modernista";
        q8.correta = "A";

        q9.pergunta = "Q9) Qual artista brasileiro ficou conhecido por suas esculturas barrocas?";
        q9.opcaoA = "A) Tarsila do Amaral";
        q9.opcaoB = "B) Cândido Portinari";
        q9.opcaoC = "C) Di Cavalcanti";
        q9.opcaoD = "D) Aleijadinho";
        q9.opcaoE = "E) Anita Malfatti";
        q9.correta = "D";

        q10.pergunta = "Q10) Qual técnica artística destaca o contraste entre luz e sombra?";
        q10.opcaoA = "A) Pontilhismo";
        q10.opcaoB = "B) Cubismo";
        q10.opcaoC = "C) Surrealismo";
        q10.opcaoD = "D) Impressionismo";
        q10.opcaoE = "E) Tenebrismo";
        q10.correta = "E";


        // QUESTÕES DIFÍCEIS

        q11.pergunta = "Q11) Qual movimento religioso contribuiu para a expansão da arte barroca?";
        q11.opcaoA = "A) Reforma Protestante";
        q11.opcaoB = "B) Contrarreforma Católica";
        q11.opcaoC = "C) Revolução Industrial";
        q11.opcaoD = "D) Iluminismo";
        q11.opcaoE = "E) Revolução Francesa";
        q11.correta = "B";

        q12.pergunta = "Q12) Qual é o nome do famoso escultor barroco italiano responsável pela obra Êxtase de Santa Teresa?";
        q12.opcaoA = "A) Donatello";
        q12.opcaoB = "B) Michelangelo";
        q12.opcaoC = "C) Gian Lorenzo Bernini";
        q12.opcaoD = "D) Rafael Sanzio";
        q12.opcaoE = "E) Sandro Botticelli";
        q12.correta = "C";

        q13.pergunta = "Q13) Qual cidade brasileira se destacou pela arquitetura barroca?";
        q13.opcaoA = "A) Ouro Preto";
        q13.opcaoB = "B) Brasília";
        q13.opcaoC = "C) Curitiba";
        q13.opcaoD = "D) Manaus";
        q13.opcaoE = "E) Goiânia";
        q13.correta = "A";

        q14.pergunta = "Q14) Qual escritor é um dos principais representantes do Barroco na literatura brasileira?";
        q14.opcaoA = "A) Machado de Assis";
        q14.opcaoB = "B) José de Alencar";
        q14.opcaoC = "C) Carlos Drummond de Andrade";
        q14.opcaoD = "D) Gregório de Matos";
        q14.opcaoE = "E) Clarice Lispector";
        q14.correta = "D";

        q15.pergunta = "Q15) Qual característica literária representa um conflito muito presente no Barroco?";
        q15.opcaoA = "A) Valorização exclusiva da razão";
        q15.opcaoB = "B) Ausência de conflitos humanos";
        q15.opcaoC = "C) Linguagem totalmente objetiva";
        q15.opcaoD = "D) Valorização da tecnologia";
        q15.opcaoE = "E) Conflito entre fé e razão";
        q15.correta = "E";


        // EXECUÇÃO DO QUIZ

        int acertos = 0;

        for (Questao q : listaQuestoes) {
            q.escrevaQuestao();

            String resposta = q.leiaResposta();

            if (q.isCorreta(resposta)) {
                acertos++;
            }
        }

        int quant = listaQuestoes.size();
        double porcentagem = ((double) acertos / quant) * 100;

        System.out.println("----------------------------------------------------------");

        System.out.println("\n---- Resultado Final ----");
        System.out.println("Você acertou " + acertos + " de " + quant + " questões.");
        System.out.printf("A sua porcentagem de acertos é: %.2f%%\n", porcentagem);

        if (porcentagem == 100) {
            System.out.println("Incrível! Você domina a arte barroca!");
        } else if (porcentagem >= 65) {
            System.out.println("Parabéns! Você conhece bastante sobre o Barroco!");
        } else if (porcentagem >= 10) {
            System.out.println("Muito bem! Continue aprendendo sobre a arte barroca!");
        } else {
            System.out.println("Que tal estudar um pouco mais sobre o Barroco?");
        }

        System.out.println("----------------------------------------------------------");
        System.out.println("Obrigado por participar deste quiz!");
    }
}
